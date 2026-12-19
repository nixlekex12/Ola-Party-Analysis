package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.l.q;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.s;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {
    private Context a;

    private i(Context r1) {
        this.a = r1;
    }

    public static void a(Context r1) {
        a(r1, 0);
    }

    public static void a(Context r2, int r3) {
        p.b().a(new i(r2), r3);
    }

    public static boolean a() {
        if (b.a().c() == false) goto L5;
    L8:
        return true;
    L5:
        if (com.apm.insight.l.a.b(com.apm.insight.i.g()) == false) goto L8;
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.apm.insight.b.g.a(this.a).a().f();     // Catch: Throwable -> L21
    L22:
    L10:
        th = move-exception;
        q.b(th);     // Catch: Throwable -> L16
        s.a().a(com.apm.insight.i.a().b(), com.apm.insight.entity.b.b());
        if (p.b().a() == null) goto L28;
    L14:
        com.apm.insight.j.d.a(p.b().a(), this.a).a();
        return;
    L28:
        return;
    L16:
        th = move-exception;
        s.a().a(com.apm.insight.i.a().b(), com.apm.insight.entity.b.b());
        if (p.b().a() == null) goto L20;
        com.apm.insight.j.d.a(p.b().a(), this.a).a();
    L20:
        throw th;
    L4:
        if (com.apm.insight.l.a.b(this.a) == false) goto L6;
        b.a().a(com.apm.insight.l.p.b(this.a));     // Catch: Throwable -> L10
    L7:
        s.a().a(com.apm.insight.i.a().b(), com.apm.insight.entity.b.b());
        if (p.b().a() != null) goto L14;
        return;
    L6:
        NativeImpl.i();     // Catch: Throwable -> L10
        goto L7
    }
}
