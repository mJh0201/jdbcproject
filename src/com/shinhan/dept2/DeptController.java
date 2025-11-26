package com.shinhan.dept2;

import java.util.Scanner;

import com.shinhan.common.ControllerInterface;

import java.util.Scanner;

public class DeptController implements ControllerInterface {
	
	static Scanner sc = new Scanner(System.in);
//	static Scanner sc;
	static DeptService deptService = new DeptService();
	
	//인터페이스 구현 메소드(static 전부 삭제)
	public void execute(Scanner sc) {
		//
		this.sc = sc;
		boolean isStop = false;
		while(!isStop) {
			DeptView.menu();
			int job = sc.nextInt();
			switch(job) {
			case 1->{f_selectAll();}
			case 2->{f_selectById();}
			case 3->{f_insert();}
			case 4->{f_update();}
			case 5->{f_delete();}		
			case 99->{isStop = true;}
			default->{System.out.println("작업 없음.");}
			}
		}
	}

	private void f_delete() {
		System.out.print("삭제할 id >> ");
		int deptId = sc.nextInt();
		DeptView.print(deptService.delete(deptId));
	}

	private void f_update() {
		System.out.print("수정할 id >> ");
		int deptId = sc.nextInt();
		DeptView.print(deptService.selectById(deptId));
		System.out.print("수정할정보 이름 메니저 지역코드>>");
		String deptName = sc.next();
		int managerId = sc.nextInt();
		int locId = sc.nextInt();
		DeptDTO dept = new DeptDTO(deptId, deptName, managerId, locId);
		DeptView.print(deptService.update(dept));
	}

	private void f_insert() {
		System.out.print("dept id >> ");
		int deptId = sc.nextInt();
		System.out.print("dept name >> ");
		String deptName = sc.next();
		System.out.print("manager id >> ");
		int managerId = sc.nextInt();
		System.out.print("location id >> ");
		int locationId = sc.nextInt();
		
		DeptDTO dept = new DeptDTO(deptId, deptName, managerId, locationId);
		DeptView.print(deptService.insert(dept));
	}

	private void f_selectById() {
		System.out.print("deptId 입력 : ");
		int deptId = sc.nextInt();
		DeptView.print(deptService.selectById(deptId));
	}

	private void f_selectAll() {
		DeptView.print(deptService.selectAll());
	}

}
