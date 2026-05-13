// File 3: Abstract Class sebagai pondasi dasar seluruh agen
public abstract class Agent {
    protected String name;
    private int hp; // Private agar tidak bisa diakses langsung (Encapsulation)

    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public int getHp() {
        return hp;
    }

    // Setter dengan validasi logic untuk keamanan data
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            // Melempar exception jika HP mencapai batas kritis (Throw Exception)
            throw new DeadAgentException("CRITICAL: Agen " + name + " telah gugur dalam tugas!");
        }
        this.hp = hp;
    }

    public abstract void ultimateSkill();
}
