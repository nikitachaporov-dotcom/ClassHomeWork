public class Main {
    public static void pause() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args){
        int round = 1;

        Berserk p1 = new Berserk("Vasya", 100, 10, 0);
        Rogue p2 = new Rogue("Petya", 80, 15, false);


        p1.info();
        p2.info();
        pause();

        while (p2.isAlive() && p1.isAlive()){
            System.out.println("Раунд " + round);
            System.out.println();

            System.out.println("Ход " + p1.name + ":");
            p1.attack(p2);
            System.out.println("Итоги атаки " + p1.name + ":");
            p1.info();
            p2.info();
            pause();
            System.out.println("Ход " + p2.name + ":");
            p2.attack(p1);
            System.out.println("Итоги атаки " + p2.name + ":");
            p1.info();
            p2.info();
            pause();
            System.out.println();
            System.out.println();
            round++;
        }
        System.out.println(p1.isAlive() ? p1.name + " Победил!!!" : p2.name + " Победил!!!");

    }
}