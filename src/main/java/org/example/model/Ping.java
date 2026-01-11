package org.example.model;

public class Ping {
    public int getPing() {
        return ping;
    }

    public void setPing(int ping) {
        this.ping = ping;
    }

    private int ping;

    public Ping(int value){
        this.ping =value;
    }
}
