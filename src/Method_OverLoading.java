public class Method_OverLoading {
    /**
     * Method OverLoading: Same Method but it should  be different any of the below
     * --> Number of parameters
     * --> Type of parameters
     * --> Order of parameters
     *
     */
void fun(){
    System.out.println(1);
}
void  fun(int a){
    System.out.println(2);
}
void fun(int a, int b){
    System.out.println(3);
}
void fun(int a, String b){
    System.out.println(4);
}

    // Main method
    public static void main(String[] args) {
        Method_OverLoading o1 = new Method_OverLoading();
        o1.fun();
        o1.fun(1);
        o1.fun(2, 2);
        o1.fun(1, "Boom!!!");


    }



}
