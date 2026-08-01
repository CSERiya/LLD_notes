package patterns.Decoratordesign;

interface Character {
    String getAbilities();
}

class Mario implements Character {
    @Override
    public String getAbilities() {
        return "Mario";
    }
}

abstract class Decorator implements Character {
    protected Character character;

    public Decorator(Character ch) {
        this.character = ch;
    }
}

class HeightUpDecorator extends Decorator {
    public HeightUpDecorator(Character ch) {
        super(ch);
    }

    public String getAbilities() {
        return character.getAbilities() + " with HeightUp";
    }
}

class GunPowerDecortaor extends Decorator {
    public GunPowerDecortaor(Character ch) {
        super(ch);
    }

    public String getAbilities() {
        return character.getAbilities() + " With Gun";
    }
}

class StarPowerDecorator extends Decorator {
    public StarPowerDecorator(Character ch) {
        super(ch);
    }

    public String getAbilities() {
        return character.getAbilities() + " With Star Power";
    }
}

public class DecoratorDesignPattern {
    public static void main(String[] args) {
        Character mario = new Mario();
        System.out.println("Basic Character: " + mario.getAbilities());

        mario = new HeightUpDecorator(mario);
        System.out.println("After HeightUp: " + mario.getAbilities());

        mario = new GunPowerDecortaor(mario);
        System.out.println("After GunPower: " + mario.getAbilities());

        mario = new StarPowerDecorator(mario);
        System.out.println("After StarPower: " + mario.getAbilities());
    }
}