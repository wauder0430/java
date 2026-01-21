package com.test.java;

import java.time.*;
import java.util.Calendar;

public class Ex73_DateTime {
	public static void main(String[] args) {
		
		//Ex73_DateTime.java
		/*
		 	자바 날짜/시간
		 	1. Date
		 	2. Callendar
		 	3. java.time 패키지(JDK 1.8)
		 		- LocalDate (날짜)
		 		- LocalTime	(시간)
		 		- LocalDateTime (날짜/시간)
		 		- period (년월일 시간) 
		 		- Duration (시분초 시간)
		*/
		
		//m1();
		//m2();
		//m3();
		//m4();
		//m5();
		//m6();
		m7();
	}

	private static void m7() {
		
		// 시간의 간격
		// - 시간 - 시간 = 시간
		
		// 수업 시작한 지 몇 시간째?
		LocalTime start = LocalTime.of(9,0,0);
		LocalTime now = LocalTime.now();
		
		Duration duration = Duration.between(start, now);
		System.out.println("수업 경과");
		System.out.print(duration.toHours());
		System.out.print("시간 ");
		System.out.println(duration.toMinutes() % 60 + "분");
	}

	private static void m6() {
		
		// 날짜간의 간격
		// - 시각 - 시각 = 시간
		LocalDate start = LocalDate.now();
		LocalDate end = LocalDate.of(2026, 6, 17);
		
		Period remainDays = Period.between(start, end);
		System.out.println(remainDays);	// P4M29D
		System.out.printf("%d년 %d개월 %d일\n", remainDays.getYears(), remainDays.getMonths(), remainDays.getDays());
		
	}

	private static void m5() {
		
		// 시각 비교
		LocalDate d1 = LocalDate.now();
		LocalDate d2 = LocalDate.of(2026, 1, 10);
		
		System.out.println(d1.isBefore(d2)); // d1 < d2?
		System.out.println(d1.isAfter(d2));	// d1 > d2?
		System.out.println(d1.isEqual(d2)); // 같은 날짜?
		
	}

	private static void m4() {
		
		// 연산
		// - Date, Calendar > 가변(Mutable)
		// - java.time > 불변(Immutable) - 읽기전용
		LocalDate today = LocalDate.now();
		LocalDate future = today.plusDays(100);
		LocalDate oneYear = today.plusYears(1);
		
		System.out.println(today);
		System.out.println(future);
		System.out.println(oneYear);
		
		// 메서드 체이닝
		LocalDate someday = today.plusYears(1).minusMonths(2).plusDays(5);
		System.out.println(someday);
		
	}

	private static void m3() {
		
		// 특정 항목 추출
		// - get(1)
		// - get(Calendar.YEAR)
		
		LocalDateTime now = LocalDateTime.now();
		System.out.println(now.getYear());
		System.out.println(now.getMonthValue());
		System.out.println(now.getDayOfMonth());
		System.out.println(now.getHour());
		System.out.println(now.getMinute());
		System.out.println(now.getSecond());
		System.out.println(now.getDayOfWeek().getValue());	//월(1) ~ 토(7)
		
		// 국제표준(ISO-8601)
		// - 한주 > 월요일부터 시작 1
		
		// 미국
		// - 한주 > 일요일부터 시작 
		
	}

	private static void m2() {
		
		// 시각 생성
		// 1. 현재 시각 만들기
		LocalDate d1 = LocalDate.now();
		LocalTime t1 = LocalTime.now();
		LocalDateTime dt1 = LocalDateTime.now();
		
		System.out.println(d1);
		//System.out.printf("%tF\n", d1);
		System.out.println(t1);
		System.out.println(dt1);
		
		// 2. 특정 시각 만들기
		LocalDate d2 = LocalDate.of(2026, 12, 25);
		LocalTime t2 = LocalTime.of(12, 3);
		LocalTime t3 = LocalTime.of(12, 3, 10);
		LocalDateTime dt2 = LocalDateTime.of(2026, 12, 25, 15, 30, 40);
		
		System.out.println(d2);
		System.out.println(t2);
		System.out.println(t3);
		System.out.println(dt2);

		
	}

	private static void m1() {
		
		// 기존 Date, Calendar 결함 > 변경이 가능하다. > 가변(Mutable) 객체입니다.
		Calendar now = Calendar.getInstance();
		
		System.out.printf("%tF\n", now);
		now.add(Calendar.YEAR, 10);
		System.out.printf("%tF\n", now);
		
		// 년, 일은 1부터 시작하는지? > 년,일 > 서수(Index) 
		// 월이 왜 0부터 시작하는지?  > 월	  > 서수(X), 열거형(O)
		// 요일이 왜 0부터 시작하는지? > 요일 > 서수(X), 열거형(0)
		
		System.out.println(now.get(Calendar.MONTH));
		
	}
	
}

