package secondThirdTask;

import secondThirdTask.heroes.Archer;
import secondThirdTask.heroes.Hero;
import secondThirdTask.heroes.Mage;
import secondThirdTask.heroes.Warrior;
import secondThirdTask.weapon.Blade;
import secondThirdTask.weapon.Bow;
import secondThirdTask.weapon.Wand;
import secondThirdTask.weapon.Weapon;

public class GameRunner {

    public static void main(String[] args) {
        Archer<Bow> archer = new Archer<>();
        archer.setWeapon(new Bow());
        archer.setHeroTitle("Лучник");

        Mage<Wand> mage = new Mage<>();
        mage.setHeroTitle("Маг");
        mage.setWeapon(new Wand());

        Warrior<Blade> warrior = new Warrior<>();
        warrior.setHeroTitle("Воин");
        System.out.println("=================================Задание 2=================================");
        showHeroInfo(archer);
        showHeroInfo(mage);

        System.out.println("=================================Задание 3=================================");
        equipHero(warrior);
    }

    // Задание 2
    public static void showHeroInfo(Hero<? extends Weapon> hero) {
        System.out.println("Герой: " + hero.getHeroTitle() + "\n" +
                "Оружие: " + hero.getWeapon().getWeaponTitle());
        System.out.println();
    }

    // Задание 3
    public static <T extends Weapon> void equipHero(Hero<? super T> hero) {
        String heroTitle = hero.getHeroTitle();
        switch (heroTitle) {
            case "Лучник":
                hero.setWeapon((T) new Bow());
                break;
            case "Воин":
                hero.setWeapon((T) new Blade());
                break;
            case "Маг":
                hero.setWeapon((T) new Wand());
                break;
        }
        System.out.println("Герою " + hero.getHeroTitle() + " дано оружие: " +
                hero.getWeapon().getWeaponTitle() + ".");
    }

}
