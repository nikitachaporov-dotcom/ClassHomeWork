public class Duelist extends Unit{
    int combo;

    public Duelist(String name, int hp, int attack, int combo){
        super(name, hp, attack);
        this.combo = combo;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Комбо ударов: " + combo);
        System.out.println();
    }

    public void takeDmg(int dmg) {
        int tDmg;
        if (combo > 7){
            tDmg = dmg - 3;
            combo--;
            System.out.println("Но " + this.name + " Отпрыгнул и получил только " + tDmg + " Урона");
            System.out.println();
        }else{
            tDmg = dmg;
        }
        hp -= tDmg;
    }

    @Override
    public void attack(Unit unit){
        int dmg = attack + combo;
        System.out.println(this.name + " нанёс " + unit.name + " " + dmg + " урона!");
        System.out.println();
        unit.takeDmg(dmg);

    }
}
