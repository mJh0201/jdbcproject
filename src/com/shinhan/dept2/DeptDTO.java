package com.shinhan.dept2;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class DeptDTO {

	private Integer department_id;  
	private String department_name;
	private Integer manager_id;     
	private Integer location_id;    
	
	 
	
}