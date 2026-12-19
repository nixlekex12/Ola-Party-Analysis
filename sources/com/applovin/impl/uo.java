package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class uo {
    public final int a;
    private final to[] b;
    private int c;

    public uo(to... r1) {
        this.b = r1;
        this.a = r1.length;
    }

    public to a(int r2) {
        return this.b[r2];
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (uo.class == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.b, ((uo) r3).b);
    }

    public int hashCode() {
        if (this.c != 0) goto L6;
        this.c = Arrays.hashCode(this.b) + 527;
    L6:
        return this.c;
    }
}
