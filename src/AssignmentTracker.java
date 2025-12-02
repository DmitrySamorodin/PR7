import java.util.Date;
import java.text.SimpleDateFormat;

public class AssignmentTracker {
    public static void main(String[] args) {
        String developerName = "Иванов Иван Иванович";

        Date assignmentReceived = new Date();

        System.out.println("=== ИНФОРМАЦИЯ О ВЫПОЛНЕНИИ ЗАДАНИЯ ===");
        System.out.println("Разработчик: " + developerName);
        System.out.println("Задание получено: " + assignmentReceived);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Date assignmentSubmitted = new Date();
        System.out.println("Задание сдано: " + assignmentSubmitted);

        SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        System.out.println("\nФОРМАТИРОВАННЫЙ ВЫВОД");
        System.out.println("Получено: " + formatter.format(assignmentReceived));
        System.out.println("Сдано: " + formatter.format(assignmentSubmitted));

        long timeSpent = assignmentSubmitted.getTime() - assignmentReceived.getTime();
        System.out.println("Время выполнения: " + timeSpent + " мс (" + (timeSpent/1000.0) + " сек)");
    }
}