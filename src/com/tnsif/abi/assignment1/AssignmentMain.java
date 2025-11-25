package com.tnsif.abi.assignment1;

import com.tnsif.abi.assignment1.employee.Developer;
import com.tnsif.abi.assignment1.employee.Manager;
import com.tnsif.abi.assignment1.utilities.EmployeeUtilities;

public class AssignmentMain {

    public static void main(String[] args) {

        Manager manager = new Manager("Abi", 101, 75000, 5000);
        Developer developer = new Developer("Hari", 202, 65000, "Java");

        EmployeeUtilities util = new EmployeeUtilities();

        System.out.println("=== Manager Details ===");
        util.printManagerDetails(manager);

        System.out.println("\n=== Developer Details ===");
        util.printDeveloperDetails(developer);
    }
}