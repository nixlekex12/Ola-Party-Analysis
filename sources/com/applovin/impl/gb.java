package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class gb {
    private final com.applovin.impl.sdk.k a;
    private final Activity b;
    private AlertDialog c;
    private a d;

    public interface a {
        void b();

        void c();
    }

    public gb(Activity r1, com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r1;
    }

    private /* synthetic */ void a(DialogInterface r1, int r2) {
        this.d.c();
    }

    public static /* synthetic */ void a(gb r0, DialogInterface r1, int r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(com.applovin.impl.sdk.ad.b r4, final Runnable r5) {
        AlertDialog.Builder r0 = new AlertDialog.Builder(this.b);
        r0.setTitle(r4.a0());
        String r1 = r4.Y();
        if (AppLovinSdkUtils.isValidString(r1) == false) goto L5;
        r0.setMessage(r1);
    L5:
        r0.setPositiveButton(r4.Z(), new rx(r5));
        r0.setCancelable(false);
        this.c = r0.show();
    }

    private static /* synthetic */ void a(Runnable r0, DialogInterface r1, int r2) {
        if (r0 == null) goto L5;
        r0.run();
        return;
    }

    private /* synthetic */ void b(DialogInterface r1, int r2) {
        this.d.b();
    }

    public static /* synthetic */ void b(Runnable r0, DialogInterface r1, int r2) {
        a(r0, r1, r2);
    }

    private /* synthetic */ void c() {
        AlertDialog r0 = this.c;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public static /* synthetic */ void c(gb r0, com.applovin.impl.sdk.ad.b r1, Runnable r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void d() {
        this.c = new AlertDialog.Builder(this.b).setTitle((CharSequence) this.a.a(oj.t1)).setMessage((CharSequence) this.a.a(oj.u1)).setCancelable(false).setPositiveButton((CharSequence) this.a.a(oj.w1), new ox(this)).setNegativeButton((CharSequence) this.a.a(oj.v1), new px(this)).show();
    }

    public static /* synthetic */ void d(gb r0) {
        r0.c();
    }

    public static /* synthetic */ void e(gb r0) {
        r0.d();
    }

    public static /* synthetic */ void f(gb r0, DialogInterface r1, int r2) {
        r0.b(r1, r2);
    }

    public void a() {
        this.b.runOnUiThread(new nx(this));
    }

    public void a(a r1) {
        this.d = r1;
    }

    public void b(final com.applovin.impl.sdk.ad.b r3, final Runnable r4) {
        this.b.runOnUiThread(new mx(this, r3, r4));
    }

    public boolean b() {
        AlertDialog r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isShowing();
    }

    public void e() {
        this.b.runOnUiThread(new qx(this));
    }
}
