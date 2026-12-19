package com.inmobi.ads.controllers;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.g2;
import com.inmobi.media.i1;
import com.inmobi.media.l1;
import com.inmobi.media.l5;
import com.inmobi.media.p7;
import com.inmobi.media.ub;
import com.inmobi.media.w5;
import com.inmobi.media.ye;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    @Nullable
    public i1 o;

    @Nullable
    public i1 p;

    @Nullable
    public i1 q;

    @Nullable
    public i1 r;

    public b(@NotNull PublisherCallbacks r2) {
        Intrinsics.checkNotNullParameter(r2, "callbacks");
        b(r2);
    }

    public static final void a(b r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onAdDisplayFailed");
    L6:
        PublisherCallbacks r2 = r3.l();
        if (r2 == null) goto L10;
        r2.onAdDisplayFailed();
    L10:
        l5 r4 = r3.p();
        if (r4 == null) goto L15;
        r4.a();
        return;
    }

    public static final void a(b r1, RelativeLayout r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$audio");
        r1.b(r2);
    }

    public static final void a(b r1, AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        PublisherCallbacks r3 = r1.l();
        if (r3 == null) goto L7;
        r3.onAdFetchSuccessful(r2);
        return;
    }

    public static final void b(b r1, AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        PublisherCallbacks r3 = r1.l();
        if (r3 == null) goto L7;
        r3.onAdLoadSucceeded(r2);
        return;
    }

    public final void a(@NotNull final RelativeLayout r5) {
        Intrinsics.checkNotNullParameter(r5, "audio");
        l5 r0 = p();
        if (r0 == null) goto L22;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "show called");
    L22:
    L11:
        e = move-exception;
        i1 r1 = this.r;
        if (r1 == null) goto L16;
        r1.d(26);
    L16:
        String r3 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        p7.a((byte) 1, r3, "Unable to show ad; SDK encountered an unexpected error");
        l5 r4 = p();
        if (r4 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r4.b(r3, Intrinsics.o("Show failed with unexpected error: ", e.getMessage()));
    L20:
        w5.a.a(new g2(e));
        return;
    L7:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L9;
        b(r5);     // Catch: Exception -> L11
        return;
    L9:
        s().post(new t(this, r5));     // Catch: Exception -> L11
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "onAdDisplayed");
    L6:
        super.a(r4);
        a r5 = j();
        if (r5 == null) goto L11;
        r5.B0();
        return;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@Nullable a r2, @NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        l5 r4 = p();
        if (r4 == null) goto L6;
        String r5 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.b(r5, "onAdLoadFailed");
    L6:
        l5 r6 = p();
        if (r6 == null) goto L11;
        r6.a();
        return;
    }

    @Override // com.inmobi.ads.controllers.e
    public void a(short r4) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.b(r1, Intrinsics.o("submitAdLoadDroppedAtSDK ", this));
    L6:
        i1 r2 = this.r;
        if (r2 == null) goto L11;
        r2.a(r4);
        return;
    }

    @Override // com.inmobi.ads.controllers.e
    public void a(@Nullable byte[] r1, @NotNull PublisherCallbacks r2) {
        Intrinsics.checkNotNullParameter(r2, "callbacks");
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("onAdDismissed ", this));
    L6:
        a((byte) 0);
        l5 r1 = p();
        if (r1 == null) goto L10;
        String r3 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.e(r3, "AdManager state - CREATED");
    L10:
        l5 r4 = p();
        if (r4 == null) goto L14;
        r4.a();
    L14:
        super.b();
    }

    public final void b(RelativeLayout r10) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "showAudioAd");
    L6:
        i1 r1 = this.q;
        boolean r3 = false;
        if (r1 != null) goto L9;
        boolean r4 = false;
    L11:
        if (r4 == false) goto L21;
        String r11 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        p7.a((byte) 1, r11, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
        l5 r5 = p();
        if (r5 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r5.b(r11, "ad is active");
    L16:
        i1 r12 = this.r;
        if (r12 == null) goto L137;
        r12.d(15);
        return;
    L137:
        return;
    L21:
        i1 r6 = this.r;
        if (r6 == null) goto L82;
        l5 r7 = r6.j;
        if (r7 == null) goto L29;
        String r8 = a.k();
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.a(r8, "canProceedToShow");
    L29:
        if (r6.b0() == false) goto L41;
        String r9 = a.k();
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        p7.a((byte) 1, r9, "Ad Show has failed because current ad is expired. Please call load() again.");
        l5 r13 = r6.j;
        if (r13 == null) goto L34;
        String r14 = a.k();
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, "ad is expired");
    L34:
        short r15 = 2153;
        l5 r16 = r6.j;
        if (r16 == null) goto L38;
        String r17 = a.k();
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r16.e(r17, "AdUnit " + r6 + " state - CREATED");
    L38:
        r6.d((byte) 0);
    L39:
        r6.d(r15);
    L40:
        boolean r18 = false;
    L80:
        if (r18 != true) goto L82;
        boolean r19 = true;
    L83:
        if (r19 == false) goto L138;
        l5 r20 = p();
        if (r20 == null) goto L88;
        String r21 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r21, "TAG");
        r20.c(r21, Intrinsics.o("swapAdUnits ", this));
    L88:
        i1 r22 = this.q;
        if (Intrinsics.c(r22, this.o) == false) goto L93;
        this.q = this.p;
        i1 r23 = this.o;
    L91:
        this.r = r23;
    L100:
        l5 r24 = p();
        if (r24 == null) goto L104;
        String r25 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r25, "TAG");
        r24.c(r25, Intrinsics.o("displayAd ", this));
    L104:
        i1 r26 = this.q;
        if (r26 != null) goto L107;
        com.inmobi.media.i r27 = null;
    L108:
        if (r27 == null) goto L139;
        ub r28 = (ub) r27;
        ye r29 = r28.getViewableAd();
        i1 r30 = this.q;
        if (r30 == null) goto L119;
        com.inmobi.media.x r31 = r30.Q();
        if (r31 == null) goto L119;
        if (r31.p() != true) goto L119;
        r3 = true;
    L119:
        if (r3 == false) goto L121;
        r28.e();
    L121:
        ViewParent r32 = r28.getParent();
        if ((r32 instanceof ViewGroup) == false) goto L124;
        ViewGroup r33 = (ViewGroup) r32;
    L125:
        RelativeLayout.LayoutParams r34 = new RelativeLayout.LayoutParams(-1, -1);
        View r35 = r29.d();
        r29.a(null);
        i1 r36 = this.r;
        if (r36 == null) goto L129;
        r36.H0();
    L129:
        if (r33 != null) goto L131;
        r10.addView(r35, r34);
    L132:
        i1 r110 = this.r;
        if (r110 == null) goto L140;
        r110.m();
        return;
    L140:
        return;
    L131:
        r33.removeAllViews();
        r33.addView(r35, r34);
        goto L132
    L124:
        r33 = null;
        goto L125
    L139:
        return;
    L107:
        r27 = r26.r();
        goto L108
    L93:
        if (Intrinsics.c(r22, this.p) == true) goto L96;
        if (r22 == null) goto L96;
        boolean r37 = false;
    L98:
        if (r37 == false) goto L100;
        this.q = this.o;
        r23 = this.p;
    L96:
        r37 = true;
        goto L98
    L138:
        return;
    L41:
        byte r38 = r6.V();
        if (r38 != 1) goto L45;
    L46:
        boolean r39 = true;
    L49:
        if (r39 == false) goto L60;
        p7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        l5 r40 = r6.j;
        if (r40 == null) goto L54;
        String r41 = a.k();
        Intrinsics.checkNotNullExpressionValue(r41, "TAG");
        r40.b(r41, "ad is not ready");
    L54:
        l5 r42 = r6.j;
        if (r42 == null) goto L58;
        String r43 = a.k();
        Intrinsics.checkNotNullExpressionValue(r43, "TAG");
        r42.c(r43, "callback - onShowFailure");
    L58:
        r15 = 2152;
        goto L39
    L60:
        if (r38 != 3) goto L70;
        p7.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
        r6.d(0);
        l5 r44 = r6.j;
        if (r44 == null) goto L65;
        String r45 = a.k();
        Intrinsics.checkNotNullExpressionValue(r45, "TAG");
        r44.c(r45, "callback - onShowFailure");
    L65:
        l5 r46 = r6.j;
        if (r46 == null) goto L40;
        String r47 = a.k();
        Intrinsics.checkNotNullExpressionValue(r47, "TAG");
        String r48 = "ad is failed";
    L69:
        r46.b(r47, r48);
        goto L40
    L70:
        if (r38 != 0) goto L79;
        p7.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
        r6.d(0);
        l5 r49 = r6.j;
        if (r49 == null) goto L75;
        String r50 = a.k();
        Intrinsics.checkNotNullExpressionValue(r50, "TAG");
        r49.c(r50, "callback - onShowFailure");
    L75:
        r46 = r6.j;
        if (r46 == null) goto L40;
        r47 = a.k();
        Intrinsics.checkNotNullExpressionValue(r47, "TAG");
        r48 = "show called before load";
        goto L69
    L79:
        r18 = true;
        goto L80
    L45:
        if (r38 == 2) goto L46;
        r39 = false;
    L82:
        r19 = false;
        goto L83
    L9:
        r4 = r1.G0();
        goto L11
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull final AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onAdFetchSuccess ", this));
    L6:
        i1 r1 = this.r;
        if (r1 != null) goto L9;
        com.inmobi.media.e r3 = null;
    L10:
        if (r3 != null) goto L16;
        l5 r6 = p();
        if (r6 == null) goto L15;
        String r4 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r6.b(r4, "adObject is null, fetch failed");
    L15:
        a(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return;
    L16:
        l5 r7 = p();
        if (r7 == null) goto L20;
        String r8 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.c(r8, "Ad fetch successful, calling loadIntoView()");
    L20:
        super.b(r5);
        s().post(new s(this, r5));
        return;
    L9:
        r3 = r1.t();
        goto L10
    }

    @UiThread
    public final void b(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "adSize");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("load 1 ", this));
    L6:
        i1 r1 = this.r;
        if (r1 != null) goto L10;
        return;
    L10:
        if (a("InMobi", r1.Q().toString(), l()) == true) goto L12;
        return;
    L12:
        if (r1.e((byte) 1) == false) goto L20;
        a((byte) 1);
        l5 r3 = p();
        if (r3 == null) goto L17;
        String r4 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.e(r4, "AdManager state - LOADING");
    L17:
        d(null);
        r1.e(r6);
        r1.d(false);
        return;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void c(@NotNull final AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onAdLoadSucceeded ", this));
    L6:
        super.c(r5);
        a((byte) 0);
        l5 r1 = p();
        if (r1 == null) goto L10;
        String r3 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.e(r3, "AdManager state - CREATED");
    L10:
        l5 r4 = p();
        if (r4 == null) goto L14;
        String r6 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r4.c(r6, "Ad load successful, providing callback");
    L14:
        s().post(new v(this, r5));
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void d() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("onAdShowFailed ", this));
    L6:
        s().post(new u(this));
    }

    @Override // com.inmobi.ads.controllers.e
    @Nullable
    public a j() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("shouldUseForegroundUnit ", this));
    L6:
        i1 r1 = this.q;
        if (r1 != null) goto L9;
        Byte r3 = null;
    L10:
        l5 r4 = p();
        if (r4 == null) goto L14;
        String r5 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.e(r5, Intrinsics.o("State - ", r3));
    L14:
        boolean r6 = true;
        if (r3 != null) goto L18;
    L20:
        boolean r7 = false;
    L21:
        if (r7 == true) goto L38;
        if (r3 != null) goto L25;
    L27:
        boolean r8 = false;
    L28:
        if (r8 == true) goto L38;
        if (r3 != null) goto L32;
    L34:
        boolean r9 = false;
    L35:
        if (r9 == true) goto L38;
        r6 = false;
        goto L38
    L32:
        if (r3.byteValue() != 6) goto L34;
        r9 = true;
        goto L35
    L25:
        if (r3.byteValue() != 7) goto L27;
        r8 = true;
    L38:
        if (r6 == false) goto L41;
        return this.q;
    L41:
        return this.r;
    L18:
        if (r3.byteValue() != 4) goto L20;
        r7 = true;
        goto L21
    L9:
        r3 = Byte.valueOf(r1.V());
        goto L10
    }

    @Override // com.inmobi.ads.controllers.e
    public boolean u() {
        if (this.o != null) goto L5;
    L7:
        return false;
    L5:
        if (this.p == null) goto L7;
        return true;
    }

    @Override // com.inmobi.ads.controllers.e
    public void x() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("submitAdLoadCalled ", this));
    L6:
        i1 r2 = this.r;
        if (r2 == null) goto L11;
        r2.x0();
        return;
    }

    public final void y() throws IllegalStateException {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("loadIntoView ", this));
    L6:
        i1 r1 = this.r;
        if (r1 == null) goto L17;
        if (a("InMobi", r1.Q().toString()) == false) goto L18;
        a((byte) 8);
        l5 r3 = p();
        if (r3 == null) goto L14;
        String r4 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.e(r4, "AdManager state - LOADING_INTO_VIEW");
    L14:
        r1.n0();
        return;
    L18:
        return;
    L17:
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.".toString());
    }

    public final void z() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("unregisterLifecycleCallbacks ", this));
    L6:
        i1 r2 = this.o;
        if (r2 == null) goto L10;
        r2.L0();
    L10:
        i1 r3 = this.p;
        if (r3 == null) goto L15;
        r3.L0();
        return;
    }
}
