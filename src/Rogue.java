import java.util.concurrent.ThreadLocalRandom;

public class Rogue extends Unit{
    boolean stealth;

    public Rogue(String name, int hp, int attack, boolean Stealth){
        super(name, hp, attack);
        this.stealth = Stealth;
    }

    @Override
    public void info() {
        super.info();
        System.out.println(stealth ? "Герой скрылся в тенях" : "Герой обнаружен");
        System.out.println();
    }

    public void takeDmg(int dmg) {
        int tDmg;
        if (stealth){
            tDmg = 0;
            stealth = false;
            System.out.println("Но " + this.name + " Скрылся и избежал урона");
            System.out.println();

        }else{
            tDmg = dmg;
        }

        hp -= tDmg;

        int roll = ThreadLocalRandom.current().nextInt(1, 101);
        if (roll <= 30){
            stealth = true;
        }
    }

    @Override
    public void attack(Unit unit){
        int dmg;

        if (stealth){
            dmg = attack * 3;
            System.out.println(this.name + " нанёс атакой из тени " + unit.name + " " + dmg + " урона!");
        }else {
            dmg = attack;
            System.out.println(this.name + " нанёс " + unit.name + " " + dmg + " урона!");
        }

        System.out.println();
        unit.takeDmg(dmg);

        int roll = ThreadLocalRandom.current().nextInt(1, 101);
        if (roll <= 30){
            stealth = true;
        }
    }
}
