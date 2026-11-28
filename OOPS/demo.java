package OOPS;

// Object Oriented Programming 
 

// class Calculator
// {
//    int a;

//    public int add(int n1, int n2,int n3)
//    {
//       int r = n1+n2+n3;
//       return r;
//    }

// }

// public class demo {
//    public static void main(String a[])
//    {
//       int num1=4;
//       int num2=5;
//       int num3=6;

//       Calculator calc=new Calculator();
//       int res = calc.add(num1,num2,num3);
//       System.out.println(res);
//    }
// }

// class nums{
//    public int arr{
//       return 0;
//    }
// }

// public class demo{
//    public static void main(String a[]){
//       int nums[]=new int[4];
//       nums[0]=6;
//       nums[1]=3;
//       nums[2]=4;
//       nums[3]=5;
//       for(int i=0;i<=3;i++){
//          System.err.println(nums[i]);
//       }

//    }
// }



// public class demo{
//    public static void main(String a[]){
//       int nums[][]=new int[5][3];  // multi dimensional array
//       for(int i=0;i<5;i++){
//          for(int j=0;j<3;j++){
//             nums[i][j]=(int)(Math.random()*10);  // one decimal random number generate krta hai 

//          }
          
//       }
//       for(int i=0;i<5;i++){
//          for(int j=0;j<3;j++){
//             System.out.print(nums[i][j]+" ");
//          }
//          System.out.println(); 
//       }

//       //  Jagged array

//       int num[][]=new int[3][];
//       num[0]=new int[3];
//       num[1]=new int[4];
//       num[2]=new int[2];
//       // for each loop
//       for(int i=0;i<num.length;i++){
//          for(int j=0;j<num[i].length;j++){
//             num[i][j]=(int)(Math.random()*100);
//          }
//       }

//       for(int n[]:num){
//          for(int m:n){
//             System.out.print(m+" ");
//          }
//          System.out.println();
//       }

//    }
// }

// public class demo{
//    public static void main(String a[]){
//       String s1="Yash";
//       String name = new String("Harsh");
//       System.out.println(name+" hello");
//       System.out.println(s1+" hello");
//    }
// }

// class Human{
//    private int age;
//    private String name;

//    public int getAge(){
//       return age;
//    }
//    public void setAge(int a){
//       age=a;
//    }
//    public void setName(String n){
//       name = n;
//    }
//    public String getName(){
//       return name;
//    }


// }

// public class demo{
//    public static void main(String a[]){

//       Human obj = new Human();
//       System.out.println(obj.getName() + " : " + obj.getAge());
//       obj.setAge(11);
//       obj.setName("Yash");

//       System.out.println(obj.getName() + " : " + obj.getAge());

//    }
// }

// class Human{
//    private int age;
//    private String name;

//    public Human(){
//       System.out.println("in constructor");
//       age=23;
//       name="yash";
//    }
//    public Human(int a, String name){
//       this.age=a;
//       this.name=name;

//    }

//    public int getAge(){
//       return age;
//    }
//    public void setAge(int a){
//       age=a;
//    }
//    public void setName(String n){
//       name = n;
//    }
//    public String getName(){
//       return name;
//    }


// }

// public class demo{
//    public static void main(String a[]){

//       Human obj = new Human();
//       Human obj1 = new Human(3,"yash");
//       // Human obj1 = new Human(); 
//       System.out.println(obj.getName() + " : " + obj.getAge());
//       // obj.setAge(11);
//       // obj.setName("Yash"); // we are not assigning the values
// //then the default value will be called

//       // System.out.println(obj.getName() + " : " + obj.getAge());

//    } 
// }

// class Mobile{
//    String brand; //instance variable
//    int price;    //instance variable
//    String name;  //instance variable

//    public void print(){
//       System.out.println(brand+":"+price+":"+name);
//    }
// }

// public class demo
// {
//    public static void main(String a[]){

//       Mobile obj1=new Mobile();
//       obj1.brand="apple";
//       obj1.price=1500;
//       obj1.name="phone";
      
//       Mobile obj2=new Mobile();
//       obj2.brand="oppo";
//       obj2.price=1000;
//       obj2.name="phone";
   
//       obj1.print();
//       obj2.print();

//    }
// }
// class Mobile{
//    String brand; //instance variable
//    int price;    //instance variable
//    static String name;  //static variable

//    public void print(){
//       System.out.println(brand+":"+price+":"+name);
//    }

//    public static void show(){
//       System.out.println(brand+":"+price+":"+name);
//    }
// }

// public class demo
// {
//    public static void main(String a[]){

//       Mobile obj1=new Mobile();
//       obj1.brand="apple";
//       obj1.price=1500;
//       Mobile.name="phone";
      
//       Mobile obj2=new Mobile();
//       obj2.brand="oppo";
//       obj2.price=1000;
//       Mobile.name="phone";
   
//       obj1.print();
//       obj2.print();

//       // Mobile.print();
//       Mobile.show();

//    }
// }

// class Calc
// {
//    public int add(int n1,int n2){
//       return n1+n2;
//    }
//    public int sub(int n1,int n2){
//       return n1-n2;
//    }
// }

public class demo{
   public static void main(String a[]){
      // Calc obj=new Calc();
      // int r1=obj.add(12,5);
      // int r2=obj.sub(43,5);

   }
}

