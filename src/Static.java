public class Static {
    /**
     * When we keep the static for any of the variable to access that we don't need to create the object of it
     * 1. We can call the static function directly and we can not use the non static variable in the static  function
     *
     * class ChaiShop{
     *          int a=4; // This data will be stored in the variable
     *   static int b=3; // This variable data will be stored in the class
     *    static void fun(){
     *        System.out.printLn(b);
     *    }
      *
     * }
     *
     * class main{
     *     public static void main(String[] args){
     *         ChaiShop.fun();
     *
     *     }
     *
     * }
     *
     *-->  We can make the inner class as static :
     * class Outer{
     *     static class Nested{
     *         static void display(){
     *             System.out.println("Inside static nested class");
     *
     *         }
     *     }
     *
     * }
     *public class main{
     *     public static void main(String[] args){
     *         outer.Nested.display();
     *     }
     *}
     *
     *
     * --> Object creation and it's calling
     * class Parent{
     *     static void display(){
     *         System.out.println("Parent static method");
     *        }
     *     }
     * class Child extends Parents{
     *     static void display(){
     *         System.out.println("Child static method");
     *
     *     }
     * }
     *
     * public class main{
     *     public static void main(String[] args){
     *         Parent obj= new Child();
     *         Child objc= new Child();
     *         obj.display(); //Output will be "Parent static method" because static method belongs to class and it can not be overridden
     *         objc.display();
     *     }
     * }
     *
     *
     *
     *
     */





    static class ChaiShop {
        // static -> one copy shared by the class
        static int cnt = 0;

        // instance -> each object has its own copy
        int bnt = 0;
    }

    public static void main(String[] args) {
        ChaiShop a = new ChaiShop();
        ChaiShop b = new ChaiShop();

        // Using object references to change values (legal but not idiomatic for static)
        a.cnt++;   // increments the single shared 'cnt'
        a.bnt++;   // increments 'a' instance's 'bnt'
        b.cnt++;   // increments the same shared 'cnt' again
        b.bnt++;   // increments 'b' instance's 'bnt'

        System.out.println(a.cnt + " " + a.bnt);
        System.out.println(b.cnt + " " + b.bnt);
        System.out.println(ChaiShop.cnt);
    }
}
