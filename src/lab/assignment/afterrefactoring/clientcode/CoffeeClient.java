package lab.assignment.afterrefactoring.clientcode;

import lab.assignment.afterrefactoring.Americano;
import lab.assignment.afterrefactoring.Cappuccino;
import lab.assignment.afterrefactoring.CoffeeMaker;
import lab.assignment.afterrefactoring.Mocha;

public class CoffeeClient {

    public static void main(String[] args) {
        CoffeeMaker coffee = new Mocha();
        coffee.prepareCoffee();

        System.out.println("********************");

        coffee = new Cappuccino();
        coffee.prepareCoffee();

        System.out.println("********************");

        coffee = new Americano();
        coffee.prepareCoffee();
    }
}
