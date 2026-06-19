package com.example.EmployeeDemo;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n=====Emplyoee MENU =====");
            System.out.println("1. Insert employee");
            System.out.println("2. Find employee By ID");
            System.out.println("3. Display All employees");
            System.out.println("4. Update employee");
            System.out.println("5. Delete employee");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                Employee p = new Employee();

                System.out.print("Enter ID: ");
                p.setId(sc.nextInt());

                sc.nextLine();

                System.out.print("Enter Name: ");
                p.setName(sc.nextLine());

                System.out.print("Enter Dept: ");
                p.setDept(sc.nextLine());

                System.out.print("Enter Sal: ");
                p.setSalary(sc.nextDouble());
                

                System.out.print("Enter date ");
                p.setDate(sc.nextLine());
                dao.save(p);

                System.out.println("Employee Saved");
                break;

            case 2:

                System.out.print("Enter ID: ");

                int id = sc.nextInt();

              Employee student = dao.findById(id);

                if (student != null) {

                    System.out.println(student.getId());

                    System.out.println(student.getName());

                    System.out.println(student.getDept());
                    System.out.println(student.getSalary());
                    System.out.println(student.getDate());

                } else {

                    System.out.println("Student Not Found");
                }

                break;

            case 3:

                List<Employee> products = dao.findAll();

                for (Employee pr : products) {

                    System.out.println(
                            pr.getId() + " "
                            + pr.getName() + " "
                            + pr.getDept()+" "
                    +pr.getSalary()+" "
                    +pr.getDate());
                }

                break;

            case 4:

                System.out.print("Enter Student ID: ");

                int updateId = sc.nextInt();

                Employee up = dao.findById(updateId);

                if (up != null) {

                    sc.nextLine();

                    System.out.print("New Name: ");
                    up.setName(sc.nextLine());
                    System.out.print("New Dept: ");
                    up.setDept(sc.nextLine());
                    System.out.print("New sal: ");
                    up.setSalary(sc.nextDouble());
                    System.out.print("New date ");
                    up.setDate(sc.nextLine());

                    dao.update(up);

                    System.out.println("Updated");
                }

                break;

            case 5:

                System.out.print("Enter student ID: ");

                int deleteId = sc.nextInt();

                dao.delete(deleteId);

                System.out.println("Deleted");

                break;

            case 6:

                System.out.println("Thank You");

                sc.close();

                System.exit(0);
            }
        }
    }
}
