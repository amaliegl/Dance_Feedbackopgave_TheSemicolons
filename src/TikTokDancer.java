public class TikTokDancer extends Dancer{

    public TikTokDancer (String name, String style){
        super(name, style);
    }


    public void dance() {
        System.out.println("TikTok dancer " + super.name + " does " + super.style + " and dances awkwardly in public whilst recording");
    }
}
