public class Why_Oops {
    /**
     * class Tea_Point{
     *
     * String BranchName;
     * int cupsSold;
     * int pricePerCup;
     *
     * public void classFun(String s){ // we can write the methods in the class and we can call them
     *     System.out.println("I am in the class" + s);
     *
     * }
     *
     *
     * }
     *
     * class main{
     *       public static void fun(){
     *           System.out.println("I am in function");
     *       }
     *
     *
     *     public static void main(string[] args){
     *
     *         Tea_Point branch1=new Tea_Point(); // Object Creation by using this we can store the variable data supperatly for every object creation
     *         branch1.BranchName="TeaPoint_1";
     *         branch1.cupsSold=150;
     *         branch1.pricePerCup= 15;
     *         System.out.println("Branch_Name" + branch1.BranchName); // dot operator we can use and call the variables
     *         System.out.println("cupsSold_is" + branch1.cupsSold);
     *         branch1.classFun("boom"); //we are calling the function from the class we can pass the parameters also.
     *
     *
     *         Tea_Point branch2=new Tea_Point(); // For every object the variable data will be different and it will changed
     *         branch2.BranchName="TeaPoint_2";
     *         branch2.cupsSold="200";
     *         System.out.println("BranchName : " + BranchName);
     *         System.out.println("cupsSold : " + cupsSold);
     *
     *
     *
     *
     *
     *
     *
     *
     *     }
     * }
     *
     *
     */





    String branchname;
    int cupSold;
    int pricepercup;
    int numberofemployees;
    public Why_Oops(String branchname, int cupSold, int pricepercup, int numberofemployees) {
        this.branchname = branchname;
        this.cupSold = cupSold;
        this.pricepercup = pricepercup;
        this.numberofemployees = numberofemployees;

        }

        void display () {
            System.out.println("BranchName " + branchname);
            System.out.println("cupSold " + cupSold);
            System.out.println("pricepercup " + pricepercup);
            System.out.println("numberofemployees " + numberofemployees);
        }





    public static void main(String[] args) {
        /**
         * Below is the tradential way to write the java code.
         * But to reduce the number of lines in the code we can use the oops where the user can create the methods and objcts and call them in the multipke type
         *
         */

        //Branch 1
        String branchName1 = "TeaHub_1";
        int cupSold1 = 4;
        int PricePerCup = 5;
        int NumberOfEmployees1 = 2;

        //Branch 2
        String branchName2 = "TeaHub_2";
        int cupSold2 = 2;
        int PricePerCup2 = 5;
        int NumberOfEmployees2 = 5;

        //Branch 3
        String branchName3 = "TeaHub_3";
        int cupSold3 = 2;
        int PricePerCup3 = 5;
        int NumberOfEmployees3 = 5;

        //Branch 4
        String branchName4 = "TeaHub_4";
        int cupSold4 = 2;
        int PricePerCup4 = 5;
        int NumberOfEmployees4 = 5;

        System.out.println(branchName4);
        System.out.println(cupSold4);
        System.out.println(PricePerCup4);
        System.out.println(NumberOfEmployees4);



     // should be instance method
        /**
         * The below is the object creation and calling by this we can give the input data and call by using the object
         */
        Why_Oops branch1 = new Why_Oops("TeaShop1", 4,5,2);
        branch1.display();
        Why_Oops branch2=new Why_Oops("Tea_Shop2",100,15,4);
        branch2.display();



    }
}
