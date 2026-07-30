class Singleton{
    static instance = null;

    constructor() {
        console.log("Singleton Constructor Called!");
    }

    static getInstance() {
        if (!Singleton.instance) {
            Singleton.instance = new Singleton();
        }
        return Singleton.instance;
    }
}

const s1 = Singleton.getInstance();
const s2 = Singleton.getInstance();

console.log(s1 == s2);