package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private final String a;
    private final String b;
    private final Map c;
    private final boolean d;

    public s(String r3, String r4) {
        this(r3, r4, null, false);
    }

    public s(String r1, String r2, Map r3, boolean r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public String a() {
        return this.b;
    }

    public Map b() {
        return this.c;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.a + "', backupUrl='" + this.b + "', headers='" + this.c + "', shouldFireInWebView='" + this.d + "'}";
    }
}
