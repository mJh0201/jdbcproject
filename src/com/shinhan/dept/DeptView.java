package com.shinhan.dept;

import java.util.List;

public class DeptView {
	public static void menu() {
		System.out.println("------------------------------------작업 선택------------------------------------");
		System.out.print("1. 모두 조회 2. 부서ID로 조회 3. 부서명으로 조회 4. ManagerID조회 5. locationID 조회");
		System.out.print("6. 입력(ALL) 7. 입력(필수) 8. 수정 9. 삭제");
		System.out.println("99. Exit");
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("작업 선택 >> ");
	}
	public static void print(String message) {
		System.out.println("[알림]" + message);
	}
	public static void insertRequest(String message) {
		System.out.println(message);
	}
	//값을 여러개 부를 때
	public static void print(List<DeptDTO> deptList) {
		System.out.println("=====여러 건 부서 정보====");
		
		for(DeptDTO dept:deptList) {
			System.out.println(dept);
		}
	}
	//값을 하나 부를 때
	public static void print(DeptDTO dept) {
		System.out.println(dept);
	}
}
