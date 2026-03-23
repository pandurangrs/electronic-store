package com.lcwp.electronic.store.user.constant;

public enum Gender {

	MALE("male"), FEMALE("female");

	private String name;

	private Gender(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	@Override
	public String toString() {
		return name;
	}

}
