public class InnerClass {
    String branchName = "Boom!!!";
    class Thikka{
        String evariki = "neke";
    }
    // Main method
    public static void main(String[] args) {
        InnerClass branch1 = new InnerClass();
        System.out.println(branch1.branchName);
        InnerClass.Thikka th = branch1.new Thikka();
        System.out.println(th.evariki);
    }


}
