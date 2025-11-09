package JavaPackage;

public class SameClass2 {

    public static void main(String[] args) {
        SameClass1 outer = new SameClass1();   // Create outer class object
        SameClass1.ChaiShop branch1 = outer.new ChaiShop(); // Create inner class object
        System.out.println(branch1.branchName);
    }
}
