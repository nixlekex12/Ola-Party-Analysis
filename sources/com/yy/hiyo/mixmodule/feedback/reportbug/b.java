package com.yy.hiyo.mixmodule.feedback.reportbug;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    b(String r1, String r2, String r3) {
        this.b = r1;
        this.e = r2;
        this.f = "";
        this.d = r3;
        this.a = "";
        if (r1.length() <= 100) goto L5;
        String r4 = this.b.substring(0, 100);
    L6:
        this.a = r4;
        return;
    L5:
        r4 = this.b;
        goto L6
    }
}
