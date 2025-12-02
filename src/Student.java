import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Student {
    private String name;
    private String group;
    private Date birthDate;

    public Student(String name, String group, String birthDateStr) throws ParseException {
        this.name = name;
        this.group = group;

        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        this.birthDate = sdf.parse(birthDateStr);
    }

    public String getFormattedBirthDate(String formatType) {
        SimpleDateFormat formatter;

        switch (formatType.toLowerCase()) {
            case "short":
                formatter = new SimpleDateFormat("dd.MM.yy");
                break;
            case "medium":
                formatter = new SimpleDateFormat("dd MMM yyyy");
                break;
            case "full":
                formatter = new SimpleDateFormat("EEEE, d MMMM yyyy 'года'");
                break;
            default:
                formatter = new SimpleDateFormat("dd.MM.yyyy");
        }

        return formatter.format(birthDate);
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        return "Студент: " + name +
                "\nГруппа: " + group +
                "\nДата рождения: " + sdf.format(birthDate);
    }

    public static void main(String[] args) {
        try {
            Student student = new Student("Петров Алексей", "УИБО-04-23", "15.05.2003");

            System.out.println(student.toString());

            System.out.println("\nРАЗНЫЕ ФОРМАТЫ ДАТЫ РОЖДЕНИЯ");
            System.out.println("Короткий формат: " + student.getFormattedBirthDate("short"));
            System.out.println("Средний формат: " + student.getFormattedBirthDate("medium"));
            System.out.println("Полный формат: " + student.getFormattedBirthDate("full"));

        } catch (ParseException e) {
            System.out.println("Ошибка формата даты рождения!");
        }
    }
}
