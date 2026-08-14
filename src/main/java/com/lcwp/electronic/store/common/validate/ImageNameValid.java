package com.lcwp.electronic.store.common.validate;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ImageNameValidator.class)
public @interface ImageNameValid {
	
	//default error message
	String message() default "Invalid image name!";

	//represents group of contraints
	//groups and payload are required for custom validation annotations, but we can leave them empty if we don't need them
	Class<?>[] groups() default { };

	//additional information about annotation
	//payload can be used to carry additional information about the validation failure, but we can leave it empty if we don't need it
	Class<? extends Payload>[] payload() default { };

}
