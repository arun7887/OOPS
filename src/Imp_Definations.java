 //Public : By Keeping the Public as in front of methods and variables then it can be get access any where from the class.
 //Private : By Keeping the Private as in front of methods and variables then it can be access with in the call but it can be access in the another class.
//Public for Functions: It can be accessed accorss all the classes.
//Private for the functions:

    public class Imp_Definations {
        // Public method
        public void Section_A() {
            System.out.println("This is Section A");
        }

        // Private method
        private void Section_B() {
            System.out.println("This is Section B");
        }

        // Nested class with main method
        public static class IMP2 {
            public static void main(String[] args) {
                Imp_Definations SECTIONS = new Imp_Definations();
                SECTIONS.Section_A(); // Works
                // SECTIONS.Section_B(); // ❌ Cannot access since it's private
            }
        }
    }


