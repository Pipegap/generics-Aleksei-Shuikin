package secondThirdTask.heroes;


import secondThirdTask.weapon.Weapon;

public abstract class Hero<T extends Weapon> {

    private T weapon;
    private String heroTitle;

    public void setHeroTitle(String heroTitle) {
        this.heroTitle = heroTitle;
    }

    public String getHeroTitle() {
        return this.heroTitle;
    }
    public T getWeapon() {
        return weapon;
    }
    public void setWeapon(T weapon) {
        this.weapon = weapon;
    }


}
