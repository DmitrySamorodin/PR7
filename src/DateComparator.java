import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Scanner;

public class DateComparator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Date currentDate = new Date();
        System.out.println("Текущая дата и время: " + currentDate);

        System.out.println("\nВведите дату для сравнения (формат: dd.MM.yyyy HH:mm):");
        String userInput = scanner.nextLine();

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm");
            Date userDate = sdf.parse(userInput);

            System.out.println("\n=== РЕЗУЛЬТАТЫ СРАВНЕНИЯ ===");
            System.out.println("Текущая дата: " + sdf.format(currentDate));
            System.out.println("Введённая дата: " + sdf.format(userDate));

            if (currentDate.before(userDate)) {
                System.out.println("Текущая дата РАНЬШЕ введённой");
            } else if (currentDate.after(userDate)) {
                System.out.println("Текущая дата ПОЗЖЕ введённой");
            } else {
                System.out.println("Даты СОВПАДАЮТ");
            }

            long difference = Math.abs(currentDate.getTime() - userDate.getTime());
            long diffMinutes = difference / (60 * 1000);
            long diffHours = diffMinutes / 60;
            long diffDays = diffHours / 24;

            System.out.println("\n РАЗНИЦА ВО ВРЕМЕНИ ");
            System.out.println("Миллисекунд: " + difference);
            System.out.println("Минут: " + diffMinutes);
            System.out.println("Часов: " + diffHours);
            System.out.println("Дней: " + diffDays);

        } catch (ParseException e) {
            System.out.println("Ошибка! Неверный формат даты. Используйте: dd.MM.yyyy HH:mm");
        }

        scanner.close();
    }
}