package dateandtime;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DateTime {
	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		System.out.println(today);
		
		LocalDate spefic = LocalDate.of(2025, 5, 31);
		System.out.println(spefic);
		
		System.out.println(today.getYear());
		System.out.println(today.getMonth());
		System.out.println(today.getDayOfMonth());
		System.out.println(today.plusDays(5));
		System.out.println(today.minusDays(3));
		System.out.println(today.isLeapYear());
		System.out.println(today.getDayOfYear());
		
		LocalTime timeNow = LocalTime.now();
		System.out.println(timeNow);
		
		LocalTime spefict = LocalTime.of(5,23,5);
		System.out.println(spefict);
		
		System.out.println(timeNow.getHour());
		System.out.println(timeNow.getMinute());
		System.out.println(timeNow.getSecond());
		System.out.println(timeNow.getNano());
		
		LocalDate bdy = LocalDate.of(1993, 4, 03);
		LocalDate ty = LocalDate.now();
		
		Period p = Period.between(bdy, ty);
		System.out.println(p.getYears() + " " +p.getMonths() + " " +p.getDays());
		
		ZonedDateTime uk = ZonedDateTime.now(ZoneId.of("Europe/London"));
		System.out.println(uk);
		
		ZonedDateTime india = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		System.out.println(india);
	}

}
