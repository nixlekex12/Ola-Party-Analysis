package com.yy.hiidostatis.inner;

import android.content.Context;
import com.yy.hiidostatis.inner.util.h;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private static Hashtable<String, f> a;
    private static Hashtable<String, d> b;
    private static c c;
    private static Object d;

    static class a implements c.InterfaceC1015c {
        a() {
        }

        @Override // com.yy.hiidostatis.inner.c.InterfaceC1015c
        public void a(Context r1) {
            e.b(r1);
        }
    }

    static {
        a = new Hashtable();
        b = new Hashtable();
        d = c.class;
    }

    public e() {
    }

    public static synchronized void a(Context r3, boolean r4) {
        monitor-enter(e.class);
        Enumeration<f> r1 = a.elements();     // Catch: Throwable -> L14
    L5:
        if (r1.hasMoreElements() == false) goto L12;
        f r2 = r1.nextElement();     // Catch: Throwable -> L14
        if (r4 == true) goto L9;
        r2.a().b(r4);     // Catch: Throwable -> L14
        goto L5
    L9:
        r2.a().a(r3);     // Catch: Throwable -> L14
    L12:
        monitor-exit(e.class);
    }

    public static synchronized void b(Context r2) {
        monitor-enter(e.class);
        c(r2, true);     // Catch: Throwable -> L8
        monitor-exit(e.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private static void c(Context r1, boolean r2) {
        if (r2 == false) goto L14;
    L7:
        Enumeration<f> r3 = a.elements();     // Catch: Throwable -> L13
    L9:
        if (r3.hasMoreElements() == false) goto L16;
        r3.nextElement().a().a(r1);     // Catch: Throwable -> L13
        goto L9
    L16:
        return;
    L14:
        if (h.c(r1) == false) goto L7;
        com.yy.hiidostatis.inner.util.log.c.x(e.class, "app is Background ,no flush.", new Object[0]);     // Catch: Throwable -> L13
        return;
    }

    public static d d(Context r3, com.yy.hiidostatis.inner.a r4) {
        d r0 = b.get(r4.b());
        if (r0 != null) goto L6;
        d r1 = new d(r3, r4);
        b.put(r4.b(), r1);
        com.yy.hiidostatis.inner.util.log.c.n(e.class, "new GeneralConfigTool && configKey:%s", new Object[]{r4.b()});
        return r1;
    L6:
        return r0;
    }

    public static f e(Context r3, com.yy.hiidostatis.inner.a r4) {
        f(r3);
        f r0 = a.get(r4.b());
        if (r0 != null) goto L6;
        f r1 = new f(r3, r4);
        a.put(r4.b(), r1);
        r1.a().a(r3);
        com.yy.hiidostatis.inner.util.log.c.n(e.class, "new GeneralStatisTool && configKey:%s", new Object[]{r4.b()});
        return r1;
    L6:
        return r0;
    }

    private static void f(Context r3) {
        if (c != null) goto L14;
        Object r0 = d;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c r1 = new c();     // Catch: Throwable -> L11
        c = r1;     // Catch: Throwable -> L11
        r1.c(new a());     // Catch: Throwable -> L11
        c.b(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    }

    public static synchronized void g(Context r1) {
        monitor-enter(e.class);
        f(r1);     // Catch: Throwable -> L7
        b(r1);     // Catch: Throwable -> L7
    L5:
        monitor-exit(e.class);
    }

    public static synchronized void h(Context r2, Long r3) {
        monitor-enter(e.class);
        f(r2);     // Catch: Throwable -> L7
        c.d(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(e.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void i(Context r2) {
        monitor-enter(e.class);
        f(r2);     // Catch: Throwable -> L7
        c.e(r2);     // Catch: Throwable -> L7
        monitor-exit(e.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
