package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ch {
    private final String a;
    private Map b;

    private ch(String r1, Map r2) {
        this.a = r1;
        this.b = r2;
    }

    public static ch a(String r1) {
        return a(r1, null);
    }

    public static ch a(String r1, Map r2) {
        return new ch(r1, r2);
    }

    public Map a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "PendingReward{result='" + this.a + "'params='" + this.b + "'}";
    }
}
