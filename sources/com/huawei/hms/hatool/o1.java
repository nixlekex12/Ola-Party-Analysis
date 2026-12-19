package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class o1 {
    public static o1 b;
    public j1 a;

    static {
        b = new o1();
    }

    public o1() {
        this.a = null;
    }

    public static o1 c() {
        return b;
    }

    public void a(j1 r1) {
        this.a = r1;
    }

    public boolean a() {
        if (this.a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public j1 b() {
        return this.a;
    }
}
