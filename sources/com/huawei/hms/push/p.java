package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class p extends Thread {
    public Context a;
    public k b;

    public p(Context r2, k r3) {
        super("\u200bcom.huawei.hms.push.p");
        this.a = r2;
        this.b = r3;
    }

    public static Intent a(Context r5, k r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        Intent r2 = q.b(r5, r6.d());
        if (r6.n() == null) goto L15;
        Intent r3 = Intent.parseUri(r6.n(), 0);     // Catch: Exception -> L12
        r3.setSelector(null);     // Catch: Exception -> L12
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L12
        r1.append("Intent.parseUri(msg.intentUri, 0), action:");     // Catch: Exception -> L12
        r1.append(r3.getAction());     // Catch: Exception -> L12
        HMSLog.d("PushSelfShowLog", r1.toString());     // Catch: Exception -> L12
        if (q.a(r5, r6.d(), r3).booleanValue() == true) goto L24;
        return r2;
    L24:
        return r3;
    L12:
        e = move-exception;
        HMSLog.w("PushSelfShowLog", "intentUri error," + e.toString());
        return r2;
    L15:
        if (r6.a() == null) goto L19;
        Intent r0 = new Intent(r6.a());
        if (q.a(r5, r6.d(), r0).booleanValue() == false) goto L19;
        r2 = r0;
    L19:
        r2.setPackage(r6.d());
        return r2;
    }

    public final boolean a(Context r2) {
        return q.c(r2, this.b.d());
    }

    public final boolean b(Context r3) {
        if ("cosa".equals(this.b.i()) == true) goto L5;
        return true;
    L5:
        return a(r3);
    }

    public final boolean b(Context r3, k r4) {
        if ("cosa".equals(r4.i()) == true) goto L5;
    L7:
        return false;
    L5:
        if (a(r3, r4) != null) goto L7;
        HMSLog.d("PushSelfShowLog", "launchCosaApp,intent == null");
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        HMSLog.i("PushSelfShowLog", "enter run()");
    L10:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", e.toString());
        return;
    L4:
        if (b(this.a) == true) goto L6;
        return;
    L6:
        if (b(this.a, this.b) == false) goto L8;
        return;
    L8:
        o.a(this.a, this.b);     // Catch: Exception -> L10
    }
}
