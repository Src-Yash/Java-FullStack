


// enum Status{
//   Running, Failed, Pending, Success;
// }

// public class Demo{
//   public static void main(String a[]){
//     int i=5;
//     Status s=Status.Running;
//     System.out.println(s);

//   }
// }
// 
// class A{
//    public void showwhateverthatismentionedthere(){
    
//     System.out.println("in A show");
//    }
// }
// class B extends A{
//   public void showwhateverthatismentionedthere(){
//     System.out.println("in B show");
//    }
// }

// public class Demo{
//   public static void main(String a[]){
//     B obj = new B();
//     obj.showwhateverthatismentionedthere();
//   }
// }

// @FunctionalInterface 
// interface A{
//   void show();
// }

// public class Demo{
//   public static void main(String s[]){
//     A obj = () -> System.out.println("in show");
//     obj.show();
//   }
// }

// class YashException extends RuntimeException{
 
//   public YashException(String string) {
    
//     super(string);
//   }
// }
// public class Demo{
//   public static void main(String s[]){
//     int i=0;
//     int j=0;
//     int nums[]=new int[5];


//     try{
//       j=18/i;
//       System.out.println(nums[3]);
//       System.out.println(nums[5]);
//       if(j==0)      
//         throw new YashException("i don't want to print this");
      
//     }
//     catch(YashException e){
//       j=18/1;
//       System.out.println("cannot divide cause you know");
//     }
  
//     catch(Exception e){
//       System.out.println("no possible"+ e);
//     }

//     System.out.println(j);
//     System.out.println("byebye");
//   }
// }/
// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.Scanner;

// public class Demo{
//   public static void main(String a[]) throws IOException{
//     System.out.println("enter a number");
//     // InputStreamReader in = new InputStreamReader(System.in);
//     // BufferedReader bf = new BufferedReader(in);

//     Scanner sc =new Scanner(System.in);
//     int num=sc.nextInt(); 
//     System.out.println(num);
//   }
// }


// Threads is a lightweight sub process and the smallest unit of execution 
// within a program 


// class A extends Thread{
//   public void run(){
//     for(int i=0;i<5;i++){
//       System.out.println("HI");
//     }
//   }
// }
// class B extends Thread{
//   public void run(){
//     for(int i=0;i<5;i++){
//       System.out.println("HELLO");
//     }
//   }
// }

// public class Demo{
//   public static void main(String a[]){
//     A obj1=new A();
//     B obj2 = new B();

//     System.out.println(obj1.getPriority());

//     // obj1.start();
//     // obj2.start();


//   }
// }
// import java.util.ArrayList;
// import java.util.List;
import java.util.Date;


public class Demo {
   public static void main(String a[]){
      // List<Integer> nums= new ArrayList<Integer>();
      // nums.add(6);
      // nums.add(5);
      // nums.add(4);
      // nums.add(3);
      // nums.add(2);

      // for(Object n:nums){
      //    int num=(Integer)n;
      //    System.out.println(num);
      // }
      // date and time implmentation 

      // Date date=new Date();
      // System.out.println(date);

      // long time = date.getTime();
      // System.out.println(time);

      // java.util.Date sdate=java.util.Date.getDate();
      // System.out.println(sdate);

   
   }
}