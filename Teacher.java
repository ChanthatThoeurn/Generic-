package Generic;

import java.math.BigDecimal;

public class Teacher extends Person{
    private BigDecimal salary;

    public Teacher(BigDecimal salary) {
        this.salary = salary;
    }

    public Teacher(String name, String male, String height, BigDecimal salary) {
        super(name, male, height);
        this.salary = salary;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}
