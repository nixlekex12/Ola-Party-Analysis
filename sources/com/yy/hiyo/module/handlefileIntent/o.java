package com.yy.hiyo.module.handlefileIntent;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class o implements Comparable<o> {
    private final String a;
    private final String b;
    private String c;
    private String d;
    public final long f;

    o(String r1, String r2, long r3, String r5) {
        this.a = r1;
        this.b = r2;
        this.f = r3;
        if (p1.E(r5) == false) goto L5;
        String r4 = com.yy.hiyo.module.handlefileIntent.common.a.e(r1);
        this.c = r4;
        this.d = r4.substring(0, 1);
        return;
    L5:
        this.c = r5;
        this.d = r5;
    }

    public int a(o r4) {
        if (this.c.equals(r4.c) == false) goto L6;
        return 0;
    L6:
        boolean r0 = this.c.startsWith("#");
        if ((r4.c.startsWith("#") ^ r0) == false) goto L13;
        if (r0 == false) goto L10;
        return 1;
    L10:
        return -1;
    L13:
        return c().compareTo(r4.c());
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(o r1) {
        return a(r1);
    }

    public String d() {
        return this.a;
    }
}
