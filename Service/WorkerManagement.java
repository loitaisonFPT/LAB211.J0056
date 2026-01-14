/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Data.SalaryHistory;
import Util.Validation;
import java.util.List;
import Data.Worker;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
/**
 *
 * @author Admin
 */
public class WorkerManagement {
    private Validation vali = new Validation();
    private List<Worker> workers = new ArrayList<>();
    private List<SalaryHistory> history = new ArrayList<>();
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    public void addWorker(){
        System.out.println("--------- ADD WORKER ---------");
        String code;
        while (true) {            
            code = vali.checkInputString("Enter Code: ");
            if(vali.checkIDexist(workers, code) == null){
                break;
            }
            System.out.println("Code is exist please enter again....");
        }
        
        String name = vali.checkInputString("Enter Name: ");
        int age = vali.checkInputInt("Enter Age: ", 18, 50);
        int salary = vali.checkSalary("Enter Salary: ", 0);
        String worklocate = vali.checkInputString("Enter work location: ");
        Worker newwworker = new Worker(code, name, age, salary, worklocate);
        workers.add(newwworker);
        System.out.println("Add successfully!!!!");
    }
    public void UpdateSalary(String status){
    // TODO: find worker by code
        // TODO: increase/decrease salary
        // TODO: save salary history
        System.out.println("---------- " + status + " Salary ----------");
        String code;
        while (true) {            
            code = vali.checkInputString("Enter Code: ");
            if(vali.checkIDexist(workers, code) != null){
                break;
            }
            System.out.println("Code is not exist please enter again....");
        }
        int changesal = vali.checkSalary("Enter Salary: ", 0);
        //have code and salary
        Worker check = vali.checkIDexist(workers, code);
        switch (status) {
            case "UP":
                check.setSalary(check.getSalary() + changesal);
                break;
            case "DOWN":
                check.setSalary(check.getSalary() - changesal);
                break;
        }
        System.out.println("UPDATE SUCCESSFULLY..........");
        SalaryHistory salhis = new SalaryHistory(status,new Date(), code, check.getName(), check.getAge(), check.getSalary(), check.getWorkLocation());
        history.add(salhis);
    }
    public void displayInfo(){
        
        System.out.println("----------------- DISPLAY INFORMATION SALARY -----------------");
        System.out.printf("%-7s%-15s%-5s%-10s%-10s%-20s\n", "Code", "Name", "Age",
                "Salary", "Status", "Date");
        Collections.sort(history, (h1, h2) ->
                h1.getCode().compareToIgnoreCase(h2.getCode())
        );
        for (SalaryHistory salaryHistory : history) {
            System.out.printf("%-7s%-15s%-5s%-10s%-10s%-20s\n", "W " + salaryHistory.getCode()
                                                                      , salaryHistory.getName()
                                                                      , salaryHistory.getAge(),
                                                                        salaryHistory.getSalary()
                                                                      , salaryHistory.getStatus(),
                                                                        sdf.format(salaryHistory.getDate()));
            System.out.println("");
        }
    }
    public void menu(){
        while (true) {            
            System.out.println("=============== WORKER MANAGEMENT ===============");
            System.out.println("Add Worker");
            System.out.println("Up Salary");
            System.out.println("Down Salary");
            System.out.println("Display Information Salary");
            System.out.println("Exit");
            int choice = vali.checkInputInt("Enter your choice: ", 1, 5);
            switch (choice) {
                case 1:
                    addWorker();
                    break;
                case 2:
                    UpdateSalary("UP");
                    break;
                case 3:
                    UpdateSalary("DOWN");
                    break;
                case 4:
                    displayInfo();
                    break;
                case 5:
                    System.out.println("EXITING.....");
                    return;
            }
        }
    }
    
}
