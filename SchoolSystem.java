package Generic;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SchoolSystem {
    public static void main(String[] args) {

        Person student = new Student("Chanthat","Male","1.75",100);
        Person student1 = new Student("Chanty","Male","1.75",90);
        Person student2 = new Student("Chantha","Male","1.75",80);

        Person teacher = new Teacher("Chanthat","Male","1.75", BigDecimal.valueOf(1000));
        Person teacher1 = new Teacher("Chanty","Male","1.75", BigDecimal.valueOf(900));
        Person teacher2 = new Teacher("Chantha","Male","1.75", BigDecimal.valueOf(8000));

        List<Person> school = new ArrayList<>();

        school.add(student);
        school.add(student1);
        school.add(student2);
        school.add(teacher);
        school.add(teacher1);
        school.add(teacher2);

        // ✅ Correct iteration
        school.forEach(person -> {
            System.out.println("[========== System Information ============]");
            System.out.println("Name: " + person.getName());
            System.out.println("Gender: " + person.getMale());
            System.out.println("Height: " + person.getHeight());

            if (person instanceof Student s) {

                System.out.println("Score: " + s.getScore());
            } else if (person instanceof Teacher t) {
                System.out.println("Salary: " + t.getSalary());
            }

            System.out.println("-------------------");
        });
    }
}
