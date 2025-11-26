package com.shinhan.dept;

import java.util.Scanner;

//database <-> dao <-> service
//service <-> controller <-> view

public class DeptController {
	//사용자 입력
	static Scanner sc = new Scanner(System.in);
	//서비스와 컨트롤러 사이에 교류니까
	static DeptService deptService = new DeptService();
	//작동할 메인은 항상 컨트롤러 클래스에 존재
	public static void main(String[] args) {
		boolean isStop = false;
		while(!isStop) {
			DeptView.menu();
			int choose = sc.nextInt();
			switch(choose) {
			case 1->{f_selectAll();}
			case 6->{f_insert();}
			case 7->{f_mustInsert();}
			case 8->{f_update();}
			case 99->{isStop = true;}
			default->{System.out.println("잘못된 선택입니다.");}
			}
		}
	}
	
	private static void f_update() {
		DeptView.insertRequest("(Update DEPT_ID : )");
		int deptId = sc.nextInt();
		//???? id기준으로 사람을 찾아서 이걸 쓰는건강
		DeptDTO deptDTO = deptService.selectById(deptId);
		DeptView.print(deptDTO);
	
		//공백 버리기
		sc.nextLine();
		
		//새로운 입력
		DeptDTO newDeptDTO = keyboard_update();
		newDeptDTO.setDepartment_id(deptId);
		String message = deptService.update(newDeptDTO);
		DeptView.print(message); //??
		
	}
	private static DeptDTO keyboard_update() {
		DeptDTO deptDTO = new DeptDTO();
		DeptView.insertRequest("(변경할 DEPT_NAME : )");
		String deptName = sc.nextLine();
		DeptView.insertRequest("변경할 MANAGER_ID : )");
		int managerId = sc.nextInt();
		DeptView.insertRequest("변경할 LOCATION_ID : )");
		int locationId = sc.nextInt();
		
		deptDTO.setDepartment_name(deptName);
		deptDTO.setManager_id(managerId);
		deptDTO.setLocation_id(locationId);
		
		return deptDTO;
	}

	private static void f_mustInsert() {
		//ORA-00001: unique constraint (HR.DEPT_ID_PK) violated : pk값이니까 중복 X
		DeptDTO deptDTO = new DeptDTO();
		DeptView.insertRequest("(DEPT_ID : )");
		int deptId = sc.nextInt();
		DeptView.insertRequest("(DEPT_NAME : )");
		String deptName = sc.next();
		deptDTO.setDepartment_id(deptId); //사용자 값 보내기?
		deptDTO.setDepartment_name(deptName);
		String message = deptService.mustInsert(deptDTO);
		DeptView.print(message);
	}
	
	private static void f_insert() {
		DeptDTO deptDTO = new DeptDTO();
		deptDTO = keyboard_insert();
		String message = deptService.insert(deptDTO);
		DeptView.print(message); //[알림]띄우기?
	}
	
	private static DeptDTO keyboard_insert() {
		DeptDTO deptDTO = new DeptDTO();
		
		DeptView.insertRequest("(DEPT_ID) : ");
		int deptId = sc.nextInt();
		DeptView.insertRequest("(DEPT_NAME) : ");
		String deptName = sc.next();
		DeptView.insertRequest("(MANAGER_ID) : ");
		int managerId = sc.nextInt();
		DeptView.insertRequest("(LOCATION_ID) : ");
		int locationId = sc.nextInt();
		
		//사용자가 입력한 값 보내기???
		deptDTO.setDepartment_id(deptId);
		deptDTO.setDepartment_name(deptName);
		deptDTO.setManager_id(managerId);
		deptDTO.setLocation_id(locationId);
		
		return deptDTO;
	}

	private static void f_selectAll() {
		DeptView.print(deptService.selectAll());
	}
}
