package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class eh {
    private final String a;
    private final String b;
    private final boolean c;

    eh(String r3, String r4, Context r5) {
        this.a = r3.replace("android.permission.", "");
        this.b = r4;
        this.c = x3.a(r3, r5);
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }
}
