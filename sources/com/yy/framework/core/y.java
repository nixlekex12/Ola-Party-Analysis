package com.yy.framework.core;

/* JADX INFO: loaded from: classes5.dex */
public class y {
    public int a;
    public Object b;

    public y(int r2) {
        this(r2, null);
    }

    public y(int r1, Object r2) {
        this.a = r1;
        this.b = r2;
    }

    public static y a(int r1) {
        return new y(r1);
    }

    public static y b(int r1, Object r2) {
        return new y(r1, r2);
    }

    public String toString() {
        return "Notification [id=" + this.a + ", extObj=" + this.b + "]";
    }
}
