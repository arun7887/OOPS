public class Interface {

    // Multiple Inheritance Example using Interfaces

    /**
     * 1. In an interface, variables are implicitly public, static, and final.
     * 2. Interfaces can only declare method signatures (no body unless it's default/static).
     */

    // First interface
    interface Owner {
        String ownerName = "Animuthyam";
        int age = 71;
        int nnum = 123;

        void displaynumberofcups();
    }

    // Second interface
    interface ChaiPadiSupplier {
        String supplyType = "Tea Powder";
    }

    // Class implementing both interfaces
    class ChaiShop implements Owner, ChaiPadiSupplier {
        String shopName = "Boom!!!!";

        // Custom method
        void displayDetails() {
            System.out.println("Shop Name: " + shopName);
            System.out.println("Owner Name: " + ownerName);
            System.out.println("Owner Age: " + age);
            System.out.println("Number: " + nnum);
            System.out.println("Supply Type: " + supplyType);
        }

        // Implementing interface method
        @Override
        public void displaynumberofcups() {
            System.out.println("Number of cups: 4");
        }
    }

    // Main method
    public static void main(String[] args) {
        Interface demo = new Interface();
        ChaiShop branch1 = demo.new ChaiShop();
        branch1.displayDetails();
        branch1.displaynumberofcups();
    }
}
