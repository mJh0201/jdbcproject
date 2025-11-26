package com.shinhan.dept;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

//@Data 순서대로 쓰고싶지 않을 때??
//@NoArgsConstructor
//@AllArgsConstructor
@ToString
@Getter@Setter
public class DeptDTO {
		
	private int department_id;
//	private Integer department_id;
	
	private String department_name;
	
	private int manager_id;
//	private Integer manager_id;
	
	private int location_id;
//	private Integer location_id;

}
