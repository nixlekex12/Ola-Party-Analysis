package com.yy.base.logger;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class n implements c {
    private static ArrayList<j> c;
    private SimpleDateFormat a;
    private Date b;

    public n() {
    }

    private void b(j r2) {
        if (l() == false) goto L5;
        e(r2);
        return;
    L5:
        e.c().e(r2);
    }

    private static void e(j r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        monitor-enter(n.class);
    L18:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L10;
        c = new ArrayList(100);     // Catch: Throwable -> L18
    L15:
        c.add(r3);     // Catch: Throwable -> L18
        monitor-exit(n.class);     // Catch: Throwable -> L18
        return;
    L10:
        if (m.n() == true) goto L15;
        if (c.size() <= 1000) goto L15;
        monitor-exit(n.class);     // Catch: Throwable -> L18
    }

    private boolean l() {
        return false;
    }

    @Override // com.yy.base.logger.c
    public void a(Object r2, String r3, Object... r4) {
        b(k(com.yy.hago.xlog.i.e, r2, r3, r4));
    }

    @Override // com.yy.base.logger.c
    public void c(Object r2, String r3, Object... r4) {
        b(k(com.yy.hago.xlog.i.b, r2, r3, r4));
    }

    @Override // com.yy.base.logger.c
    public void d(Object r2, String r3, Object... r4) {
        b(k(com.yy.hago.xlog.i.d, r2, r3, r4));
    }

    @Override // com.yy.base.logger.c
    public void f(Object r2, String r3, Object... r4) {
        b(k(com.yy.hago.xlog.i.c, r2, r3, r4));
    }

    @Override // com.yy.base.logger.c
    public void g() {
        monitor-enter(n.class);
        ArrayList<j> r1 = c;     // Catch: Throwable -> L25
        if (r1 != null) goto L7;
    L23:
        monitor-exit(n.class);     // Catch: Throwable -> L25
        return;
    L7:
        if (r1.size() <= 0) goto L23;
        if (this.a != null) goto L12;
        this.b = new Date();     // Catch: Throwable -> L25
        this.a = new SimpleDateFormat("HH:mm:ss.SSS", Locale.SIMPLIFIED_CHINESE);     // Catch: Throwable -> L25
    L12:
        StringBuilder r2 = new StringBuilder("LOGS IN STARTING!");     // Catch: Throwable -> L25
        Iterator<j> r3 = c.iterator();     // Catch: Throwable -> L25
    L14:
        if (r3.hasNext() == false) goto L20;
        j r4 = r3.next();     // Catch: Throwable -> L25
        this.b.setTime(r4.i);     // Catch: Throwable -> L18
        r4.n("[LISE]" + this.a.format(this.b) + r4.c);     // Catch: Throwable -> L18
        e.c().e(r4);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        Log.e("MLog", "flush cached logs error", th);     // Catch: Throwable -> L25
        goto L14
    L20:
        c.clear();     // Catch: Throwable -> L25
        r2.append("LOGS IN STARTING END!");     // Catch: Throwable -> L25
        m.l("LISE", r2.toString(), new Object[0]);     // Catch: Throwable -> L25
        monitor-exit(n.class);     // Catch: Throwable -> L25
        return;
    L25:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.logger.c
    public void h(Object r5, Throwable r6) {
        b(k(com.yy.hago.xlog.i.e, r5, "", new Object[]{""}).o(r6));
    }

    @Override // com.yy.base.logger.c
    public void i(Object r4, String r5) {
        b(k(com.yy.hago.xlog.i.e, r4, "", new Object[]{""}));
    }

    @Override // com.yy.base.logger.c
    public void j(Object r2, String r3, Throwable r4, Object... r5) {
        b(k(com.yy.hago.xlog.i.e, r2, r3, r5).o(r4));
    }

    public j k(int r2, Object r3, String r4, Object... r5) {
        j r0 = new j();
        r0.k(r2);
        r0.n(tag(r3));
        r0.j(r4);
        r0.i(r5);
        if (l() == false) goto L6;
        r0.p();
    L6:
        if (r2 != com.yy.hago.xlog.i.e) goto L8;
        r0.o(null);
    L8:
        return r0;
    }

    @Override // com.yy.base.logger.c
    public /* synthetic */ String tag(Object r1) {
        return b.b(this, r1);
    }
}
