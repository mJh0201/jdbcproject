package com.shinhan.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

//ObjectTest Date 예제
public class DateUtil {
	// Util의 Date와 SQL의 Date 서로 변환하기
	public static java.sql.Date convertSQLDate(Date dt) {
		java.sql.Date dt2 = new java.sql.Date(dt.getTime()); // Long으로 리턴
		return dt2;
	}

	// overloading
	public static java.sql.Date convertSQLDate(String datestr) {
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//		java.sql.Date dt3 = null;
//		try {
//			Date dt2 = sdf.parse(datestr);
//			dt3 = new java.sql.Date(dt2.getTime());
//		} catch (ParseException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		return dt3;
		
		SimpleDateFormat sdf = new SimpleDateFormat("y-MM-dd");
		Date dt = null;
		java.sql.Date result = null;
		try {
			dt = sdf.parse(datestr);
			result = new java.sql.Date(dt.getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return result;
	}

}
