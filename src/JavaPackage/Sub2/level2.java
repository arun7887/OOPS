package JavaPackage.Sub2;

import JavaPackage.Sub3.level3;

public class level2 {

    class ChaiShop extends level3.Owner {
        String branchName = "Bhai";

        ChaiShop(level3 outer) {
            outer.super(); // attach inner Owner to outer level3 instance
        }
    }

    public static void main(String[] args) {
        level3 outer3 = new level3();
        level2 outer2 = new level2();
        ChaiShop branch1 = outer2.new ChaiShop(outer3);

        System.out.println(branch1.ownerName);
        System.out.println(branch1.branchName);
    }
}

