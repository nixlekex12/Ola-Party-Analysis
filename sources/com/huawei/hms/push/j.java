package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    public static final String[] a = null;
    public Context b;
    public k c;

    static {
        a = new String[]{RemoteMessageConst.Notification.URL, "app", "cosa", "rp"};
    }

    public j(Context r1, k r2) {
        this.b = r1;
        this.c = r2;
    }

    public static boolean a(String r5) {
        String[] r0 = a;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public final void a() {
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L9
        r1.append("enter launchApp, appPackageName =");     // Catch: Exception -> L9
        r1.append(this.c.d());     // Catch: Exception -> L9
        HMSLog.i("PushSelfShowLog", r1.toString());     // Catch: Exception -> L9
        if (q.c(this.b, this.c.d()) == false) goto L14;
        b();     // Catch: Exception -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "launchApp error:" + e.toString());
    }

    public final void b() {
        HMSLog.i("PushSelfShowLog", "run into launchCosaApp");
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L34
        r1.append("enter launchExistApp cosa, appPackageName =");     // Catch: Exception -> L34
        r1.append(this.c.d());     // Catch: Exception -> L34
        r1.append(",and msg.intentUri is ");     // Catch: Exception -> L34
        r1.append(this.c.n());     // Catch: Exception -> L34
        HMSLog.i("PushSelfShowLog", r1.toString());     // Catch: Exception -> L34
        Intent r2 = q.b(this.b, this.c.d());     // Catch: Exception -> L34
        boolean r3 = false;
        if (this.c.n() == null) goto L20;
        Intent r4 = Intent.parseUri(this.c.n(), 0);     // Catch: Exception -> L15
        r4.setSelector(null);     // Catch: Exception -> L15
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L15
        r5.append("Intent.parseUri(msg.intentUri, 0), action:");     // Catch: Exception -> L15
        r5.append(r4.getAction());     // Catch: Exception -> L15
        HMSLog.i("PushSelfShowLog", r5.toString());     // Catch: Exception -> L15
        r3 = q.a(this.b, this.c.d(), r4).booleanValue();     // Catch: Exception -> L15
        if (r3 == true) goto L23;
    L24:
        if (r2 == null) goto L26;
        r2.setPackage(this.c.d());     // Catch: Exception -> L34
        if (r3 == false) goto L31;
        r2.addFlags(268435456);     // Catch: Exception -> L34
    L32:
        this.b.startActivity(r2);     // Catch: Exception -> L34
        return;
    L31:
        r2.setFlags(805437440);     // Catch: Exception -> L34
        goto L32
    L26:
        HMSLog.i("PushSelfShowLog", "launchCosaApp,intent == null");     // Catch: Exception -> L34
        return;
    L23:
        r2 = r4;
        goto L24
    L15:
        e = move-exception;
        StringBuilder r6 = new StringBuilder();     // Catch: Exception -> L34
        r6.append("intentUri error.");     // Catch: Exception -> L34
        r6.append(e.toString());     // Catch: Exception -> L34
        HMSLog.w("PushSelfShowLog", r6.toString());     // Catch: Exception -> L34
        goto L24
    L20:
        if (this.c.a() == null) goto L24;
        r4 = new Intent(this.c.a());     // Catch: Exception -> L34
        if (q.a(this.b, this.c.d(), r4).booleanValue() == false) goto L24;
    L34:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "launch Cosa App exception." + e.toString());
    }

    public void c() {
        HMSLog.d("PushSelfShowLog", "enter launchNotify()");
        if (this.b == null) goto L22;
        k r1 = this.c;
        if (r1 == null) goto L22;
        if ("app".equals(r1.i()) == false) goto L11;
        a();
        return;
    L11:
        if ("cosa".equals(this.c.i()) == false) goto L14;
        b();
        return;
    L14:
        if ("rp".equals(this.c.i()) == false) goto L18;
        StringBuilder r2 = new StringBuilder();
        r2.append(this.c.i());
        String r3 = " not support rich message.";
    L16:
        r2.append(r3);
        HMSLog.w("PushSelfShowLog", r2.toString());
        return;
    L18:
        if (RemoteMessageConst.Notification.URL.equals(this.c.i()) == false) goto L20;
        r2 = new StringBuilder();
        r2.append(this.c.i());
        r3 = " not support URL.";
        goto L16
    L20:
        HMSLog.d("PushSelfShowLog", this.c.i() + " is not exist in hShowType");
        return;
    L22:
        HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
    }
}
