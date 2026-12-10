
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
public class Demo{
  public static void main(String s[]){
    int i=0;
    int j=0;
    int nums[]=new int[5];


    try{
      j=18/i;
      System.out.println(nums[3]);
      System.out.println(nums[5]);
    }
    catch(ArithmeticException e){
      System.out.println("cannot divide");
    }
    catch(ArrayIndexOutOfBoundsException e){
      System.out.println("stay in your limit");
    }
    catch(Exception e){
      System.out.println("no possible"+ e);
    }

    System.out.println(j);
    System.out.println("byebye");
  }
}