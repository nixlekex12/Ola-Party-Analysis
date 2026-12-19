package com.yy.base.okhttp.callback;

import com.hiyo.grace.g;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> {
    public static a a;

    /* JADX INFO: renamed from: com.yy.base.okhttp.callback.a$a, reason: collision with other inner class name */
    class C0815a extends a {
        C0815a() {
        }
    }

    static {
        a = new C0815a();
    }

    public a() {
    }

    public abstract void a(g r1, Exception r2, int r3);

    public abstract void b(T r1, int r2);
}
