package com.inmobi.ads.controllers;

import android.annotation.SuppressLint;
import android.content.Context;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.media.k6;
import com.inmobi.media.kb;
import com.inmobi.media.l5;
import com.inmobi.media.p7;
import com.inmobi.media.s4;
import com.inmobi.media.sb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d extends e {

    @Nullable
    private k6 o;
    private boolean p;

    public d() {
    }

    public static /* synthetic */ void A(d r0, AdMetaInfo r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void B(d r0) {
        c(r0);
    }

    public static /* synthetic */ void C(d r0) {
        a(r0);
    }

    private static final void a(d r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "callback - onAdDismissed");
    L6:
        PublisherCallbacks r4 = r3.l();
        if (r4 == null) goto L11;
        r4.onAdDismissed();
        return;
    }

    private static final void a(d r3, AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$info");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onAdFetchSuccessful(r4);
        return;
    }

    public static /* synthetic */ void a(d r0, kb r1, Context r2, boolean r3, String r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = true;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = "intHtml";
    L8:
        r0.a(r1, r2, r3, r4);
    }

    private final void a(boolean r4, short r5) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.a("InterstitialUnifiedAdManager", "onShowFailure");
    L6:
        if (r5 == 0) goto L11;
        k6 r1 = this.o;
        if (r1 == null) goto L11;
        r1.c(r5);
    L11:
        s().post(new c0(this));
        if (r4 == false) goto L21;
        l5 r6 = p();
        if (r6 == null) goto L17;
        r6.e("InterstitialUnifiedAdManager", "AdManager state - FAILED");
    L17:
        a((byte) 6);
        k6 r7 = this.o;
        if (r7 == null) goto L21;
        r7.m();
    L21:
        l5 r8 = p();
        if (r8 == null) goto L26;
        r8.a();
        return;
    }

    private static final void b(d r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
    L6:
        PublisherCallbacks r1 = r3.l();
        if (r1 == null) goto L10;
        r1.onAdDisplayFailed();
    L10:
        r3.z();
    }

    private static final void b(d r3, AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$info");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onAdLoadSucceeded(r4);
        return;
    }

    @SuppressLint({"SwitchIntDef"})
    private final void c(a r5, InMobiAdRequestStatus r6) {
        byte r0 = q();
        if (r0 == 8) goto L6;
        if (r0 == 1) goto L6;
        boolean r3 = false;
    L8:
        if (r3 == false) goto L11;
        b(r5, r6);
        return;
    L11:
        if (r0 != 2) goto L18;
        p7.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
        l5 r1 = p();
        if (r1 == null) goto L16;
        r1.b("InMobi", "Unable to Show Ad, canShowAd Failed");
    L16:
        a(true, 0);
        return;
    L18:
        if (r0 != 5) goto L24;
        p7.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
        l5 r2 = p();
        if (r2 == null) goto L23;
        r2.b("InMobi", "Ad will be dismissed, Internal error");
    L23:
        z();
        b();
        return;
    L24:
        p7.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
        l5 r4 = p();
        if (r4 == null) goto L32;
        r4.b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
        return;
    L32:
        return;
    L6:
        r3 = true;
        goto L8
    }

    private static final void c(d r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
    L6:
        PublisherCallbacks r1 = r3.l();
        if (r1 == null) goto L10;
        r1.onAdDisplayFailed();
    L10:
        l5 r2 = r3.p();
        if (r2 == null) goto L14;
        r2.a();
    L14:
        r3.z();
    }

    private final void e(final AdMetaInfo r4) {
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.a("InterstitialUnifiedAdManager", "onLoadSuccess");
    L6:
        super.c(r4);
        l5 r1 = p();
        if (r1 == null) goto L10;
        r1.e("InterstitialUnifiedAdManager", "AdManager state - LOADED");
    L10:
        a((byte) 2);
        s().post(new b0(this, r4));
    }

    public static /* synthetic */ void y(d r0, AdMetaInfo r1) {
        a(r0, r1);
    }

    @SuppressLint({"SwitchIntDef"})
    private final boolean y() {
        byte r0 = q();
        if (r0 != 1) goto L12;
        l5 r1 = p();
        if (r1 == null) goto L8;
        r1.b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
    L8:
        p7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        short r2 = 2147;
    L9:
        a(false, r2);
    L10:
        return false;
    L12:
        if (r0 != 7) goto L19;
        p7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        l5 r3 = p();
        if (r3 == null) goto L17;
        r3.b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
    L17:
        r2 = 2168;
        goto L9
    L19:
        if (r0 != 5) goto L32;
        k6 r4 = this.o;
        if (r4 == null) goto L10;
        p7.a((byte) 1, "InMobi", Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", r4.Q()));
        l5 r5 = p();
        if (r5 == null) goto L30;
        k6 r6 = this.o;
        if (r6 != null) goto L28;
        com.inmobi.media.x r7 = null;
    L29:
        r5.b("InMobi", Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", r7));
        goto L30
    L28:
        r7 = r6.Q();
    L30:
        r2 = 2148;
        goto L9
    L32:
        if (this.p == false) goto L43;
        k6 r8 = this.o;
        if (r8 == null) goto L37;
        r8.c(2149);
    L37:
        p7.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
        l5 r9 = p();
        if (r9 == null) goto L41;
        r9.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
    L41:
        return false;
    L43:
        return true;
    }

    private final void z() {
        k6 r0 = this.o;
        if (r0 == null) goto L7;
        r0.c((byte) 4);
        return;
    }

    public static /* synthetic */ void z(d r0) {
        b(r0);
    }

    public final boolean A() {
        k6 r0 = this.o;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (2 == q()) goto L9;
        return false;
    L9:
        return r0.I0();
    }

    public final void B() throws IllegalStateException {
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "render");
    L6:
        k6 r1 = this.o;
        if (r1 == null) goto L76;
        if (r1.I0() != true) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L21;
        if (n() == null) goto L21;
        l5 r3 = p();
        if (r3 == null) goto L19;
        r3.a("InterstitialUnifiedAdManager", "already in ready state");
    L19:
        AdMetaInfo r4 = n();
        Intrinsics.e(r4);
        e(r4);
        return;
    L21:
        if (this.p == false) goto L30;
        l5 r5 = p();
        if (r5 == null) goto L26;
        r5.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
    L26:
        p7.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
        b(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        k6 r6 = this.o;
        if (r6 == null) goto L81;
        r6.b(2128);
        return;
    L81:
        return;
    L30:
        k6 r7 = this.o;
        com.inmobi.media.x r8 = null;
        if (r7 != null) goto L33;
        com.inmobi.media.e r9 = null;
    L34:
        k6 r10 = this.o;
        if (r10 == null) goto L38;
        r8 = r10.Q();
    L38:
        boolean r11 = a("InMobi", String.valueOf(r8));
        if (r9 != null) goto L49;
        l5 r12 = p();
        if (r12 == null) goto L44;
        r12.b("InterstitialUnifiedAdManager", "ad is null. failure");
    L44:
        b(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        k6 r13 = this.o;
        if (r13 == null) goto L49;
        r13.a(2166);
    L49:
        if (n() != null) goto L58;
        l5 r14 = p();
        if (r14 == null) goto L54;
        r14.b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
    L54:
        b(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        k6 r15 = this.o;
        if (r15 == null) goto L58;
        r15.a(2167);
    L58:
        if (r9 == null) goto L79;
        if (r11 == true) goto L61;
        return;
    L61:
        if (w() == false) goto L66;
        a r16 = j();
        if (r16 == null) goto L66;
        r16.e((byte) 1);
    L66:
        l5 r17 = p();
        if (r17 == null) goto L70;
        r17.e("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
    L70:
        a((byte) 8);
        k6 r18 = this.o;
        if (r18 == null) goto L82;
        r18.n0();
        return;
    L82:
        return;
    L79:
        return;
    L33:
        r9 = r7.t();
        goto L34
    L11:
        r2 = false;
        goto L12
    L76:
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.".toString());
    }

    public final void C() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "show");
    L6:
        k6 r1 = this.o;
        if (r1 == null) goto L11;
        r1.A0();
    L11:
        if (y() == true) goto L13;
        return;
    L13:
        if (s4.a.a() == false) goto L15;
        k6 r2 = this.o;
        if (r2 != null) goto L22;
    L24:
        boolean r3 = false;
    L25:
        if (r3 == false) goto L33;
        this.p = true;
        k6 r4 = this.o;
        if (r4 == null) goto L34;
        r4.i(this);
        return;
    L34:
        return;
    L33:
        return;
    L22:
        if (r2.e((byte) 4) != true) goto L24;
        r3 = true;
        goto L25
    L15:
        if (this.o == null) goto L31;
        a(true, 2141);
        return;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        super.a(r2);
        a r3 = j();
        if (r3 == null) goto L6;
        r3.B0();
    L6:
        this.p = false;
    }

    @Override // com.inmobi.ads.controllers.e
    public void a(@NotNull WatermarkData r2) {
        Intrinsics.checkNotNullParameter(r2, "watermarkData");
        super.a(r2);
        k6 r0 = this.o;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    public final void a(@NotNull kb r4, @NotNull Context r5, boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "pubSettings");
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r7, "logType");
        if (this.o != null) goto L5;
        this.o = new k6(r5, new com.inmobi.media.x.a("int").a(r4.a).c(r4.b).a(r4.c).e(r4.e).b(r4.f).a(), this);
    L5:
        if (r6 == false) goto L7;
        x();
    L7:
        String r8 = r4.e;
        if (r8 == null) goto L30;
        l5 r1 = p();
        if (r1 == null) goto L14;
        r1.a();
    L14:
        sb r2 = sb.a;
        a(r2.a(r7, r8, false));
        l5 r9 = p();
        if (r9 == null) goto L18;
        r9.c("InterstitialUnifiedAdManager", "Ad Unit initialised");
    L18:
        l5 r10 = p();
        if (r10 == null) goto L25;
        k6 r11 = this.o;
        if (r11 == null) goto L25;
        r11.a(r10);
    L25:
        l5 r12 = p();
        if (r12 == null) goto L29;
        r12.c("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
    L29:
        k6 r13 = this.o;
        Intrinsics.e(r13);
        r2.a(r13, p());
    L30:
        k6 r14 = this.o;
        if (r14 == null) goto L34;
        r14.a(r5);
    L34:
        k6 r15 = this.o;
        if (r15 == null) goto L38;
        r15.b(r4.c);
    L38:
        k6 r16 = this.o;
        if (r16 == null) goto L43;
        r16.d("activity");
    L43:
        if (r4.d == false) goto L48;
        k6 r17 = this.o;
        if (r17 == null) goto L48;
        r17.H0();
    L48:
        WatermarkData r18 = t();
        if (r18 == null) goto L60;
        k6 r19 = this.o;
        if (r19 == null) goto L55;
        r19.a(r18);
    L55:
        l5 r20 = p();
        if (r20 == null) goto L61;
        r20.a("InterstitialUnifiedAdManager", "setting up watermark");
        return;
    L61:
        return;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b() {
        s().post(new d0(this));
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.e("InterstitialUnifiedAdManager", "AdManager state - CREATED");
    L6:
        a((byte) 0);
        a(null);
        k6 r1 = this.o;
        if (r1 == null) goto L10;
        r1.m();
    L10:
        l5 r2 = p();
        if (r2 == null) goto L15;
        r2.a();
        return;
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull final AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.a("InterstitialUnifiedAdManager", "onAdFetchSuccess");
    L6:
        d(r4);
        if (this.o != null) goto L13;
        l5 r5 = p();
        if (r5 == null) goto L12;
        r5.b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
    L12:
        a(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        a(2190);
        return;
    L13:
        super.b(r4);
        s().post(new a0(this, r4));
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void c(@NotNull AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        l5 r0 = p();
        if (r0 == null) goto L7;
        r0.a("InterstitialUnifiedAdManager", "onAdLoadSucceeded");
    L7:
        if (this.o != null) goto L13;
        l5 r5 = p();
        if (r5 == null) goto L12;
        r5.b("InterstitialUnifiedAdManager", "adUnit is null");
    L12:
        c(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return;
    L13:
        e(r4);
    }

    public final void c(@NotNull PublisherCallbacks r5) {
        Intrinsics.checkNotNullParameter(r5, "callbacks");
        if (l() != null) goto L6;
        b(r5);
    L6:
        if (Intrinsics.c(v(), Boolean.FALSE) == false) goto L17;
        k6 r0 = this.o;
        if (r0 == null) goto L11;
        r0.a(2006);
    L11:
        r5.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
        l5 r6 = p();
        String r1 = "Cannot call load() API after calling load(byte[])";
        if (r6 == null) goto L15;
    L14:
        r6.b("InMobi", r1);
    L15:
        p7.a((byte) 1, "InMobi", r1);
        return;
    L17:
        if (this.p == false) goto L25;
        k6 r2 = this.o;
        if (r2 == null) goto L22;
        r2.a(2004);
    L22:
        r5.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        r6 = p();
        r1 = "Ad show is already called. Please wait for the the ad to be shown.";
        if (r6 != null) goto L14;
    L25:
        a(Boolean.TRUE);
        k6 r3 = this.o;
        if (r3 != null) goto L28;
        return;
    L28:
        if (a("InMobi", String.valueOf(r3.Q()), r5) == false) goto L60;
        k6 r7 = this.o;
        if (r7 != null) goto L33;
    L35:
        boolean r8 = false;
    L36:
        if (r8 == false) goto L61;
        a((byte) 1);
        l5 r9 = p();
        com.inmobi.media.x r4 = null;
        if (r9 == null) goto L45;
        k6 r10 = this.o;
        if (r10 != null) goto L43;
        com.inmobi.media.x r11 = null;
    L44:
        r9.a("InterstitialUnifiedAdManager", Intrinsics.o("Fetching an Interstitial ad for placement id: ", r11));
        goto L45
    L43:
        r11 = r10.Q();
    L45:
        k6 r12 = this.o;
        if (r12 == null) goto L49;
        r4 = r12.Q();
    L49:
        p7.a((byte) 2, "InterstitialUnifiedAdManager", Intrinsics.o("Fetching an Interstitial ad for placement id: ", r4));
        k6 r13 = this.o;
        if (r13 == null) goto L53;
        r13.g(this);
    L53:
        k6 r14 = this.o;
        if (r14 == null) goto L62;
        r14.i0();
        return;
    L62:
        return;
    L61:
        return;
    L33:
        if (r7.e(o()) != true) goto L35;
        r8 = true;
        goto L36
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void d() {
        s().post(new z(this));
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.e("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
    L6:
        a((byte) 6);
        k6 r1 = this.o;
        if (r1 == null) goto L10;
        r1.m();
    L10:
        l5 r2 = p();
        if (r2 == null) goto L15;
        r2.a();
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void g() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        r0.c("InterstitialUnifiedAdManager", "showTimeOut");
    L6:
        a r1 = j();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.V() != 6) goto L11;
    L14:
        r1.a(this);
        return;
    L11:
        if (r1.V() == 7) goto L14;
        a(true, 2159);
    }

    @Override // com.inmobi.ads.controllers.e
    @Nullable
    public a j() {
        return this.o;
    }

    @Override // com.inmobi.ads.controllers.e
    public boolean u() {
        if (this.o == null) goto L5;
        return true;
    L5:
        return false;
    }
}
