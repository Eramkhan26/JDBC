package com.shine;

public class EmployeePreparedDemo {
    public static void main(String[] args) {
        EmployeeDao dao=new EmployeeDao();
        try {
            dao.addEmployee("Charlie", 50000);
            dao.addEmployee("Diana", 72000);

            dao.listEmployees();

            dao.updateSallary(1, 70000);
            dao.deleteEmployee(2);

            dao.listEmployees();

            dao.findById(1);   // Look up an existing employee
            dao.findById(100);

        }
        catch (Exception e) {

        }
    }
}
