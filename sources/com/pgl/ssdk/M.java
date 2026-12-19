package com.pgl.ssdk;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class M {
    private final P<N> a;
    private Q b;

    static /* synthetic */ class a {
    }

    private static class b {
        private static final M a = null;

        static {
            a = new M(null);
        }

        static /* synthetic */ M a() {
            return a;
        }
    }

    private M() {
        this.a = P.a(2);
    }

    /* synthetic */ M(a r1) {
        this();
    }

    public static M a() {
        return b.a();
    }

    public Q a(String r5) {
        N r1 = (N) this.a.a();
        if (r1 == null) goto L6;
        r1.a = new WeakReference(null);
        r1.a(r5);
        return r1;
    L6:
        if (H.b().a() == true) goto L10;
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b(r5, "\u200bcom.pgl.ssdk.M", "com.pgl.ssdk.M#a");     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.pgl.ssdk.M").start();     // Catch: Throwable -> L11
        return new N(r2, null);
    L10:
        return null;
    }

    public Q b() {
        if (this.b != null) goto L15;
        monitor-enter(M.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.b != null) goto L9;
        this.b = a("ssdk_net_handler");     // Catch: Throwable -> L11
    L9:
        monitor-exit(M.class);     // Catch: Throwable -> L11
    L15:
        return this.b;
    }

    public Q c() {
        if (this.b != null) goto L15;
        monitor-enter(M.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.b != null) goto L9;
        this.b = a("ssdk_handler");     // Catch: Throwable -> L11
    L9:
        monitor-exit(M.class);     // Catch: Throwable -> L11
    L15:
        return this.b;
    }
}
