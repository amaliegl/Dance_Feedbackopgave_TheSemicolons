import java.util.concurrent.TimeUnit;

public class DanceBattle  {

    public void danceBattle(Dancer dancer1, Dancer dancer2){
        System.out.println("Welcome to the dance battle between our two dancers!!");
        suspence(1);
        System.out.println("Let's meet our competitors!!");
        suspence(1);
        dancer1.introduce();
        dancer2.introduce();
        suspence(2);

        System.out.println("\nFirst up, " + dancer1.getName());
        suspence(2);

        dancerPerforming(dancer1);
        int scoreDancer1 = dancer1.scoreDance();
        System.out.println(dancer1.getName() + " scores " + scoreDancer1);
        suspence(2);

        System.out.println("\nNext up is " + dancer2.getName());
        suspence(2);
        dancerPerforming(dancer2);
        int scoreDancer2 = dancer2.scoreDance();
        System.out.println(dancer2.getName() + " scores " + scoreDancer2);
        suspence(2);

        System.out.println();
        Dancer winner = determineWinner(dancer1, scoreDancer1, dancer2, scoreDancer2);
        if (winner == null){
            System.out.println("It's a tie!!!!!!");
            suspence(1);
            System.out.println("Incredible!!!!\nThank you for joining us tonight!");
        } else {
            System.out.println("The winner is " + winner.getName() + "!!!");
            System.out.println("What an incredible performance!!\nThank you for joining us tonight!");
        }
    }

    private Dancer determineWinner(Dancer dancer1, int score1, Dancer dancer2, int score2) {
        if (score1 > score2) {
            return dancer1;
        } else if (score1 < score2){
            return dancer2;
        } else {
            return null;
        }
    }

    private void dancerPerforming(Dancer dancer) {
        System.out.println("Look at that " + dancer.getStyle() + "!");
        suspence(2);
        System.out.println("What a performance! Let's see what the judges think");
        suspence(2);
    }

    private void suspence(int seconds) {
        // Sleep code found online, for added suspence
        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }
}
