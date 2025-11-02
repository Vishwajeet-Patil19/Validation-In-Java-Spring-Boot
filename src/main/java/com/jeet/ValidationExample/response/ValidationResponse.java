package com.jeet.ValidationExample.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidationResponse {

	private String msg;
	private String field;
	private Object rejectedValue;
}
