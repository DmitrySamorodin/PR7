import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DateCreator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите дату и время:");
        System.out.print("Год: ");
        int year = scanner.nextInt();

        System.out.print("Месяц (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Число: ");
        int day = scanner.nextInt();

        System.out.print("Часы (0-23): ");
        int hours = scanner.nextInt();

        System.out.print("Минуты (0-59): ");
        int minutes = scanner.nextInt();

        try {
            String dateStr = String.format("%02d.%02d.%04d %02d:%02d",
                    day, month, year, hours, minutes);

            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm");
            Date dateFromSDF = sdf.parse(dateStr);

            System.out.println("\nДата");
            System.out.println("Создан через SimpleDateFormat: " + dateFromSDF);
            System.out.println("Форматированный вывод: " + sdf.format(dateFromSDF));

        } catch (ParseException e) {
            System.out.println("Ошибка создания Даты!");
        }

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1); // Месяцы с 0
        calendar.set(Calendar.DAY_OF_MONTH, day);
        calendar.set(Calendar.HOUR_OF_DAY, hours);
        calendar.set(Calendar.MINUTE, minutes);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        System.out.println("\n Календарь");
        System.out.println("Год: " + calendar.get(Calendar.YEAR));
        System.out.println("Месяц: " + (calendar.get(Calendar.MONTH) + 1));
        System.out.println("День: " + calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println("Часы: " + calendar.get(Calendar.HOUR_OF_DAY));
        System.out.println("Минуты: " + calendar.get(Calendar.MINUTE));

        Date dateFromCalendar = calendar.getTime();
        System.out.println("\nДата из Календаря: " + dateFromCalendar);

        scanner.close();
    }
}