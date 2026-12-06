public abstract class Unit implements Fight{
    String name;
    int hp;
    int attack;
    public Unit(String name, int hp, int attack){
        this.name = name;
        this.hp = hp;
        this.attack = attack;
    }
    public void info(){
        System.out.println("Класс: " + this.getClass().getName());
        System.out.println("Имя: " + name);
        System.out.println("Здоровье: " + hp);
        System.out.println("Атака: " + attack);
    }

    public boolean isAlive(){
        return this.hp > 0;
    }
}
