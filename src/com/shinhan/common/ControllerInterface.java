package com.shinhan.common;

import java.util.*;
import java.io.*;

//모든 Controller의 공통으로 사용하기 위한 규격서
public interface ControllerInterface {
//	public abstract void execute(Scanner sc, Map map); --> 나중에 웹 할때는 Map으로 데이터를 준다??
	public abstract void execute(Scanner sc);

}
