// File 5: Subclass Cyborg yang berfokus pada kekuatan tempur fisik
public class Cyborg extends Agent {
    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void ultimateSkill() {
        System.out.println(name + ": Menembakkan Laser Plasma!");
    }
}
