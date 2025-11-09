package MyPackages;

public class InSide_Myclass {

    // Inner class extending Owner
    class ChaiShop extends Owner {
        void display(){
        System.out.println(publicn);
        System.out.println(protectedn);
        System.out.println(ownername);
        //System.out.println(privaten);
        }


    }

    public static class MyClass {
        public static void main(String[] args) {
            // First create outer object
            InSide_Myclass outer = new InSide_Myclass();

            // Then inner class object
            InSide_Myclass.ChaiShop ch = outer.new ChaiShop();

            // Accessible variables
            //System.out.println(ch.branchName);
            System.out.println(ch.ownername);
            ch.display();

            // ❌ Not accessible: private variable from Owner
            // System.out.println(ch.privaten);
        }
    }
}
