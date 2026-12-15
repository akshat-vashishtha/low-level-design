package org.learning.designpatterns.creational;

public class BuilderDemo {

    public static void main(String[] args) {
        Employee employee = Employee.builder().id(123).name("john doe").age(32).department("engineering").build();
        System.out.println(employee);
    }

}

class Employee {

    private int id;
    private String name;
    private int age;
    private String department;

    // Private constructor
    private Employee(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.age = builder.age;
        this.department = builder.department;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private int id;
        private String name;
        private int age;
        private String department;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Employee build() {
            Employee employee = new Employee(this);
            return employee;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", name='" + name + ", age=" + age + ", department='" + department  + '}';
    }
}
