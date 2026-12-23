package Inheritance;

public class Employee {
    int id;
    String name;
    double salary;
    String role;
}

class developer extends Employee{
        String ProgLanguage;
}

class manager extends Employee{
    int teamsize;
}

class tester extends Employee{
    String tools;
}
