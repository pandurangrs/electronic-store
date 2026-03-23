package com.lcwp.electronic.store.common.util;

import java.util.UUID;

public class UuidUtil {

	public static String getUuid() {
		return UUID.randomUUID().toString().replaceAll("-", "");
	}

	public static String getUuidWithName(String name) {
		return UUID.randomUUID().toString().replaceAll("-", "") + name;
	}
}
