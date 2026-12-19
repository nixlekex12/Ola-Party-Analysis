package com.yy.framework.core;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    protected Handler a;

    public c() {
    }

    public void a(int r3) {
        d(r3, 0, 0, null);
    }

    public void b(int r3, int r4) {
        d(r3, r4, 0, null);
    }

    public void c(int r2, int r3, int r4) {
        d(r2, r3, r4, null);
    }

    public abstract void d(int r1, int r2, int r3, Object r4);

    public void e(int r2, Object r3) {
        d(r2, 0, 0, r3);
    }

    public abstract void f(int r1, int r2, int r3, Object r4, long r5);

    public void g(int r8, long r9) {
        f(r8, 0, 0, null, r9);
    }

    public void h(int r8, Object r9, long r10) {
        f(r8, 0, 0, r9, r10);
    }

    public Object i(int r3) {
        return l(r3, 0, 0, null);
    }

    public Object j(int r3, int r4) {
        return l(r3, r4, 0, null);
    }

    public Object k(int r2, int r3, int r4) {
        return l(r2, r3, r4, null);
    }

    public Object l(int r2, int r3, int r4, Object r5) {
        Message r0 = Message.obtain();
        r0.what = r2;
        r0.arg1 = r3;
        r0.arg2 = r4;
        r0.obj = r5;
        return n(r0);
    }

    public Object m(int r2, Object r3) {
        return l(r2, 0, 0, r3);
    }

    public abstract Object n(Message r1);
}
