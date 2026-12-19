package com.inmobi.ads.controllers;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.kb;
import com.inmobi.media.l5;
import com.inmobi.media.p1;
import com.inmobi.media.p7;
import com.inmobi.media.sb;
import com.inmobi.media.ub;
import com.inmobi.media.ye;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c extends e {

    @NotNull
    private final String o;
    private final String p;

    @Nullable
    private p1 q;

    @Nullable
    private p1 r;

    @Nullable
    private p1 s;

    @Nullable
    private p1 t;

    public c() {
        this.o = "InMobi";
        this.p = c.class.getSimpleName();
    }

    public static /* synthetic */ void A(c r0, int r1) {
        a(r0, r1);
    }

    private final boolean I() {
        p1 r0 = this.s;
        if (r0 != null) goto L5;
        Byte r1 = null;
    L6:
        l5 r2 = p();
        if (r2 == null) goto L11;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.a(r3, "shouldUseForegroundUnit " + this + " state - " + r1);
    L11:
        if (r1 != null) goto L14;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == true) goto L35;
        if (r1 != null) goto L21;
    L23:
        boolean r5 = false;
    L24:
        if (r5 == true) goto L36;
        if (r1 != null) goto L28;
    L30:
        boolean r6 = false;
    L31:
        if (r6 == true) goto L37;
        return false;
    L37:
        return true;
    L28:
        if (r1.byteValue() != 6) goto L30;
        r6 = true;
        goto L31
    L36:
        return true;
    L21:
        if (r1.byteValue() != 7) goto L23;
        r5 = true;
        goto L24
    L35:
        return true;
    L14:
        if (r1.byteValue() != 4) goto L16;
        r4 = true;
        goto L17
    L5:
        r1 = Byte.valueOf(r0.V());
        goto L6
    }

    private static final void a(c r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        p1 r3 = r1.s;
        if (r3 == null) goto L7;
        r3.a(r2, false);
        return;
    }

    private static final void a(c r4, AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$info");
        l5 r0 = r4.p();
        if (r0 == null) goto L6;
        String r2 = r4.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "callback - onAdFetchSuccessful");
    L6:
        PublisherCallbacks r1 = r4.l();
        if (r1 != null) goto L9;
        Unit r6 = null;
    L10:
        if (r6 != null) goto L16;
        l5 r7 = r4.p();
        if (r7 == null) goto L17;
        String r8 = r4.p;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "callback null");
        return;
    L17:
        return;
    L16:
        return;
    L9:
        r1.onAdFetchSuccessful(r5);
        r6 = Unit.a;
        goto L10
    }

    private final void b(RelativeLayout r6) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("displayInternal ", this));
    L6:
        p1 r2 = this.s;
        if (r2 != null) goto L9;
        return;
    L9:
        com.inmobi.media.i r3 = r2.r();
        ViewGroup r4 = null;
        if ((r3 instanceof ub) == false) goto L12;
        ub r5 = (ub) r3;
    L13:
        if (r5 != null) goto L15;
        return;
    L15:
        ye r7 = r5.getViewableAd();
        p1 r8 = this.s;
        boolean r9 = true;
        if (r8 == null) goto L24;
        com.inmobi.media.x r10 = r8.Q();
        if (r10 == null) goto L24;
        if (r10.p() != true) goto L24;
    L25:
        if (r9 == false) goto L27;
        r5.e();
    L27:
        View r11 = r7.d();
        r7.a(new HashMap());
        ViewParent r12 = r5.getParent();
        if ((r12 instanceof ViewGroup) == false) goto L30;
        r4 = (ViewGroup) r12;
    L30:
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, -1);
        if (r4 != null) goto L33;
        r6.addView(r11, r13);
        return;
    L33:
        r4.removeAllViews();
        r4.addView(r11, r13);
        return;
    L24:
        r9 = false;
        goto L25
    L12:
        r5 = null;
        goto L13
    }

    private static final void b(c r3, AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$info");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onAdLoadSucceeded");
    L6:
        PublisherCallbacks r2 = r3.l();
        if (r2 != null) goto L9;
        Unit r5 = null;
    L10:
        if (r5 != null) goto L13;
        r3.b(2184);
        return;
    L13:
        return;
    L9:
        r2.onAdLoadSucceeded(r4);
        r5 = Unit.a;
        goto L10
    }

    public static /* synthetic */ void y(c r0, AdMetaInfo r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void z(c r0, AdMetaInfo r1) {
        a(r0, r1);
    }

    public final void A() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("clear ", this));
    L6:
        K();
        p1 r2 = this.q;
        if (r2 == null) goto L10;
        r2.m();
    L10:
        this.q = null;
        p1 r3 = this.r;
        if (r3 == null) goto L14;
        r3.m();
    L14:
        this.r = null;
        a(null);
        this.s = null;
        this.t = null;
        a(null);
    }

    public final int B() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("defaultRefreshInterval ", this));
    L6:
        a r2 = j();
        if (r2 == null) goto L11;
        AdConfig r3 = r2.q();
        if (r3 == null) goto L11;
        return r3.getDefaultRefreshInterval();
    L11:
        return -1;
    }

    public final boolean C() {
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        Intrinsics.o("mForegroundBannerAdUnit == mBannerAdUnit1 ", Boolean.valueOf(Intrinsics.c(this.s, this.q)));
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        Intrinsics.o("mBackgroundBannerAdUnit == mBannerAdUnit1 ", Boolean.valueOf(Intrinsics.c(this.t, this.q)));
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        Intrinsics.o("mForegroundBannerAdUnit == mBannerAdUnit2 ", Boolean.valueOf(Intrinsics.c(this.s, this.r)));
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        Intrinsics.o("mBackgroundBannerAdUnit == mBannerAdUnit2 ", Boolean.valueOf(Intrinsics.c(this.t, this.r)));
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        p1 r0 = this.q;
        if (r0 == null) goto L6;
        r0.G0();
    L6:
        p1 r1 = this.q;
        if (r1 == null) goto L10;
        r1.V();
    L10:
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        p1 r2 = this.r;
        if (r2 == null) goto L14;
        r2.G0();
    L14:
        p1 r3 = this.r;
        if (r3 == null) goto L18;
        r3.V();
    L18:
        p1 r4 = this.s;
        if (r4 != null) goto L22;
        return false;
    L22:
        return r4.G0();
    }

    public final boolean D() {
        p1 r0 = this.s;
        if (r0 != null) goto L5;
        com.inmobi.media.e r1 = null;
    L6:
        if (r1 != null) goto L10;
        return false;
    L10:
        return Intrinsics.c(r1.p(), "audio");
    L5:
        r1 = r0.t();
        goto L6
    }

    public final void E() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("pause ", this));
    L6:
        p1 r2 = this.s;
        if (r2 == null) goto L11;
        r2.H0();
        return;
    }

    public final void F() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("registerLifeCycleCallbacks ", this));
    L6:
        p1 r2 = this.q;
        if (r2 == null) goto L10;
        r2.J0();
    L10:
        p1 r3 = this.r;
        if (r3 == null) goto L15;
        r3.J0();
        return;
    }

    public final void G() throws IllegalStateException {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("render ", this));
    L6:
        p1 r2 = this.t;
        if (r2 == null) goto L19;
        if (a(this.o, r2.Q().toString()) == true) goto L11;
        return;
    L11:
        if (w() == false) goto L16;
        p1 r3 = this.t;
        if (r3 == null) goto L16;
        r3.e((byte) 1);
    L16:
        a((byte) 8);
        r2.n0();
        return;
    L19:
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.".toString());
    }

    public final void H() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("resume ", this));
    L6:
        p1 r2 = this.s;
        if (r2 == null) goto L11;
        r2.I0();
        return;
    }

    public final void J() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("swapAdUnits ", this));
    L6:
        p1 r2 = this.s;
        if (r2 != null) goto L11;
    L8:
        this.s = this.q;
        p1 r3 = this.r;
    L9:
        this.t = r3;
        return;
    L11:
        if (Intrinsics.c(r2, this.q) == false) goto L14;
        this.s = this.r;
        r3 = this.q;
        goto L9
    L14:
        if (Intrinsics.c(r2, this.r) == true) goto L8;
    }

    public final void K() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("unregisterLifeCycleCallbacks ", this));
    L6:
        p1 r2 = this.q;
        if (r2 == null) goto L10;
        r2.L0();
    L10:
        p1 r3 = this.r;
        if (r3 == null) goto L15;
        r3.L0();
        return;
    }

    public final int a(int r4, int r5) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("getRefreshInterval ", this));
    L6:
        p1 r2 = this.t;
        if (r2 == null) goto L11;
        AdConfig r3 = r2.q();
        if (r3 == null) goto L11;
        if (r4 < r3.getMinimumRefreshInterval()) goto L15;
        return r4;
    L15:
        return r3.getMinimumRefreshInterval();
    L11:
        return r5;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    @UiThread
    public void a(int r5, final int r6, @Nullable ub r7) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onShowNextPodAd ", this));
    L6:
        super.a(r5, r6, r7);
        l5 r1 = p();
        if (r1 == null) goto L10;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, Intrinsics.o("on Show next pod ad index: ", Integer.valueOf(r5)));
    L10:
        InMobiBanner r4 = null;
        if (r7 != null) goto L41;
        ViewParent r8 = null;
    L15:
        if ((r8 instanceof InMobiBanner) == false) goto L17;
        r4 = (InMobiBanner) r8;     // Catch: Exception -> L32
    L17:
        if (r4 == null) goto L23;
        p1 r9 = this.s;     // Catch: Exception -> L32
        if (r9 == null) goto L22;
        r9.b(r6, true);     // Catch: Exception -> L32
    L22:
        b(r4);     // Catch: Exception -> L32
        s().post(new x(this, r6));     // Catch: Exception -> L32
        return;
    L23:
        p1 r10 = this.s;     // Catch: Exception -> L32
        if (r10 == null) goto L27;
        r10.f(r6);     // Catch: Exception -> L32
    L27:
        p1 r11 = this.s;     // Catch: Exception -> L32
        if (r11 == null) goto L43;
        r11.b(r6, false);     // Catch: Exception -> L32
        return;
    L43:
        return;
    L41:
        r8 = r7.getParent();     // Catch: Exception -> L32
    L32:
        p1 r12 = this.s;
        if (r12 == null) goto L36;
        r12.f(r6);
    L36:
        p1 r13 = this.s;
        if (r13 == null) goto L45;
        r13.b(r6, false);
        return;
    }

    public final void a(@NotNull Context r6, @NotNull kb r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "pubSettings");
        Intrinsics.checkNotNullParameter(r8, "adSize");
        Intrinsics.checkNotNullParameter(r9, "logType");
        Intrinsics.checkNotNullExpressionValue(this.p, "TAG");
        Intrinsics.o("initialize ", this);
        com.inmobi.media.x.a r1 = new com.inmobi.media.x.a("banner");
        Intrinsics.checkNotNullParameter(r6, "context");
        if ((r6 instanceof Activity) == false) goto L5;
        String r0 = "activity";
    L6:
        com.inmobi.media.x r10 = r1.d(r0).a(r7.a).c(r7.b).a(r7.c).a(r8).a(r7.d).e(r7.e).b(r7.f).a();
        String r11 = r7.e;
        if (r11 == null) goto L14;
        l5 r2 = p();
        if (r2 == null) goto L13;
        r2.a();
    L13:
        a(sb.a.a(r9, r11, false));
    L14:
        p1 r12 = this.q;
        if (r12 != null) goto L17;
    L23:
        this.q = new p1(r6, r10, this);
        p1 r13 = new p1(r6, r10, this);
        this.r = r13;
        this.t = this.q;
        this.s = r13;
    L24:
        l5 r14 = p();
        if (r14 == null) goto L44;
        p1 r15 = this.q;
        if (r15 == null) goto L31;
        r15.a(r14);
    L31:
        p1 r16 = this.r;
        if (r16 == null) goto L35;
        r16.a(r14);
    L35:
        l5 r17 = p();
        if (r17 == null) goto L39;
        String r18 = this.p;
        Intrinsics.checkNotNullExpressionValue(r18, "TAG");
        r17.c(r18, "adding mBannerAdUnit1 to reference tracker");
    L39:
        sb r19 = sb.a;
        p1 r20 = this.q;
        Intrinsics.e(r20);
        r19.a(r20, p());
        l5 r21 = p();
        if (r21 == null) goto L43;
        String r22 = this.p;
        Intrinsics.checkNotNullExpressionValue(r22, "TAG");
        r21.c(r22, "adding mBannerAdUnit2 to reference tracker");
    L43:
        p1 r23 = this.r;
        Intrinsics.e(r23);
        r19.a(r23, p());
    L44:
        WatermarkData r24 = t();
        if (r24 == null) goto L56;
        p1 r25 = this.q;
        if (r25 == null) goto L51;
        r25.a(r24);
    L51:
        p1 r26 = this.r;
        if (r26 == null) goto L57;
        r26.a(r24);
        return;
    L57:
        return;
    L56:
        return;
    L17:
        if (this.r == null) goto L23;
        r12.a(r6, r10, this);
        p1 r27 = this.r;
        if (r27 == null) goto L24;
        r27.a(r6, r10, this);
        goto L24
    L5:
        r0 = "others";
        goto L6
    }

    public final void a(@NotNull RelativeLayout r6) {
        Intrinsics.checkNotNullParameter(r6, "banner");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("displayAd ", this));
    L6:
        p1 r2 = this.s;
        ViewGroup r3 = null;
        if (r2 != null) goto L9;
        com.inmobi.media.i r4 = null;
    L11:
        if ((r4 instanceof ub) == false) goto L13;
        ub r5 = (ub) r4;
    L14:
        if (r5 != null) goto L16;
        return;
    L16:
        ye r7 = r5.getViewableAd();
        p1 r8 = this.s;
        boolean r9 = true;
        if (r8 == null) goto L25;
        com.inmobi.media.x r10 = r8.Q();
        if (r10 == null) goto L25;
        if (r10.p() != true) goto L25;
    L26:
        if (r9 == false) goto L28;
        r5.e();
    L28:
        ViewParent r11 = r5.getParent();
        if ((r11 instanceof ViewGroup) == false) goto L31;
        r3 = (ViewGroup) r11;
    L31:
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-1, -1);
        View r13 = r7.d();
        r7.a(new HashMap());
        p1 r14 = this.t;
        if (r14 == null) goto L35;
        r14.H0();
    L35:
        if (r3 != null) goto L37;
        r6.addView(r13, r12);
    L38:
        p1 r15 = this.t;
        if (r15 == null) goto L43;
        r15.m();
        return;
    L43:
        return;
    L37:
        r3.removeAllViews();
        r3.addView(r13, r12);
    L25:
        r9 = false;
        goto L26
    L13:
        r5 = null;
        goto L14
    L9:
        r4 = r2.r();
        goto L11
    }

    @Override // com.inmobi.ads.controllers.e
    public void a(@NotNull WatermarkData r2) {
        Intrinsics.checkNotNullParameter(r2, "watermarkData");
        super.a(r2);
        p1 r0 = this.q;
        if (r0 == null) goto L6;
        r0.a(r2);
    L6:
        p1 r1 = this.r;
        if (r1 == null) goto L11;
        r1.a(r2);
        return;
    }

    @UiThread
    public final void a(@NotNull PublisherCallbacks r5, @NotNull String r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "callbacks");
        Intrinsics.checkNotNullParameter(r6, "adSize");
        l5 r0 = p();
        if (r0 == null) goto L7;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("load 1 ", this));
    L7:
        if (Intrinsics.c(v(), Boolean.FALSE) == false) goto L17;
        b(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
        p1 r8 = this.t;
        if (r8 == null) goto L12;
        r8.a(2006);
    L12:
        p7.a((byte) 1, this.o, "Cannot call load() API after calling load(byte[])");
        l5 r9 = p();
        if (r9 == null) goto L38;
        String r10 = this.p;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "Cannot call load() API after calling load(byte[])");
        return;
    L38:
        return;
    L17:
        a(Boolean.TRUE);
        if (l() != null) goto L20;
        b(r5);
    L20:
        p1 r1 = this.t;
        if (r1 != null) goto L23;
        return;
    L23:
        if (a(this.o, String.valueOf(r1.Q()), r5) == false) goto L40;
        p1 r11 = this.t;
        if (r11 != null) goto L28;
    L30:
        boolean r12 = false;
    L31:
        if (r12 == false) goto L41;
        l5 r13 = p();
        if (r13 == null) goto L36;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r13.e(r3, "AdManager state - LOADING");
    L36:
        a((byte) 1);
        d(null);
        p1 r14 = this.t;
        Intrinsics.e(r14);
        r14.e(r6);
        p1 r15 = this.t;
        Intrinsics.e(r15);
        r15.d(r7);
        return;
    L41:
        return;
    L28:
        if (r11.e(o()) != true) goto L30;
        r12 = true;
        goto L31
    }

    @Override // com.inmobi.ads.controllers.e
    public void a(@Nullable byte[] r5, @NotNull PublisherCallbacks r6) {
        Intrinsics.checkNotNullParameter(r6, "callbacks");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("load 2 ", this));
    L6:
        boolean r3 = true;
        if (Intrinsics.c(v(), Boolean.TRUE) == false) goto L13;
        p7.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
        l5 r7 = p();
        if (r7 == null) goto L43;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.b(r1, "Cannot call load(byte[]) API after load() API is called");
        return;
    L43:
        return;
    L13:
        a(Boolean.FALSE);
        a((byte) 1);
        b(r6);
        if (this.t == null) goto L44;
        p1 r8 = this.s;
        if (r8 != null) goto L18;
    L22:
        p1 r9 = this.t;
        if (r9 != null) goto L26;
    L28:
        r3 = false;
    L29:
        if (r3 == false) goto L46;
        l5 r10 = p();
        if (r10 == null) goto L34;
        String r4 = this.p;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r10.c(r4, "timer started - load banner");
    L34:
        p1 r11 = this.t;
        if (r11 == null) goto L38;
        r11.k0();
    L38:
        p1 r12 = this.t;
        if (r12 == null) goto L47;
        r12.a(r5);
        return;
    L47:
        return;
    L46:
        return;
    L26:
        if (r9.e((byte) 1) != true) goto L28;
    L18:
        if (r8.d0() == true) goto L20;
        boolean r13 = true;
    L21:
        if (r13 == true) goto L22;
        return;
    L20:
        r13 = false;
        goto L21
    }

    public final boolean a(long r9) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("checkForRefreshRate ", this));
    L6:
        p1 r1 = this.t;
        if (r1 != null) goto L9;
        return false;
    L9:
        AdConfig r3 = r1.q();
        Intrinsics.e(r3);
        int r4 = r3.getMinimumRefreshInterval();
        if ((SystemClock.elapsedRealtime() - r9) >= (r4 * 1000)) goto L28;
        a(2175);
        l5 r10 = p();
        if (r10 == null) goto L15;
        String r11 = this.p;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.b(r11, "Early refresh request");
    L15:
        b(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + r4 + " seconds"));
        String r12 = this.p;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        StringBuilder r13 = new StringBuilder();
        r13.append("Ad cannot be refreshed before ");
        r13.append(r4);
        r13.append(" seconds (AdPlacement Id = ");
        p1 r6 = this.t;
        com.inmobi.media.x r7 = null;
        if (r6 != null) goto L18;
        com.inmobi.media.x r8 = null;
    L19:
        r13.append(r8);
        r13.append(')');
        p7.a((byte) 1, r12, r13.toString());
        l5 r14 = p();
        if (r14 == null) goto L27;
        String r15 = this.p;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        StringBuilder r5 = new StringBuilder();
        r5.append("Ad cannot be refreshed before ");
        r5.append(r4);
        r5.append(" seconds (AdPlacement Id = ");
        p1 r16 = this.t;
        if (r16 == null) goto L26;
        r7 = r16.Q();
    L26:
        r5.append(r7);
        r5.append(')');
        r14.b(r15, r5.toString());
    L27:
        return false;
    L18:
        r8 = r6.Q();
        goto L19
    L28:
        return true;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onAdDismissed ", this));
    L6:
        a((byte) 0);
        l5 r1 = p();
        if (r1 == null) goto L10;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.e(r3, "AdManager state - CREATED");
    L10:
        super.b();
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull final AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onAdFetchSuccess ", this));
    L6:
        d(r5);
        InMobiAdRequestStatus r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        p1 r3 = this.t;
        if (r3 != null) goto L9;
        com.inmobi.media.e r4 = null;
    L10:
        if (r4 != null) goto L16;
        l5 r6 = p();
        if (r6 == null) goto L15;
        String r7 = this.p;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, "backgroundAdUnit ad object is null");
    L15:
        a(null, r1);
        b(2189);
        return;
    L16:
        l5 r8 = p();
        if (r8 == null) goto L20;
        String r9 = this.p;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.c(r9, "Ad fetch successful, calling loadAd()");
    L20:
        super.b(r5);
        s().post(new y(this, r5));
        return;
    L9:
        r4 = r3.t();
        goto L10
    }

    public final void b(short r4) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("submitAdLoadFailed ", this));
    L6:
        a r2 = j();
        if (r2 == null) goto L11;
        r2.b(r4);
        return;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void c(@NotNull final AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onAdLoadSucceeded ", this));
    L6:
        super.c(r5);
        a((byte) 0);
        l5 r1 = p();
        if (r1 == null) goto L10;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, "Ad load successful, providing callback");
    L10:
        s().post(new w(this, r5));
    }

    @Override // com.inmobi.ads.controllers.e
    @Nullable
    public a j() {
        if (I() == false) goto L6;
        return this.s;
    L6:
        return this.t;
    }

    @Override // com.inmobi.ads.controllers.e
    public boolean u() {
        if (this.q != null) goto L5;
    L7:
        return false;
    L5:
        if (this.r == null) goto L7;
        return true;
    }

    public final boolean y() {
        l5 r0 = p();
        if (r0 == null) goto L7;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("canProceedForSuccess ", this));
    L7:
        if (this.s != null) goto L9;
        return true;
    L9:
        p1 r2 = this.t;
        if (r2 == null) goto L13;
        r2.V();
    L13:
        return true;
    }

    public final boolean z() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("canScheduleRefresh ", this));
    L6:
        p1 r1 = this.t;
        if (r1 != null) goto L9;
        return false;
    L9:
        Byte r3 = Byte.valueOf(r1.V());
        if (r3 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == true) goto L41;
        if (r3 != null) goto L20;
    L22:
        boolean r5 = false;
    L23:
        if (r5 == true) goto L41;
        if (r3 != null) goto L27;
    L29:
        boolean r6 = false;
    L30:
        if (r6 == true) goto L41;
        p1 r7 = this.s;
        if (r7 != null) goto L35;
    L37:
        boolean r8 = false;
    L38:
        if (r8 == true) goto L41;
        return true;
    L35:
        if (r7.V() != 7) goto L37;
        r8 = true;
        goto L38
    L27:
        if (r3.byteValue() != 2) goto L29;
        r6 = true;
        goto L30
    L20:
        if (r3.byteValue() != 1) goto L22;
        r5 = true;
    L41:
        l5 r9 = p();
        if (r9 == null) goto L45;
        String r10 = this.p;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.c(r10, "Ignoring an attempt to schedule refresh when an ad is already loading or active.");
    L45:
        return false;
    L13:
        if (r3.byteValue() != 4) goto L15;
        r4 = true;
        goto L16
    }
}
