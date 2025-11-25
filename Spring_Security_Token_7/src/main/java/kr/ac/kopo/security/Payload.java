package kr.ac.kopo.security;

public class Payload {
	private String username;
	private String authorities;
	private Long iat;
	private Long exp;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Long getIat() {
		return iat * 1000;
	}

	public void setIat(Long iat) {
		this.iat = iat;
	}

	public Long getExp() {
		return exp * 1000;
	}

	public void setExp(Long exp) {
		this.exp = exp;
	}

	public String getAuthorities() {
		return authorities;
	}

	public void setAuthorities(String authorities) {
		this.authorities = authorities;
	}

}
