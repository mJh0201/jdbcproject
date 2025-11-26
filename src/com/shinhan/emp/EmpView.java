package com.shinhan.emp;

import java.util.List;
import java.util.Map;

// 사용자에게 결과를 display 할 목적, 나중에 JSP -> HTML로 대체
public class EmpView {
	
	public static  void menu() {
		System.out.println("--------------------작업 선택------------------------------------");
		System.out.print("1. 모두 조회 2. 직원번호로 조회 3. 부서로 조회 4. 조건 조회 ");
		System.out.print("5. 입력(ALL) 6. 입력(필수) 7. 수정 8. 삭제 9. 프로시저 호출");
		System.out.println("9. Exit 99 ");
		System.out.println("-----------------------------------------------------------------");
		System.out.println("작업 선택 >> ");
	}
	public static void print(String message) {
		System.out.println("[알림]" + message);
	}

	public static void print(EmpDTO emp) {
		System.out.println(emp);
	}

	public static void print(List<EmpDTO> empList) {
		System.out.println("====여러건의 직원정보====");
		for(EmpDTO emp : empList) {
			print(emp);
		}
	}
	
	public static void insertRequest(String message) {
		System.out.print(message);
	}
	
	public static void print(Map<String, Object> map) {
		//map을 찍는 프린트 오버로딩
		for(String key : map.keySet()) {
			System.out.println(key + "--> " + map.get(key));
		}
	}
}
