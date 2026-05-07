// Abstract class with the template method
abstract class Beverage {

    // Template method
    final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    // Common steps implemented in the abstract class
    void boilWater() {
        System.out.println("Boiling water");
    }

    void pourInCup() {
        System.out.println("Pouring into cup");
    }

    // These methods must be implemented by subclasses
    abstract void brew();
    abstract void addCondiments();

    // This is a hook. Subclasses can override this, but the default behavior is to return true.
    boolean customerWantsCondiments() {
        return true;
    }
}

