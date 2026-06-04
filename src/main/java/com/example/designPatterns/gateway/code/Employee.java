package com.example.designPatterns.gateway.code;

import java.util.Date;

public final class Employee {

    private final int id;
    private final String name;
    private final Date joiningDate;

    public Employee(int id, String name, Date joiningDate) {

        this.id = id;
        this.name = name;

        // Defensive copy
        this.joiningDate = new Date(joiningDate.getTime());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Date getJoiningDate() {

        // Return copy instead of original object
        return new Date(joiningDate.getTime());
    }

}

class Main {

    public static void main(String[] args) {

        Date date = new Date();

        Employee e =
                new Employee(101,"Nitish",date);

        System.out.println(e.getName());

        date.setTime(0);

        System.out.println(
                e.getJoiningDate()
        );
    }
}


