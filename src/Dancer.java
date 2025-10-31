public class Dancer {
    protected String name;
    protected String style;
    protected int point;

    public Dancer(String name, String style){
        this.name = name;
        this.style = style;
    }

    public String getName() {
        return this.name;
    }

    public String getStyle() {
        return this.style;
    }

    public void dance() {
        System.out.println("Dancer is grooving!");
    }

    //showInfo is made as instructed, however not used
    public void showInfo() {
        System.out.println(name + " is this type of dancer: " + style);
    }

    final void introduce() {
        System.out.println(this.name + " dances in the style of " + this.style);
    }

    //Dance is scored with a random integer between 1 and 10 (inclusive)
    public int scoreDance(){
        int score = (int)(Math.random()*10) + 1;
        this.point += score;
        return score;
    }
}

