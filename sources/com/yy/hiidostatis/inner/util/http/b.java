package com.yy.hiidostatis.inner.util.http;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private String a;
    private int b;
    private long c;

    public b() {
    }

    String a() {
        return this.a;
    }

    void b() {
        this.b++;
    }

    boolean c() {
        if (this.a != null) goto L6;
        return false;
    L6:
        if (this.b < 1000) goto L8;
        return false;
    L8:
        if (this.c != 0) goto L10;
        return false;
    L10:
        if ((System.currentTimeMillis() - this.c) >= 21600000) goto L15;
        return true;
    L15:
        return false;
    }

    void d(String r3) {
        this.b = 0;
        this.a = r3;
        this.c = 0;
        if (r3 == null) goto L6;
        this.c = System.currentTimeMillis();
        return;
    }
}
