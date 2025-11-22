package Table;

public class Food {
    double amount;
    public boolean equals(Food food) {
        return this.amount == food.amount;
    }
    public static void lay() {

        Food part1 = new Food();
        part1.amount = Math.random();

        Food part2 = new Food();
        part2.amount = Math.random();

        if(part1.equals(part2)) {
            System.out.println("Oh, they eated everything");
        }
        else {
            System.out.println("Something is steal on the table");
        }

    }
}