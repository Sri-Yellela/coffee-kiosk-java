// Concrete class for Coffee
class Coffee extends Beverage {

    @Override
    void brew() {
        System.out.println("Dripping coffee through filter");
    }

    @Override
    void addCondiments() {
        System.out.println("Adding sugar and milk");
    }

    // We override the hook method to provide specific behavior for coffee
    @Override
    boolean customerWantsCondiments() {
        // For coffee, we ask the customer if they want condiments
        // In a real application, this could be more complex, like taking user input
        return askCustomerForCondiments();
    }

    // Simulated method to ask the customer if they want condiments
    private boolean askCustomerForCondiments() {
        // Simulated logic to determine customer preference
        return true; // For simplicity, always return true
    }
}