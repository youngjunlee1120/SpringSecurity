package kr.ac.kopo.security;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

public class JwtTokenProvider implements TokenProvider {
	
	@Autowired
	UserDetailsService userDetailsService;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Value("${kopo.jwt.secret}")
	private String jwtSecret;
	private SecretKey secretKey;
	
	private final static Logger log = LoggerFactory.getLogger(JwtTokenProvider.class);
	
	@PostConstruct
	void init() {
		byte[] encodedSecret = Base64.getEncoder().encode(jwtSecret.getBytes());
		
		secretKey = Keys.hmacShaKeyFor(encodedSecret);
	}

	@Override
	public boolean valid(String token) {
		Payload payload = parsePayload(token);
		
		Date now = new Date();
		Date iat = new Date(payload.getIat());
		Date exp = new Date(payload.getExp());
		
		if(now.after(iat) && now.before(exp))
			return true;
		
		return false;
	}

	private Payload parsePayload(String token) {
		Jwt<?, ?> result = Jwts
				.parser()
				.verifyWith(secretKey)
				.build()
				.parse(token);
		
		ObjectMapper mapper = new ObjectMapper();
		
		return mapper.convertValue(result.getPayload(), Payload.class);
	}

	@Override
	public Authentication getAuthentication(String token) {
		Payload payload = parsePayload(token);
		
		Member member = new Member();
		member.setId(payload.getUsername());
		
		List<SimpleGrantedAuthority> authorites = Arrays
				.stream(payload.getAuthorities().split(","))
				.map(SimpleGrantedAuthority::new)
				.collect(Collectors.toList());
		
		return new UsernamePasswordAuthenticationToken(member, null, authorites);
	}

	@Override
	public boolean login(Member member) {
		UserDetails userDetails = userDetailsService.loadUserByUsername(member.getUsername());
		
		return passwordEncoder.matches(member.getPassword(), userDetails.getPassword());
	}

	@Override
	public String generateToken(Member member, Duration expire) {
		UserDetails userDetails = userDetailsService.loadUserByUsername(member.getUsername());
		
		Date now = new Date();
		Date expireDate = new Date(now.getTime() + expire.toMillis());
		
		String authorities = userDetails
				.getAuthorities()
				.stream()
				.map(GrantedAuthority::getAuthority)
				.collect(Collectors.joining(","));
		
		String token = Jwts.builder()
				.issuedAt(now)
				.expiration(expireDate)
				.claim("username", userDetails.getUsername())
				.claim("authorities", authorities)				
				.signWith(secretKey)
				.compact();

		return token;
	}
}
