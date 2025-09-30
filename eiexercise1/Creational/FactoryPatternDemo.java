// Product Interface
interface Pizza {
    void prepare();
    void bake();
}

// Concrete Product A
class CheesePizza implements Pizza {
    @Override
    public void prepare() {
        System.out.println("Preparing Cheese Pizza: Tossing dough, adding mozzarella.");
    }
    @Override
    public void bake() {
        System.out.println("Baking for 25 minutes at 350.");
    }
}

// Concrete Product B
class VeggiePizza implements Pizza {
    @Override
    public void prepare() {
        System.out.println("Preparing Veggie Pizza: Adding peppers, onions, and mushrooms.");
    }
    @Override
    public void bake() {
        System.out.println("Baking for 20 minutes at 400.");
    }
}

// The Factory: Responsible for creating objects
class SimplePizzaFactory {
    public Pizza createPizza(String type) {
        Pizza pizza = null;
        if (type.equals("cheese")) {
            pizza = new CheesePizza();
        } else if (type.equals("veggie")) {
            pizza = new VeggiePizza();
        }
        // Could add error handling for unknown types
        return pizza;
    }
}

// Client: Pizza Store
class PizzaStore {
    private SimplePizzaFactory factory;

    public PizzaStore(SimplePizzaFactory factory) {
        this.factory = factory;
    }

    public Pizza orderPizza(String type) {
        Pizza pizza = factory.createPizza(type);
        if (pizza != null) {
            System.out.println("\n--- Ordering a " + type.toUpperCase() + " Pizza ---");
            pizza.prepare();
            pizza.bake();
            System.out.println("Pizza is ready!");
        } else {
            System.out.println("We don't make that type of pizza.");
        }
        return pizza;
    }
}

public class FactoryPatternDemo {
    public static void main(String[] args) {
        SimplePizzaFactory factory = new SimplePizzaFactory();
        PizzaStore store = new PizzaStore(factory);

        store.orderPizza("cheese");
        store.orderPizza("veggie");
        store.orderPizza("pepperoni"); // Non-existent type
    }
}