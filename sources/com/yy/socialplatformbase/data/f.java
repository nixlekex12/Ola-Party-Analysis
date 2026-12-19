package com.yy.socialplatformbase.data;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private String a;
    private String b;
    private String c;

    public f(String r1, String r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String toString() {
        if (com.yy.base.g.f == false) goto L7;
        return "name :" + this.b + " id:" + this.a + " iconUrl:" + this.c;
    L7:
        return super.toString();
    }
}
