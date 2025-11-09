public class Java_Inheritance {
    /**
     * Inheritance : If a child class import the data of the parent class to the sub child class.
     * Hierichical inheritance : If the more than one child use the parent data.
     * Single level inheritance : When a Single child inherit parent class then it is called as Single level inheritance.
     * Hybrid : mix of two or more of inheritance
     * Multiple : If the single child contains more than 2 parents.
     * Multi Level: If the parent extends the one or more child classes
     *
     */


    static  class Owner{
        String ownername = "Gangapuram Arun";
        int age = 21;
        int num = 123;

        void boom(){
            System.out.println("Boom!!!");
        }
//The data which is present in the ower class will be pasted internally in the other class using the entends key word
    }

    class TeaPoint extends Owner{
        String BranchName = "KPHP";
    }


    // XeroxShop class
    static class XeroxShop extends Owner {

        String branchname;
        int papersold;
        int priceperpaper;

        // Constructor
        XeroxShop(String branchname, int papersold, int priceperpaper) {
            this.branchname = branchname;
            this.papersold = papersold;
            this.priceperpaper = priceperpaper;
        }

        // Example method to calculate total sales
        public int totalSales() {
            return papersold * priceperpaper;
        }
    }

    // Main method
    public static void main(String[] args) {
        XeroxShop xbranch1 = new XeroxShop("Downtown", 100, 2);
        xbranch1.boom();
        System.out.println("Branch: " + xbranch1.branchname);
        System.out.println("Total Sales: " + xbranch1.totalSales());
        System.out.println("owner name" + xbranch1.ownername);
    }
}
