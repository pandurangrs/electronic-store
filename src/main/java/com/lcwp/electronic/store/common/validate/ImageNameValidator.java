package com.lcwp.electronic.store.common.validate;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ImageNameValidator implements ConstraintValidator<ImageNameValid, String>{

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {

		log.info("Validating image name: {}", value);
		//logic to validate image name
		if(value.isEmpty()) {
			return false;
		}else {
			return true;
		}
	
	}

}
