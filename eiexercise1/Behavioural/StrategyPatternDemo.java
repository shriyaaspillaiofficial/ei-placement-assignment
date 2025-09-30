// Strategy Interface
interface RouteStrategy {
    void buildRoute(String start, String end);
}

// Concrete Strategy A: Car Route
class CarStrategy implements RouteStrategy {
    @Override
    public void buildRoute(String start, String end) {
        System.out.println("Building a route for CAR:");
        System.out.println("Calculating shortest road path from " + start + " to " + end + " (15 mins).");
    }
}

// Concrete Strategy B: Walking Route
class WalkingStrategy implements RouteStrategy {
    @Override
    public void buildRoute(String start, String end) {
        System.out.println("Building a route for WALKING:");
        System.out.println("Finding pedestrian-friendly paths from " + start + " to " + end + " (45 mins).");
    }
}

// Context: Navigation App
class Navigator {
    private RouteStrategy routeStrategy;

    public void setRouteStrategy(RouteStrategy routeStrategy) {
        this.routeStrategy = routeStrategy;
    }

    public void navigate(String start, String end) {
        if (routeStrategy == null) {
            System.out.println("Error: Route strategy not set.");
            return;
        }
        System.out.println("\n--- Starting Navigation ---");
        routeStrategy.buildRoute(start, end);
        System.out.println("--- Navigation Complete ---");
    }
}

public class StrategyPatternDemo {
    public static void main(String[] args) {
        Navigator navigator = new Navigator();
        String startPoint = "Home";
        String endPoint = "Work";

        // Use Car Strategy
        navigator.setRouteStrategy(new CarStrategy());
        navigator.navigate(startPoint, endPoint);

        // Change Strategy to Walking at runtime
        navigator.setRouteStrategy(new WalkingStrategy());
        navigator.navigate(startPoint, endPoint);
    }
}