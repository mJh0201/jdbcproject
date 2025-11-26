package com.shinhan.common;

import java.util.Scanner;

import com.shinhan.dept2.DeptController;
import com.shinhan.emp.EmpController;

//MVC2모델 FrontControllerPattern

//DB연결을 하려면 Listener 필수 / Network Adapter?에러가 났다 시스템(Oracle리스터, xe) 실행중 확인해보기
public class FrontController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean isStop = false;
		//변수 초기화
		ControllerInterface controller = null;
		while(!isStop) {
			System.out.println("1.emp 2.dept");
			System.out.println("작업선택 >> ");
			int job = sc.nextInt();
			switch(job) {
			case 1->{controller = new EmpController();}
			case 2->{controller = new DeptController();}
			//기존의 controller를 기억하고 있으니까 null해주기
			case 99->{isStop = true; controller = null;}
			default->{System.out.println("다시 작업 선택.");controller = null;}
			}
			//위에서 선택해 만든 객체를 여기서 실행시켜준당
			if(controller != null) {
				controller.execute(sc);
			}
		}
		System.out.println("-----프로그램 종료-----");
	}

}
