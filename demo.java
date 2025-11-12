package code.assignment4.Q5;

import java.util.*;

public class demo {
    Scanner in=new Scanner(System.in);
    Stack<Integer> stack=new Stack<>();
    void push(List<Integer> list){
        List<Integer> list1=new ArrayList<>(list);
        for(Integer i:list1) {
            stack.push(i);
        }
        System.out.println(stack);
        System.out.println("Added Successfully");
    }
    void pop(){
        if(stack.isEmpty()){
            System.out.println("stack is empty and can't pop");
        }
        else{
            System.out.println("the popped element is:"+stack.pop());
        }
    }
    public void checkEmpty(){
        if(stack.isEmpty())
        {
            System.out.println("Stack is empty");
        }
        else{
            System.out.println(stack);
        }

    }
    public static void main(String[] args) {
        String output="";
        List<Integer> list=new ArrayList<>();
        list= Arrays.asList(1,2,3,4);
        demo obj=new demo();
        Scanner in=new Scanner(System.in);
        do {
            System.out.println("Choices:1.Add to stack\n2.Remove from stack\n3.Checking stack is empty");
            int ch = in.nextInt();

            switch (ch) {
                case 1: {
                    obj.push(list);
                    System.out.println("Added Successfully");
                    break;
                }
                case 2: {
                    obj.pop();
                    break;
                }
                case 3: {
                    obj.checkEmpty();
                    break;
                }
            }
            System.out.println("do you wish to proceed:yes|no");
            output=in.next();
        }while(output.equalsIgnoreCase("yes"));

    }
}

