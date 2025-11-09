public class Method_Overriding {

    // Parent class
    static class Owner {
        String ownername = "Gangapuram Arun";
        int age = 21;
        int num = 123;

        void boom(int a) {
            System.out.println("Boom!!! from Owner with parameter");
        }
    }

    // Child class extending Owner
    static class Owner2 extends Owner {
        @Override
        void boom(int a) {
            System.out.println("Boom!!! from Owner2 overriding with parameter");
        }

        void boom() { // This is just overloading (extra method in child)
            System.out.println("Boom!!! from Owner2 without parameter");
        }
    }

    // Method overloading examples
    void fun() {
        System.out.println(1);
    }

    void fun(int a) {
        System.out.println(2);
    }

    void fun(int a, int b) {
        System.out.println(3);
    }

    void fun(int a, String b) {
        System.out.println(4);
    }

    // Main method
    public static void main(String[] args) {
        Method_Overriding obj = new Method_Overriding();

        // Testing Overloading
        obj.fun();
        obj.fun(10);
        obj.fun(10, 20);
        obj.fun(10, "Arun");

        // Testing Overriding
        Owner parent = new Owner();
        parent.boom(5); // Calls Owner's method

        Owner2 child = new Owner2();
        child.boom();    // Calls Owner2's overloaded method
        child.boom(10);  // Calls Owner2's overridden method
    }
}
