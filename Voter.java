package code.assignment4.Q2;

public class Voter {
    String name;
    int voterId,age;
    Voter(String name,int voterId,int age)  throws AgeException {
        this.age = age;
        if (age <18) {
            throw new AgeException("invalid age for voter");
        }
        this.voterId = voterId;
        this.name = name;
    }
      void display(){
            System.out.println("name:"+name);
            System.out.println("age:"+age);
            System.out.println("voter ID:"+voterId);

    }

    public static void main(String[] args){
        try {
            Voter obj = new Voter("Prasanna", 123, 17);
            obj.display();
        }
        catch(AgeException e)
        {
            System.out.println("AgeException:"+e);
        }
    }
}
class AgeException extends Exception{
    AgeException(String msg){
        super(msg);
    }
}
