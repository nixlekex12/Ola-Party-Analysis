package com.opensource.svgaplayer.load;

/* JADX INFO: loaded from: classes4.dex */
public class d implements com.opensource.svgaplayer.cache.a {
    private final String a;
    private final int b;
    private final int c;
    private int d;

    d(String r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof d) == false) goto L12;
        d r5 = (d) r4;
        if (this.a.equals(r5.a) == true) goto L7;
        return false;
    L7:
        if (this.b == r5.b) goto L9;
        return false;
    L9:
        if (this.c != r5.c) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public int hashCode() {
        if (this.d != 0) goto L6;
        this.d = (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    L6:
        return this.d;
    }

    public String toString() {
        return "EngineKey{model=" + this.a + ", width=" + this.b + ", height=" + this.c + '}';
    }
}
