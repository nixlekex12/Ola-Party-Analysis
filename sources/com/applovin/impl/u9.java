package com.applovin.impl;

import android.app.Activity;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class u9 extends m9 {
    public u9(com.applovin.impl.sdk.ad.b r1, Activity r2, com.applovin.impl.sdk.k r3) {
        super(r1, r2, r3);
    }

    private static /* synthetic */ void a(com.applovin.impl.adview.l r1, long r2) {
        ar.a(r1, r2, null);
    }

    private static /* synthetic */ boolean a(View r0, MotionEvent r1) {
        return true;
    }

    private static /* synthetic */ void b(com.applovin.impl.adview.l r1, long r2) {
        ar.b(r1, r2, null);
    }

    public static /* synthetic */ void c(com.applovin.impl.adview.l r0, long r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void d(com.applovin.impl.adview.l r0, long r1) {
        b(r0, r1);
    }

    public static /* synthetic */ boolean e(View r0, MotionEvent r1) {
        return a(r0, r1);
    }

    @Override // com.applovin.impl.m9
    public /* bridge */ /* synthetic */ void a(View r1) {
        super.a(r1);
    }

    public void a(ImageView r17, com.applovin.impl.adview.g r18, final com.applovin.impl.adview.l r19, o r20, ProgressBar r21, f3 r22, View r23, AppLovinAdView r24, com.applovin.impl.adview.k r25, ImageView r26, ViewGroup r27) {
        if (this.c.p0() != com.applovin.impl.sdk.ad.b.e.b) goto L7;
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-1, -2, 48);
    L16:
        r24.setLayoutParams(this.e);
        this.d.addView(r24);
        View r8 = new View(this.b);
        r8.setLayoutParams(this.e);
        r8.setBackgroundColor(Color.argb(254, 0, 0, 0));
        r8.setOnTouchListener(new y70());
        this.d.addView(r8);
        r23.setLayoutParams(r12);
        this.d.addView(r23);
        if (r19 == null) goto L24;
        rq r7 = this.c.i0();
        LinearLayout r9 = new LinearLayout(this.b);
        r9.setOrientation(1);
        r9.setWeightSum(100.0f);
        r9.setGravity(r7.e());
        ViewGroup.LayoutParams r13 = new FrameLayout.LayoutParams(-1, -1);
        LinearLayout r14 = new LinearLayout(this.b);
        r14.setOrientation(0);
        r14.setWeightSum(100.0f);
        r14.setGravity(r7.e());
        ViewGroup.LayoutParams r15 = new LinearLayout.LayoutParams(-2, 0, r7.f());
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(0, -1, r7.i());
        int r11 = AppLovinSdkUtils.dpToPx(this.b, r7.g());
        r10.setMargins(r11, r11, r11, r11);
        r14.addView(r19, r10);
        r9.addView(r14, r15);
        this.d.addView(r9, r13);
        if (r7.a() <= 0.0f) goto L22;
        r19.setVisibility(4);
        long r16 = zp.c(r7.a());
        final long r110 = r7.b();
        AppLovinSdkUtils.runOnUiThreadDelayed(new z70(r19, r110), r16);
    L22:
        if (r7.c() <= 0.0f) goto L24;
        long r28 = zp.c(r7.c());
        final long r111 = r7.d();
        AppLovinSdkUtils.runOnUiThreadDelayed(new a80(r19, r111), r28);
    L24:
        if (r18 != null) goto L26;
    L30:
        if (r17 == null) goto L32;
        int r2 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.z2)).intValue());
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(r2, r2, ((Integer) this.a.a(oj.B2)).intValue());
        int r4 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.A2)).intValue());
        r3.setMargins(r4, r4, r4, r4);
        this.d.addView(r17, r3);
    L32:
        if (r20 == null) goto L34;
        this.d.addView(r20, this.e);
    L34:
        if (r22 == null) goto L36;
        int r1 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.k2)).intValue());
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(r1, r1, ((Integer) this.a.a(oj.j2)).intValue());
        int r6 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.i2)).intValue());
        r5.setMargins(r6, r6, r6, r6);
        this.d.addView(r22, r5);
    L36:
        if (r21 == null) goto L39;
        FrameLayout.LayoutParams r29 = new FrameLayout.LayoutParams(-1, 20, 80);
        r29.setMargins(0, 0, 0, ((Integer) this.a.a(oj.E2)).intValue());
        this.d.addView(r21, r29);
    L39:
        if (r26 == null) goto L44;
        bq r30 = (bq) this.c;
        if (r30.q1() == false) goto L44;
        int r31 = AppLovinSdkUtils.dpToPx(this.b, r30.k1().f());
        int r32 = AppLovinSdkUtils.dpToPx(this.b, r30.k1().c());
        int r33 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.X4)).intValue());
        FrameLayout.LayoutParams r34 = new FrameLayout.LayoutParams(r31, r32, 83);
        r34.setMargins(r33, r33, r33, r33);
        this.d.addView(r26, r34);
    L44:
        if (r25 == null) goto L47;
        this.d.addView(r25, this.e);
    L47:
        if (r27 == null) goto L49;
        r27.addView(this.d);
        return;
    L49:
        this.b.setContentView(this.d);
        return;
    L26:
        if (this.c.E0() == false) goto L28;
        int r35 = 48;
        int r112 = 3;
    L29:
        a(this.c.l(), r35 | r112, r18);
        goto L30
    L28:
        r35 = 48;
        r112 = 5;
        goto L29
    L7:
        if (this.c.p0() != com.applovin.impl.sdk.ad.b.e.c) goto L10;
        r12 = new FrameLayout.LayoutParams(-1, -2, 80);
        goto L16
    L10:
        if (this.c.p0() != com.applovin.impl.sdk.ad.b.e.d) goto L13;
        r12 = new FrameLayout.LayoutParams(-2, -1, 3);
        goto L16
    L13:
        if (this.c.p0() != com.applovin.impl.sdk.ad.b.e.f) goto L15;
        r12 = new FrameLayout.LayoutParams(-2, -1, 5);
        goto L16
    L15:
        r12 = this.e;
        goto L16
    }

    @Override // com.applovin.impl.m9
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.adview.g r1) {
        super.a(r1);
    }

    public void a(com.applovin.impl.adview.g r4, com.applovin.impl.adview.k r5, View r6, ProgressBar r7) {
        if (r6 == null) goto L5;
        r6.setVisibility(0);
    L5:
        e0.a(this.d, r6);
        int r8 = 48;
        if (r4 != null) goto L8;
    L12:
        if (r7 != null) goto L14;
    L17:
        if (r5 == null) goto L20;
        this.d.addView(r5, this.e);
        return;
    L20:
        return;
    L14:
        if (((Boolean) this.a.a(oj.M2)).booleanValue() == false) goto L16;
        r8 = 80;
    L16:
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-1, 20, r8);
        r9.setMargins(0, 0, 0, ((Integer) this.a.a(oj.N2)).intValue());
        this.d.addView(r7, r9);
        goto L17
    L8:
        if (this.c.y0() == false) goto L10;
        int r1 = 3;
    L11:
        com.applovin.impl.sdk.ad.b.d r2 = this.c.l();
        a(r2, r1 | 48, r4);
        goto L12
    L10:
        r1 = 5;
        goto L11
    }
}
