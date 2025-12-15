package com.trainning.program;

import java.util.Comparator;

public class EmpSortSalary implements Comparator {

    int empId;
    double empSalary;

    public EmpSortSalary(int empId, double empSalary){
        this.empId=empId;
        this.empSalary =empSalary;
    }

    public double getEmpSalary() {
        return empSalary;
    }

    public static void main(String[] args) {

    }

    @Override
    public int compare(Object o1, Object o2) {
        EmpSortSalary e1 = (EmpSortSalary) o1;
        EmpSortSalary e2 = (EmpSortSalary) o2;

        if (e1.getEmpSalary()>e2.getEmpSalary()){
            return +1;  // Ascending

        } else if (e1.getEmpSalary()<e2.getEmpSalary()) {
            return -1;  //Ascending
        }else {
            return 0;
        }
    }
}
