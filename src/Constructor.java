

public class Constructor {

    String BranchName;
    int RollNO_;
    int RankQ1;
    /**
     * The use of constrution is by passing the parameters the user can define his desired variable in the parameters.
     *
     * 1. Constructor dosen't have any return type
     * 2. To define the constructor the class name and a function name should be same.
     * 3. Constructor will be called by object creation
     * 4. The Construtor will be called when user create the object of the costructor and the logic which is present in the the construtor will be executed automatically.
     * 5. The user can call the out side object in to the function by using the "this" keyword.
     *
     * ThisKeyword:
     *
     * class TeaPoint{
     *     String branchName;
     *     int cupsSold;
     *     int pricePerCup;
     *
     *     public TeaPoint(String branchName, int cupsSold, int pricePerCup){
     *         System.out.println(branchName); //It will print the data which is passed through the parameter in the constructor by using the Object creation.
     *         System.out.println(this.branchName); //It will print the branchName data which is present outside the constructor.
     *         This.BranchName = branchName;       //In this what ever the data came from the parameter that will be stored in the outside variable.
     *         This.cupsSold = cupsSold;
     *         This.priceperCup = priceperCup;
     *
     *     }
     *
     *     public void revenue(){
     *         System.out.println("Revenue: " +(cupsSold * pricePerCup));
     *     }
     *
     * }
     *
     * public static void main(String[] args){
     *     TeaPoint Branch1 = new TeaPoint( "Tea_Point", 100, 15);
     *     Branch1.revenue();
     * }
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     */


    public  Constructor(String Name, int ROlLNO, int Rank){
    System.out.println("Constructor here");
        System.out.println(Name + " " + ROlLNO +" "+ Rank);
        BranchName = Name; //Here we are storing the Name Variable in to the BranchName
        RollNO_ = ROlLNO;
        RankQ1 = Rank;
        System.out.println(BranchName);
        System.out.println(RollNO_);
        System.out.println(this.BranchName);
        this.BranchName = Name;

    }

    public void display(){ // It will display the variable data which is coming from the constructor
        System.out.println(BranchName);
        System.out.println(RollNO_);
        System.out.println(RankQ1);
    }

    public void Rank(){
        RankQ1+=1;
    }





    public static void main(String[] args){
        Constructor Branch1 = new Constructor("Arun",317,2);
        //Our display Function we will call here so that by calling the function we can print all the things which are present in it.
        Branch1.display();
        System.out.println(Branch1.RankQ1);

        //For Same constructor we can create the many objects
        Constructor Branch2 = new Constructor("Pavan Kumar", 319, 1);
        Branch2.display();
        Branch2.Rank();



    }

}
