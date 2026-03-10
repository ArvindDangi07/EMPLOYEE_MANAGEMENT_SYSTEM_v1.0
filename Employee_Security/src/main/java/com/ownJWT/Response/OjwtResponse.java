package com.ownJWT.Response;

public class OjwtResponse {

	String token;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public OjwtResponse(String token) {
		super();
		this.token = token;
	}

	@Override
	public String toString() {
		return "OjwtResponse [token=" + token + "]";
	}
	
}
