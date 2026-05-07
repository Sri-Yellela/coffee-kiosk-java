// Main class to demonstrate the pattern
public class TemplateMethodPatternDemo {
    public static void main(String[] args) {
        Tea myTea = new Tea();
        Coffee myCoffee = new Coffee();

        System.out.println("Making tea...");
        myTea.prepareRecipe();

        System.out.println("\nMaking coffee...");
        myCoffee.prepareRecipe();
    }
}