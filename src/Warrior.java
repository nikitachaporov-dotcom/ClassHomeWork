public class Warrior extends Unit{
    int armor;

    public Warrior(String name, int hp, int attack,int armor){
        super(name, hp, attack);
        this.armor = armor;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Защита: " + armor);
        System.out.println();
    }

    public void takeDmg(int dmg) {
        int tDmg;
        if (armor > 0){
            tDmg = dmg / 2;
            armor--;
            System.out.println("Но " + this.name + " Снизил его щитом и получил только " + tDmg + " Урона");
            System.out.println();
        }else{
            tDmg = dmg;
        }
        hp -= tDmg;
   }

    @Override
    public void attack(Unit unit){
        System.out.println(this.name + " нанёс " + unit.name + " " + this.attack + " урона!");
        System.out.println();
        unit.takeDmg(this.attack);

    }
}
