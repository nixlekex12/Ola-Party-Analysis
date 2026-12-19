package com.applovin.impl.adview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.oj;
import com.applovin.impl.r6;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
class f extends Dialog implements r6 {
    private final Activity a;
    private final com.applovin.impl.sdk.k b;
    private final com.applovin.impl.sdk.t c;
    private final b d;
    private final com.applovin.impl.sdk.ad.a f;
    private RelativeLayout g;
    private e h;

    class a implements Animation.AnimationListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            f.a(this.a).setClickable(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    f(com.applovin.impl.sdk.ad.a r2, b r3, Activity r4, com.applovin.impl.sdk.k r5) {
        super(r4, R.style.Theme.Translucent.NoTitleBar);
        if (r2 == null) goto L16;
        if (r3 == null) goto L14;
        if (r5 == null) goto L12;
        if (r4 == null) goto L10;
        this.b = r5;
        this.c = r5.L();
        this.a = r4;
        this.d = r3;
        this.f = r2;
        requestWindowFeature(1);
        setCancelable(false);
        return;
    L10:
        throw new IllegalArgumentException("No activity specified");
    L12:
        throw new IllegalArgumentException("No sdk specified");
    L14:
        throw new IllegalArgumentException("No main view specified");
    L16:
        throw new IllegalArgumentException("No ad specified");
    }

    private int a(int r2) {
        return AppLovinSdkUtils.dpToPx(this.a, r2);
    }

    static /* synthetic */ e a(f r0) {
        return r0.h;
    }

    private void a() {
        this.d.a("javascript:al_onCloseTapped();");
        dismiss();
    }

    private /* synthetic */ void a(View r1) {
        a();
    }

    private void a(e.a r11) {
        if (this.h != null) goto L5;
        e r12 = e.a(r11, this.a);
        this.h = r12;
        r12.setVisibility(8);
        this.h.setOnClickListener(new i0(this));
        this.h.setClickable(false);
        int r13 = a(((Integer) this.b.a(oj.T1)).intValue());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(r13, r13);
        r1.addRule(10);
        com.applovin.impl.sdk.k r3 = this.b;
        oj r4 = oj.W1;
        int r5 = 9;
        if (((Boolean) r3.a(r4)).booleanValue() == false) goto L11;
        int r6 = 9;
    L12:
        r1.addRule(r6);
        this.h.a(r13);
        int r7 = a(((Integer) this.b.a(oj.V1)).intValue());
        int r8 = a(((Integer) this.b.a(oj.U1)).intValue());
        r1.setMargins(r8, r7, r8, 0);
        this.g.addView(this.h, r1);
        this.h.bringToFront();
        int r2 = a(((Integer) this.b.a(oj.X1)).intValue());
        View r9 = new View(this.a);
        r9.setBackgroundColor(0);
        int r14 = r13 + r2;
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(r14, r14);
        r10.addRule(10);
        if (((Boolean) this.b.a(r4)).booleanValue() == true) goto L16;
        r5 = 11;
    L16:
        r10.addRule(r5);
        r10.setMargins(r8 - a(5), r7 - a(5), r8 - a(5), 0);
        r9.setOnClickListener(new j0(this));
        this.g.addView(r9, r10);
        r9.bringToFront();
        return;
    L11:
        r6 = 11;
        goto L12
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.k("ExpandedAdDialog", "Attempting to create duplicate close button");
        return;
    }

    private /* synthetic */ void b(View r1) {
        if (this.h.isClickable() == false) goto L6;
        this.h.performClick();
        return;
    }

    static /* synthetic */ void b(f r0) {
        super.dismiss();
    }

    public static /* synthetic */ void c(f r0) {
        r0.f();
    }

    private void d() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(13);
        this.d.setLayoutParams(r0);
        RelativeLayout r1 = new RelativeLayout(this.a);
        this.g = r1;
        r1.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.g.setBackgroundColor(-1157627904);
        this.g.addView(this.d);
        if (this.f.k1() == true) goto L5;
        a(this.f.d1());
        g();
    L5:
        setContentView(this.g);
    }

    public static /* synthetic */ void d(f r0, View r1) {
        r0.b(r1);
    }

    private /* synthetic */ void e() {
        this.g.removeView(this.d);
        b(this);
    }

    public static /* synthetic */ void e(f r0, View r1) {
        r0.a(r1);
    }

    private /* synthetic */ void f() {
    L7:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.a("ExpandedAdDialog", "Unable to fade in close button", th);
    L11:
        a();
        return;
    L3:
        if (this.h != null) goto L5;
        a();     // Catch: Throwable -> L7
    L5:
        this.h.setVisibility(0);     // Catch: Throwable -> L7
        this.h.bringToFront();     // Catch: Throwable -> L7
        AlphaAnimation r0 = new AlphaAnimation(0.0f, 1.0f);     // Catch: Throwable -> L7
        r0.setDuration(300);     // Catch: Throwable -> L7
        r0.setAnimationListener(new a(this));     // Catch: Throwable -> L7
        this.h.startAnimation(r0);     // Catch: Throwable -> L7
    }

    public static /* synthetic */ void f(f r0) {
        r0.e();
    }

    private void g() {
        this.a.runOnUiThread(new k0(this));
    }

    public com.applovin.impl.sdk.ad.a b() {
        return this.f;
    }

    public b c() {
        return this.d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface, com.applovin.impl.r6
    public void dismiss() {
        this.a.runOnUiThread(new l0(this));
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.d.a("javascript:al_onBackPressed();");
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        d();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Window r1 = getWindow();     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.setFlags(this.a.getWindow().getAttributes().flags, this.a.getWindow().getAttributes().flags);     // Catch: Throwable -> L10
        r1.addFlags(16777216);     // Catch: Throwable -> L10
    L15:
        return;
    L7:
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        this.c.b("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.c.a("ExpandedAdDialog", "Setting window flags failed.", th);
        return;
    }
}
