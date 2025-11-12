package code.assignment4.Q1;

import javax.naming.Name;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
    int rollno, age;
    String name, course;

    public Student(int rollno, int age, String name, String course) {
        this.age = age;
        this.name = name;
        this.rollno = rollno;
        this.course = course;
    }

    void display() throws Exception{
        String regex = "^[a-zA-Z ]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(name);
        if (matcher.matches()) {
            if ((age >= 15 && age <= 21)) {
                System.out.println("name:" + name);
                System.out.println("Age:" + age);
                System.out.println("RollNO:" + rollno);
                System.out.println("Course:" + course);
            } else {
                throw new AgeNotWithinRangeException("Your age is not between 15 and 21");
            }
        } else {
            throw new NameNotValidException("The name contains numbers or special characters");
        }
    }
    public static void main(String[] args) throws Exception {
            int rollno, age;
            String name, course;
            Scanner in = new Scanner(System.in);
            System.out.println("enter the Name, RollNo, Age,Course:");
            name = in.next();
            rollno = in.nextInt();
            age = in.nextInt();
            course = in.next();
            Student obj = new Student(rollno, age, name, course);
            obj.display();
        }
    }

class AgeNotWithinRangeException extends Exception{
    AgeNotWithinRangeException(String msg)
    {
        super(msg);
    }
}
class NameNotValidException extends Exception{
    NameNotValidException(String msg){
        super(msg);
    }
}
