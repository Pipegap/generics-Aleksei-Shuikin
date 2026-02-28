package secondThirdTask.weapon;

public class Blade implements MeleeWeapon{


    @Override
    public String  getWeaponTitle() {
        return "Меч";
    }

    @Override
    public int getDamage() {
        return 15;
    }
}
