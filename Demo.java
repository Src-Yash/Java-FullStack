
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

@FunctionalInterface 
interface A{
  void show();
}

public class Demo{
  public static void main(String s[]){
    A obj = () -> System.out.println("in show");
    obj.show();
  }
}