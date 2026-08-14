package com.lcwp.electronic.store.common.exception;

public class BadApiRequest extends RuntimeException {
 static final long serialVersionUID = 1L;

	public BadApiRequest() {
		super("Bad API Request");
	}
	
	public BadApiRequest(String message) {
		super(message);
	}

}
