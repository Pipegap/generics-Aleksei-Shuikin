package secondThirdTask.weapon;

public class Bow implements RangeWeapon{

    @Override
    public String getWeaponTitle() {
        return "Лук";
    }

    @Override
    public int getDamage() {
        return 10;
    }
}
