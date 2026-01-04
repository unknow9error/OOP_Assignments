package kz.aitu.assignment_2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
public class Employee extends Person {

    private String position;
    @Setter
    @Getter
    private double salary;

    public Employee() {
        super();
        this.position = "";
        this.salary = 0.0;
    }

    public Employee(String name, String surname, String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    public String getPositionValue() {
        return position;
    }

    public void setPositionValue(String position) {
        this.position = position;
    }

    @Override
    public String getPosition() {
        return position;
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}
