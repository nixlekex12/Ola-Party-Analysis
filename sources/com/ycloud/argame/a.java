package com.ycloud.argame;

import android.content.Context;
import android.view.MotionEvent;
import com.yy.webgame.ar.ARGameRenderer;
import com.yy.webgame.ar.IARGameRendererCallback;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static a g;
    private ARGameRenderer a;
    private IARGameRendererCallback b;
    private Object c;
    private boolean d;
    private int e;
    private int f;

    static {
    }

    public a() {
        this.c = new Object();
        this.d = false;
        this.e = 0;
        this.f = 0;
        this.a = new ARGameRenderer();
    }

    public static a b() {
        if (g != null) goto L6;
        g = new a();
    L6:
        return g;
    }

    public void a(Context r3) {
        if (this.d == false) goto L5;
        return;
    L5:
        f().init(r3, this.b);
        Object r4 = this.c;
        monitor-enter(r4);
        this.d = true;     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        c(this.e, this.f, 0, 0);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void c(int r1, int r2, int r3, int r4) {
        Object r5 = this.c;
        monitor-enter(r5);
        this.e = r1;     // Catch: Throwable -> L11
        this.f = r2;     // Catch: Throwable -> L11
        if (this.d == false) goto L9;
        ARGameRenderer r6 = this.a;     // Catch: Throwable -> L11
        if (r6 == null) goto L9;
        r6.viewSizeChanged(r1, r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r5);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public boolean d(MotionEvent r3) {
        Object r0 = this.c;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.d == false) goto L11;
        ARGameRenderer r1 = this.a;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        boolean r4 = r1.touchEvent(r3);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r4;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return false;
    }

    public void e() {
        Object r0 = this.c;
        monitor-enter(r0);
        ARGameRenderer r1 = this.a;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.destroy();     // Catch: Throwable -> L9
        this.a = null;     // Catch: Throwable -> L9
        this.b = null;     // Catch: Throwable -> L9
        this.d = false;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public ARGameRenderer f() {
        if (this.a != null) goto L6;
        this.a = new ARGameRenderer();
    L6:
        return this.a;
    }
}
