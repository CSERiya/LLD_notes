package patterns.StrategyDesign;

interface walkableRobot {
    void walk();
}

interface talkableRobot {
    void talk();
}

interface flyableRobot {
    void fly();
}

class Normalwalk implements walkableRobot {
    public void walk() {
        System.out.print("Robot can walk with a normal speed.\n");
    }
}

class Nowalk implements walkableRobot {
    public void walk() {
        System.out.print("Robott cannot walk.\n");
    }
}

class NormalTalk implements talkableRobot {
    public void talk() {
        System.out.print("Robot can talk normally.\n");
    }
}

class NoTalk implements talkableRobot {
    public void talk() {
        System.out.print("Robot cannot talk.\n");
    }
}

class NormalFly implements flyableRobot {
    public void fly() {
        System.out.print("Robot can fly normally.\n");
    }
}

class NoFly implements flyableRobot {
    public void fly() {
        System.out.print("Robot cannot fly.\n");
    }
}

abstract class Robot {
    protected walkableRobot walkbehaviour;
    protected talkableRobot talkbehaviour;
    protected flyableRobot flybehaviour;

    public Robot(walkableRobot w, talkableRobot t, flyableRobot f) {
        this.walkbehaviour = w;
        this.talkbehaviour = t;
        this.flybehaviour = f;
    }

    public void walk() {
        walkbehaviour.walk();
    }

    public void talk() {
        talkbehaviour.talk();
    }

    public void fly() {
        flybehaviour.fly();
    }

    public void working() {
    };
}

class Robot1 extends Robot {
    public Robot1(walkableRobot w, talkableRobot t, flyableRobot f) {
        super(w, t, f);
    }

    public void working() {
        System.out.print("Displaying normal features.\n");
    }
}

class Robot2 extends Robot {
    public Robot2(walkableRobot w, talkableRobot t, flyableRobot f) {
        super(w, t, f);
    }

    public void working() {
        System.out.print("Robot working with advanced feature.\n");
    }
}

public class Strategydesignpattern {
    public static void main(String[] args) {
        Robot1 r1 = new Robot1(new Nowalk(), new NoTalk(), new NoFly());
        r1.walk();
        r1.talk();
        r1.fly();
        r1.working();

        Robot2 r2 = new Robot2(new Normalwalk(), new NormalTalk(), new NormalFly());
        r2.walk();
        r2.talk();
        r2.fly();
        r2.working();
    }
}
