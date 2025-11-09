 class Functions {
    String branchName;
    int CupsSold;

public void classFun(String S, String P){
    System.out.println("Class In side a class" + S + P);
}


     public static void main(String[] args){
        Functions F1 = new Functions();
        F1.branchName = "OE_HYD";
        String Arun = " + QA";
        F1.classFun(" + Little Hearts....", Arun);

        Functions F2 = new Functions();
        F2.branchName = "QA_HYD";
        F2.CupsSold = 8;
        F2.classFun("Gangapuram", " Arun");

}

}

/**
 * 1. First create the function and then create the object of it then call the function.
 * 2. We can send the parameter in to the function.
 * 3. We can create the multiple objects for the same class.
 *
 */