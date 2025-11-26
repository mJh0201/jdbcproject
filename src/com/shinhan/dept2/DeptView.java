package com.shinhan.dept2;

import java.util.List;

public class DeptView {
	
	public static void menu() {
		System.out.println("----------------------------------------------------------");
		System.out.println("1.모두조회 2.특정부서조회 3.입력 4.수정 5.삭제 99.끝내기");
		System.out.println("----------------------------------------------------------");
	}
	
	public static void print(String message) {
		System.out.println("알림 : " + message);
	}
	
	public static void print(DeptDTO dept) {
		print("----부서 한건----");
		display(dept);
	}
	
	public static void print(List<DeptDTO> deptList) {
		print("----부서 리스트----");
		for(DeptDTO dept : deptList) {
			display(dept);
		}
	}
	
	public static void display(DeptDTO dept) {
		if(dept == null) {
			System.out.println("부서가 존재하지 않습니다.");
			return; //null일 경우 못하도록
		}
		System.out.println("부서번호 : " + dept.getDepartment_id());
		System.out.println("부서이름 : " + dept.getDepartment_name());
		System.out.println("매니저 : " + dept.getManager_id());
		System.out.println("지역코드 : " + dept.getLocation_id());
	}

}
