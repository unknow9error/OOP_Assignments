package kz.aitu.assignment_2;

import kz.aitu.assignment_2.entities.Employee;
import kz.aitu.assignment_2.entities.Person;
import kz.aitu.assignment_2.entities.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Collections;

@SpringBootApplication
public class Assignment2Application {

    public static void main(String[] args) {
        Employee e1 = new Employee("John", "Lennon", "Singer", 27045.78);
        Employee e2 = new Employee("George", "Harrison", "Guitarist", 50000.00);

        Student s1 = new Student("Ringo", "Starr", 2.30);   // no stipend
        Student s2 = new Student("Paul", "McCartney", 3.90); // stipend

        ArrayList<Person> people = new ArrayList<>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);

        Collections.sort(people);

        printData(people);

        SpringApplication.run(Assignment2Application.class, args);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf("%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }
}
