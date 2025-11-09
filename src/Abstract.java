public class Abstract {
    /**
     * 1. We can not create the object for the abstract class if we want to create the object then we need
     * to create the child new class and then we can create the obeject of the child class and we can get the values of the abstract
     * 2. Abstract class should be overridden in the child class if not they will throw the error
     * 3. Abstract class can have the normal method
     * 4. Abstract methods can be written only inside the abstract class
     *
     */

    static abstract class A{
    int a = 5;
    abstract void fun();
    void Normalmethod(){
        System.out.println("It's a normal method ");
    }
    }
static class  D extends A{
    @Override
     void fun(){
         System.out.println("Abstract methods should be overridden");
     }
    }
class main{
    public void main(String[] args){
        D c= new D();
        System.out.println(c.a);

    }

}
}
