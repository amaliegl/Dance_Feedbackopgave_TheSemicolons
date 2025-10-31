public class Breakdancer extends Dancer{

    public Breakdancer(String name, String style) {
        super(name, style);
    }

    @Override
    public void dance() {
        System.out.println("Breakdancer " + super.name + " does " + super.style + " and makes spins and headspins"); //for consistency we have kept everything in english, but we are aware that the assignment suddenly changed to danish
    }
}
