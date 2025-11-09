package MyPackages;

/**
 * 1. The user ca import the multiplw file code which exixt in the different packages will imported and execuded here.
 * 2. Same files which exists in the packages they don't need the extends they just simply extends the class.
 */

class ChaiShop extends Owner {
    String branchName = "Bhai";
    public String publicn = "pub";
    protected  String protectedn = "prot";
    private String privaten = "priv";
}

public class MyClass {
    public static void main(String[] args) {
        ChaiShop ch = new ChaiShop();

        System.out.println(ch.branchName);
        System.out.println(ch.ownername);
        // System.out.println(privaten); Here the Private variable will not be accessed because it in another class.


    }
}
