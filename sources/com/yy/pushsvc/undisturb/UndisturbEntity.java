package com.yy.pushsvc.undisturb;

import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class UndisturbEntity {
    public HashMap<Integer, Boolean> pushSourceOn;
    public boolean unDisturbOn;

    public UndisturbEntity(boolean r2, HashMap<Integer, Boolean> r3) {
        new HashMap();
        this.unDisturbOn = r2;
        this.pushSourceOn = r3;
    }

    public String toString() {
        return "UndisturbEntity{unDisturbOn=" + this.unDisturbOn + ", pushSourceOn=" + this.pushSourceOn + '}';
    }
}
