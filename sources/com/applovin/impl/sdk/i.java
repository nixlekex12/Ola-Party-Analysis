package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.c4;
import com.applovin.impl.ho;
import com.applovin.impl.oj;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class i implements AppLovinBroadcastManager.Receiver {
    private static AlertDialog c;
    private static final AtomicBoolean d = null;
    private final j a;
    private ho b;

    public interface a {
        void a();

        void b();
    }

    static {
        d = new AtomicBoolean();
    }

    i(j r1, k r2) {
        this.a = r1;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    private static /* synthetic */ void a(a r0, DialogInterface r1, int r2) {
        r0.b();
        r1.dismiss();
        d.set(false);
    }

    private /* synthetic */ void a(a r1, k r2, DialogInterface r3, int r4) {
        r1.a();
        r3.dismiss();
        d.set(false);
        a(((Long) r2.a(oj.s0)).longValue(), r2, r1);
    }

    public static /* synthetic */ void a(i r0, k r1, a r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(final k r4, final a r5) {
        AlertDialog r6 = new AlertDialog.Builder(r4.e().b()).setTitle((CharSequence) r4.a(oj.u0)).setMessage((CharSequence) r4.a(oj.v0)).setCancelable(false).setPositiveButton((CharSequence) r4.a(oj.w0), new n0(r5)).setNegativeButton((CharSequence) r4.a(oj.x0), new o0(this, r5, r4)).create();
        c = r6;
        r6.show();
    }

    public static /* synthetic */ void b(i r0, a r1, k r2, DialogInterface r3, int r4) {
        r0.a(r1, r2, r3, r4);
    }

    private /* synthetic */ void b(final k r4, final a r5) {
        if (this.a.f() == false) goto L8;
        r4.L();
        if (t.a() == false) goto L26;
        r4.L().b("ConsentAlertManager", "Consent dialog already showing, skip showing of consent alert");
        return;
    L26:
        return;
    L8:
        Activity r0 = r4.e().b();
        if (r0 != null) goto L11;
    L15:
        r4.L();
        if (r0 != null) goto L21;
        if (t.a() == false) goto L24;
        t r1 = r4.L();
        String r2 = "No parent Activity found - rescheduling consent alert...";
    L23:
        r1.b("ConsentAlertManager", r2);
    L24:
        d.set(false);
        a(((Long) r4.a(oj.t0)).longValue(), r4, r5);
        return;
    L21:
        if (t.a() == false) goto L24;
        r1 = r4.L();
        r2 = "No internet available - rescheduling consent alert...";
        goto L23
    L11:
        if (c4.a(k.k()) == false) goto L15;
        AppLovinSdkUtils.runOnUiThread(new m0(this, r4, r5));
    }

    public static /* synthetic */ void c(i r0, k r1, a r2) {
        r0.b(r1, r2);
    }

    public static /* synthetic */ void d(a r0, DialogInterface r1, int r2) {
        a(r0, r1, r2);
    }

    public void a(long r7, final k r9, final a r10) {
        if (r7 > 0) goto L5;
        return;
    L5:
        AlertDialog r0 = c;
        if (r0 == null) goto L11;
        if (r0.isShowing() == false) goto L11;
        return;
    L11:
        if (d.getAndSet(true) == false) goto L22;
        long r3 = this.b.c();
        r9.L();
        if (r7 >= r3) goto L19;
        if (t.a() == false) goto L17;
        r9.L().a("ConsentAlertManager", "Scheduling consent alert earlier (" + r7 + "ms) than remaining scheduled time (" + this.b.c() + "ms)");
    L17:
        this.b.a();
        goto L22
    L19:
        if (t.a() == false) goto L27;
        r9.L().k("ConsentAlertManager", "Skip scheduling consent alert - one scheduled already with remaining time of " + this.b.c() + " milliseconds");
        return;
    L27:
        return;
    L22:
        r9.L();
        if (t.a() == false) goto L25;
        r9.L().a("ConsentAlertManager", "Scheduling consent alert for " + r7 + " milliseconds");
    L25:
        this.b = ho.a(r7, r9, new l0(this, r9, r10));
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        if (this.b != null) goto L5;
        return;
    L5:
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L9;
        this.b.d();
        return;
    L9:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L13;
        this.b.e();
        return;
    }
}
