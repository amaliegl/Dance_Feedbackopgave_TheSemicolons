public class ElectricBoogieDancer extends Dancer{

    public ElectricBoogieDancer(String name, String style) {
        super(name, style);
    }

    @Override
    public void dance() {
        System.out.println("Electric boogie dancer " + super.name + " does " + super.style + " and makes robot like movements");
    }

    public void popAndLock(){
        System.out.println("Electric boogie dancer " + super.name + " does a Pop and Lock");
    }
}
