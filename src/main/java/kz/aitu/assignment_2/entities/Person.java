package kz.aitu.assignment_2.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Person implements Payable, Comparable<Person> {

    private static int nextId = 1;

    private final int id;

    @Setter
    private String name;

    @Setter
    private String surname;

    public Person() {
        this.id = nextId++;
        this.name = "";
        this.surname = "";
    }

    public Person(String name, String surname) {
        this.id = nextId++;
        this.name = name;
        this.surname = surname;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }

    @Override
    public double getPaymentAmount() {
        return 0.0;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}
