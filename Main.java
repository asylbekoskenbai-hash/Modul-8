public class Main {
    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern ===");

        Beverage beverage1 = new Espresso();
        beverage1 = new Milk(beverage1);
        beverage1 = new Sugar(beverage1);
        System.out.println(beverage1.getDescription() + " $" + beverage1.cost());

        Beverage beverage2 = new Tea();
        beverage2 = new WhippedCream(beverage2);
        beverage2 = new Chocolate(beverage2);
        System.out.println(beverage2.getDescription() + " $" + beverage2.cost());

        Beverage beverage3 = new Latte();
        beverage3 = new VanillaSyrup(beverage3);
        beverage3 = new Chocolate(beverage3);
        System.out.println(beverage3.getDescription() + " $" + beverage3.cost());

        Beverage beverage4 = new Mocha();
        beverage4 = new Milk(beverage4);
        beverage4 = new Sugar(beverage4);
        beverage4 = new WhippedCream(beverage4);
        System.out.println(beverage4.getDescription() + " $" + beverage4.cost());

        System.out.println("\n=== Adapter Pattern ===");

        IPaymentProcessor paypalProcessor = new PayPalPaymentProcessor();
        IPaymentProcessor stripeProcessor = new StripePaymentAdapter(new StripePaymentService());
        IPaymentProcessor squareProcessor = new SquarePaymentAdapter(new SquarePaymentService());

        paypalProcessor.processPayment(100.00);
        stripeProcessor.processPayment(150.50);
        squareProcessor.processPayment(75.25);
    }
}

abstract class Beverage {
    protected String description = "Unknown beverage";

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}

class Espresso extends Beverage {
    public Espresso() {
        description = "Espresso";
    }

    @Override
    public double cost() {
        return 1.99;
    }
}

class Tea extends Beverage {
    public Tea() {
        description = "Tea";
    }

    @Override
    public double cost() {
        return 1.50;
    }
}

class Latte extends Beverage {
    public Latte() {
        description = "Latte";
    }

    @Override
    public double cost() {
        return 2.49;
    }
}

class Mocha extends Beverage {
    public Mocha() {
        description = "Mocha";
    }

    @Override
    public double cost() {
        return 2.79;
    }
}

abstract class BeverageDecorator extends Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription();
    }

    @Override
    public double cost() {
        return beverage.cost();
    }
}

class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.30;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.10;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.40;
    }
}

class Chocolate extends BeverageDecorator {
    public Chocolate(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Chocolate";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.50;
    }
}

class VanillaSyrup extends BeverageDecorator {
    public VanillaSyrup(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Vanilla Syrup";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.45;
    }
}

interface IPaymentProcessor {
    void processPayment(double amount);
}

class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount + " via PayPal.");
    }
}

class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Processing transaction of $" + totalAmount + " via Stripe.");
    }
}

class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }

    @Override
    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}

class SquarePaymentService {
    public void pay(double amount) {
        System.out.println("Paying $" + amount + " using Square.");
    }
}

class SquarePaymentAdapter implements IPaymentProcessor {
    private SquarePaymentService squareService;

    public SquarePaymentAdapter(SquarePaymentService squareService) {
        this.squareService = squareService;
    }

    @Override
    public void processPayment(double amount) {
        squareService.pay(amount);
    }
}