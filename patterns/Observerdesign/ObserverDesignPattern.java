package patterns.Observerdesign;

import java.util.*;

interface Subscriber {
    void update();
}

interface Channel {
    void subscribe(Subscriber subscriber);

    void unsubscribe(Subscriber subscriber);

    void notifySubs();
}

class YouTube implements Channel {
    private String name, latestVideo;
    private List<Subscriber> subscribers;

    public YouTube(String name) {
        this.name = name;
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        System.out.println("Channel subscribed!");
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        System.out.println("Channel Unsubscribed!");
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubs() {
        for (Subscriber subs : subscribers) {
            subs.update();
        }
    }

    public void uploadVideo(String title) {
        latestVideo = title;
        System.out.println("\n[" + name + " uploaded \"" + title + "\"]");
        notifySubs();
    }

    public String getVideoData() {
        return "\nCheckout our new Video : " + latestVideo + "\n";
    }
}

class Subs implements Subscriber {
    private String name;
    private YouTube channel;

    public Subs(String name, YouTube channel) {
        this.name = name;
        this.channel = channel;
    }

    @Override
    public void update() {
        System.out.println("Hey " + name + "," + channel.getVideoData());
    }
}

public class ObserverDesignPattern {
    public static void main(String[] args) {
        YouTube channel = new YouTube("SimplifyWithRiya");

        Subs s1 = new Subs("Riya", channel);
        Subs s2 = new Subs("Priya", channel);

        channel.subscribe(s1);
        channel.subscribe(s2);

        channel.uploadVideo("Recursion Tutorial");

        channel.unsubscribe(s2);
        channel.uploadVideo("Observer Pattern");
    }
}