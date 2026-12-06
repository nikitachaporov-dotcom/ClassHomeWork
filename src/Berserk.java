public class Berserk extends Unit{
    int rage;
    int rageTime;

    public Berserk(String name, int hp, int attack, int rage){
        super(name, hp, attack);
        this.rage = rage;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Очки ярости: " + rage);
        System.out.println();
    }

    public void takeDmg(int dmg) {
        int tDmg;
        if (rage >= 5){
            tDmg = 0;
            hp += 20;
            rage = 0;
            rageTime = 3;
            System.out.println("Но " + this.name + " впал в ярость, избежал урона, исцелился на 20 ОЗ и увеличил свой урон на 5 в течении 3 ходов");
            System.out.println();
        }else{
            rage++;
            tDmg = dmg;
        }
        hp -= tDmg;
    }

    @Override
    public void attack(Unit unit){
        int dmg = attack;
        if (rageTime > 0){
            dmg += 5;
            rageTime--;
        }

        System.out.println(this.name + " нанёс " + unit.name + " " + dmg + " урона!");
        System.out.println();
        unit.takeDmg(dmg);

    }
}
