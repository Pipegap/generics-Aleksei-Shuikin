package secondThirdTask.weapon;

public class Wand implements MagicWeapon{


    @Override
    public String getWeaponTitle() {
        return "Посох";
    }


    @Override
    public int getDamage() {
        return 20;
    }
}
