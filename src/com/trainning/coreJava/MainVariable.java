package com.trainning.coreJava;



public class MainVariable {

   public static void main(String args[]) {
     
      // local variable
      LocalVariable obj1 = new LocalVariable();
      obj1.showAge();

      //instance variable
      InstanceVariable obj2 = new InstanceVariable("Yash", 20000.0);
      obj2.printEmp();

      // Static variable
      StaticVariable.salary = 1000;
      System.out.println(StaticVariable.DEPARTMENT + "average salary:" + 
         StaticVariable.salary);
   }
}

