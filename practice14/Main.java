package practice14;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        ZonedDateTime zoneDate = ZonedDateTime.now();

        System.out.println(today);
        System.out.println(time);
        System.out.println(dateTime);
        System.out.println(zoneDate);

        // 指定した日付のインスタンス化
        LocalDate date = LocalDate.of(2026, 12, 25);
        
        System.out.println(date.minusMonths(1)); // 1か月前
        System.out.println(date.minusWeeks(1)); // １週間前
        System.out.println(date.minusDays(1)); // １日前
        System.out.println(date.plusDays(1)); // １日後
        System.out.println(date.plusWeeks(1)); // １週間後
        System.out.println(date.plusMonths(1)); // １か月後

        Scanner scanner = new Scanner(System.in);
        System.out.println("誕生日を入力してください。(yyyy-mm-dd)");
        String input = scanner.nextLine();
        LocalDate birthDate = LocalDate.parse(input);
        System.out.println("誕生日は" + birthDate + "です。");
        scanner.close();
    }
}
