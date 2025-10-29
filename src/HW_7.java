public class HW_7 {
    //Hello, Sensei :)

    public static void main(String[] args) {
        Hero[] heroes = {
                new Warrior(250, 30, "CRITICAL DAMAGE"),
                new Medic(200, 5, "HEALING", 20),
                new Magic(220, 20, "MAGICAL ATTACK")
        };

        for (Hero hero : heroes) {
            hero.applySuperAbility();


            if (hero instanceof Medic) {
                Medic medic = (Medic) hero; // приведение типа
                medic.increaseExperience();
            }
        }
    }
}
