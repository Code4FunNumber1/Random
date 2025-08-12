public class Main {

    public static void main(String[] args) {

        int randomInt = getRandomInt(1, 10);
        System.out.println("Random Number: " + randomInt);
        System.out.println("Coin Flip: " + flipCoin());
        System.out.println("Dice Roll: " + rollDice());
        System.out.println("Spin" + spinner());
        System.out.println("Lottery Numbers: ");
        for (int i = 0; i < 5; i++) {
            System.out.println(loto());
        }

    }


    private static int getRandomInt(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static String flipCoin() {
        if (Math.random() < 0.5) {
            return "Heads";
        } else {
            return "Tails";
        }
    }

    private static int rollDice() {
        return getRandomInt(1, 6);
    }

    private static int spinner() {
        return getRandomInt(1, 8);
    }

    private static int loto() {
        return getRandomInt(1, 99);
    }

}
