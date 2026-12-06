public class Mage extends Unit{
    int mana;

    public Mage(String name, int hp, int attack,int mana){
        super(name, hp, attack);
        this.mana = mana;
    }
    public void takeDmg(int dmg) {
        int tDmg;
        if (mana > 2){
            tDmg = dmg - 1;
            System.out.println("Но " + this.getClass().getName() + " Снизил его магической аурой и получил только " + tDmg + " Урона");
            System.out.println();
        }else{
            tDmg = dmg;
            mana++;
        }
        hp -= tDmg;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Мана: " + mana);
        System.out.println();
    }

    @Override
    public void attack(Unit unit){
        int dmg;

        if (mana >= 5){
            dmg = attack * 2;
            System.out.println(this.name + " потратил 5 маны и нанёс сильным заклинанием " + unit.name + " " + dmg + "  урона!");
            System.out.println();
            mana -= 5;
        }
        else{
            dmg = attack;
            System.out.println(this.name + " нанёс слабым заклинанием " + unit.name + " " + dmg + "  урона!");
            System.out.println();
            mana++;
        }
        unit.takeDmg(dmg);

    }
}
