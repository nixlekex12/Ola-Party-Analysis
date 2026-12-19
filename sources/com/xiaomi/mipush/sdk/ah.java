package com.xiaomi.mipush.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
class ah extends Handler {
    final /* synthetic */ ag a;

    ah(ag r1, Looper r2) {
        this.a = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message r8) {
        if (r8.what != 19) goto L52;
        String r0 = (String) r8.obj;
        int r9 = r8.arg1;
        monitor-enter(x.class);
    L47:
        th = move-exception;
        throw th;
    L8:
        if (x.a(ag.a(this.a)).m245a(r0) == true) goto L10;
    L45:
        monitor-exit(x.class);     // Catch: Throwable -> L47
        return;
    L10:
        if (x.a(ag.a(this.a)).a(r0) >= 10) goto L44;
        am r2 = am.a;     // Catch: Throwable -> L47
        if (r2.ordinal() == r9) goto L14;
    L17:
        r2 = am.b;     // Catch: Throwable -> L47
        if (r2.ordinal() == r9) goto L20;
    L22:
        am r3 = am.c;     // Catch: Throwable -> L47
        if (r3.ordinal() == r9) goto L25;
    L28:
        r3 = am.d;     // Catch: Throwable -> L47
        if (r3.ordinal() == r9) goto L31;
    L33:
        r3 = am.e;     // Catch: Throwable -> L47
        if (r3.ordinal() == r9) goto L36;
    L38:
        r3 = am.f;     // Catch: Throwable -> L47
        if (r3.ordinal() == r9) goto L41;
    L43:
        x.a(ag.a(this.a)).b(r0);     // Catch: Throwable -> L47
        goto L45
    L41:
        if ("syncing".equals(x.a(ag.a(this.a)).a(r3)) == false) goto L43;
        ag r10 = this.a;     // Catch: Throwable -> L47
        HashMap<String, String> r4 = g.m234a(ag.a(r10), c.d);     // Catch: Throwable -> L47
    L27:
        ag.a(r10, r0, r3, false, r4);     // Catch: Throwable -> L47
        goto L43
    L36:
        if ("syncing".equals(x.a(ag.a(this.a)).a(r3)) == false) goto L38;
        r10 = this.a;     // Catch: Throwable -> L47
        r4 = g.m234a(ag.a(r10), c.c);     // Catch: Throwable -> L47
        goto L27
    L31:
        if ("syncing".equals(x.a(ag.a(this.a)).a(r3)) == false) goto L33;
        r10 = this.a;     // Catch: Throwable -> L47
        r4 = g.m234a(ag.a(r10), c.b);     // Catch: Throwable -> L47
        goto L27
    L25:
        if ("syncing".equals(x.a(ag.a(this.a)).a(r3)) == false) goto L28;
        r10 = this.a;     // Catch: Throwable -> L47
        r4 = g.m234a(ag.a(r10), c.a);     // Catch: Throwable -> L47
        goto L27
    L20:
        if ("syncing".equals(x.a(ag.a(this.a)).a(r2)) == false) goto L22;
        ag r11 = this.a;     // Catch: Throwable -> L47
    L16:
        ag.a(r11, r0, r2, true, null);     // Catch: Throwable -> L47
        goto L43
    L14:
        if ("syncing".equals(x.a(ag.a(this.a)).a(r2)) == false) goto L17;
        r11 = this.a;     // Catch: Throwable -> L47
        goto L16
    L44:
        x.a(ag.a(this.a)).c(r0);     // Catch: Throwable -> L47
        goto L45
    }
}
