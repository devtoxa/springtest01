package com.myspring.model;

import lombok.Getter;
import lombok.Setter;

/*
	lombok 
	lib 
 */

@Getter
@Setter
public class Person {
	private String id;
	private String name;
	private String password;
	private String gender;
	private String job;
}
