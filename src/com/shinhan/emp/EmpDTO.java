package com.shinhan.emp;

import java.sql.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * DTO Data Transfer Object -> 데이터 전송 목적
 * 
 * */

@ToString
@Getter@Setter
//@NoArgsConstructor
//@RequiredArgsConstructor
public class EmpDTO {
	//ctrl shift y : 소문자
	//sql 테이블 변수명과 동일하게 ORM?
	
//	@NonNull
	private Integer employee_id;    
	private String first_name;
//	@NonNull
	private String last_name;      
//	@NonNull
	private String email;          
	private String phone_number;   
//	@NonNull
	private Date hire_date;
//	@NonNull
	private String job_id;         
	private Double salary;         
	private Double commission_pct; 
	private Integer manager_id;     
	private Integer department_id;  

}
