package com.yy.mobile.http;

/* JADX INFO: loaded from: classes10.dex */
public class w<T> {
    public final T a;
    public final c.a b;
    public final RequestError c;
    public boolean d;

    private w(RequestError r1) {
        this.c = r1;
    }

    private w(T r1, c.a r2) {
        this.a = r1;
        this.b = r2;
    }

    public static <T> w<T> a(RequestError r1) {
        return new w(r1);
    }

    public static <T> w<T> c(T r1, c.a r2) {
        return new w(r1, r2);
    }

    public boolean b() {
        if (this.c != null) goto L5;
        return true;
    L5:
        return false;
    }
}
