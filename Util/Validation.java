/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import Data.Worker;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Validation {
    private Scanner sc = new Scanner(System.in);
    public String checkInputString(String msg) {
        //loop until user input correct
        while (true) {
            System.out.print(msg);
            String result = sc.nextLine();
            if (result.trim().isEmpty() || result.length() == 0) {
                System.out.println("Please not empty.... ");
            } else {
                return result;
            }
        }
    }
    public int checkInputInt(String msg,int min , int max){
        while (true) {
            String nhap = checkInputString(msg);
            try {
                int res = Integer.parseInt(nhap);
                if(min <= res && res <= max){
                    return res;
                }
                System.out.println("Please enter from " + min + " to " + max);
            } catch (Exception e) {
                System.out.println("Please not error input....");
            }
        }
    }
    public int checkSalary(String msg, int min){
        while (true) {  
            String nhap = checkInputString(msg);
            try {
                int res = Integer.parseInt(nhap);
                if(res > min){
                    return res;
                }
                System.out.println("Salary must be greater than " + min);
            } catch (Exception e) {
                System.out.println("Error input, please enter again....");
            }
        }
    }
    public Worker checkIDexist(List<Worker> list,String code){
        for (Worker worker : list) {
            if(worker.getCode().equals(code)){
                return worker;
            }
        }
        return null;
    }//findworker by code
    
}
