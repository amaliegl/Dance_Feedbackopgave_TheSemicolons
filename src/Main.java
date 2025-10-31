import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Dancer dancer1 = new ElectricBoogieDancer("Brittany", "Electric boogie");
        Dancer dancer2 = new Breakdancer("Jytte", "Breaking");
        Dancer dancer3 = new ElectricBoogieDancer("Joshua", "Electric boogie");
        Dancer dancer4 = new Breakdancer("Raygun", "Breaking");
        Dancer dancer5 = new TikTokDancer("Hoppe Trold", "Jumping");

        ArrayList<Dancer> dancers = new ArrayList<>();
        dancers.add(dancer1);
        dancers.add(dancer2);
        dancers.add(dancer3);
        dancers.add(dancer4);
        dancers.add(dancer5);

        System.out.println("-------Dancer moves-------");
        for (Dancer e: dancers) {
            e.dance();
        }

        System.out.println("\n-------Pop and Lock-------");
        for (Dancer e: dancers) {
            if (e instanceof ElectricBoogieDancer){
                ((ElectricBoogieDancer) e).popAndLock();
            }
        }
        System.out.println();
        System.out.println("-------Dance duel-------");

        DanceBattle battle1 = new DanceBattle();
        battle1.danceBattle(dancer5, dancer3);
    }
}