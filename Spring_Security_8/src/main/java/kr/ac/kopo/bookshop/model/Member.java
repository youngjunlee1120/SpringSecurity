package kr.ac.kopo.bookshop.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class Member implements UserDetails {
	
	private static final long serialVersionUID = 1L;
	
	
	private String id;
	private String password;
	private String name;
	private String tel;
	
	private List<Authority> authority;
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		var list = new ArrayList<GrantedAuthority>();
		
		for(Authority item : authority) {
			list.add(new SimpleGrantedAuthority(item.getAuthority()));
		}
		
		return list;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	@Override
	public String getUsername() {
		return id;
	}

	public List<Authority> getAuthority() {
		return authority;
	}

	public void setAuthority(List<Authority> authority) {
		this.authority = authority;
	}

	
}
