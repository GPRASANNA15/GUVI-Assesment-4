package code.assignment4.Q4;

import java.util.*;

public class student {
    int  grades;
    String name;
    Map<String,Integer> map=new HashMap<>();
    void add(int grade,String name)
    {
        map.put(name,grade);
        System.out.println("added Successfully");

    }
    void remove(String name){
        map.remove(name);
        System.out.println("Removed Successfully");
    }
    void display(String name){
        System.out.println("name: "+name+"The Grade is: "+map.get(name));
    }

    public static void main(String[] args) throws Exception {
        Scanner in=new Scanner(System.in);
        student obj=new student();
        int ch=0;
        String choice;
        try {
            System.out.println("enter the choice:1.add\n2.delete\n3.display");
            ch = in.nextInt();
        }catch(Exception e)
        {
            System.out.println("Input mismatch.enter number");
        }
        do{
         switch(ch) {
             case 1: {
                 System.out.println("enter the name, grade(in marks)");
                 String name = in.next();
                 int grade = in.nextInt();
                 obj.add(grade, name);
                 break;
             }
             case 2: {
                 System.out.println("enter the name to be removed");
                 String name = in.next();
                 obj.remove(name);
                 break;
             }
             case 3: {
                 System.out.println("enter the name of the student to display:");
                 String name = in.next();
                 obj.display(name);
                 break;
             }
             default:
                 System.out.println("invalid choice");
         }
            System.out.println("Do you want to proceed yes|no");
         choice=in.next();
        }while(choice.equalsIgnoreCase("yes"));
    }
}
