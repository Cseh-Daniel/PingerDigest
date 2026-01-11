package org.example.model;

import java.util.HashMap;

public class PingList {

    public final HashMap<String,Ping> pingList = new HashMap<>();

    public PingList() {
    }

    public HashMap<String, Ping> getPingList() {
        return pingList;
    }

    /** NOTE
     * ne csak ~100 elem legyen kell bele index-re a max, min, avg.
     **/

}
