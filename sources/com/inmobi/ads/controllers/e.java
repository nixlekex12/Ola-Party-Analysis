package com.inmobi.ads.controllers;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CallSuper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.media.l5;
import com.inmobi.media.od;
import com.inmobi.media.p7;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends com.inmobi.ads.controllers.a.AbstractC0556a {

    @NotNull
    public static final a h = null;
    private byte a;

    @Nullable
    private Boolean b;

    @Nullable
    private PublisherCallbacks c;

    @NotNull
    private final Handler d;

    @Nullable
    private AdMetaInfo e;

    @Nullable
    private l5 f;

    @Nullable
    private WatermarkData g;

    public static final class a {
        public a() {
        }
    }

    static {
        h = new a();
    }

    public e() {
        this.d = new Handler(Looper.getMainLooper());
    }

    private static final void a(com.inmobi.ads.controllers.a r2, e r3, InMobiAdRequestStatus r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$status");
        if (r2 == null) goto L6;
        r2.c((byte) 1);
    L6:
        l5 r5 = r3.p();
        if (r5 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r5.c("e", "callback - onAdLoadFailed");
    L10:
        PublisherCallbacks r6 = r3.l();
        if (r6 == null) goto L14;
        r6.onAdLoadFailed(r4);
    L14:
        l5 r7 = r3.p();
        if (r7 == null) goto L19;
        r7.a();
        return;
    }

    private static final void a(e r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        l5 r0 = r4.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onAdDismissed");
    L6:
        PublisherCallbacks r1 = r4.l();
        if (r1 != null) goto L9;
        Unit r2 = null;
    L10:
        if (r2 != null) goto L16;
        l5 r5 = r4.p();
        if (r5 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r5.b("e", "callback is null");
        return;
    L17:
        return;
    L16:
        return;
    L9:
        r1.onAdDismissed();
        r2 = Unit.a;
        goto L10
    }

    private static final void a(e r3, AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$info");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onAdDisplayed");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onAdDisplayed(r4);
        return;
    }

    private static final void a(e r3, InMobiAdRequestStatus r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$status");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onAdFetchFailed");
    L6:
        PublisherCallbacks r1 = r3.l();
        if (r1 == null) goto L10;
        r1.onAdFetchFailed(r4);
    L10:
        l5 r5 = r3.p();
        if (r5 == null) goto L15;
        r5.a();
        return;
    }

    private static final void a(e r4, com.inmobi.ads.banner.a r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$audioStatusInternal");
        l5 r0 = r4.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", Intrinsics.o("callback - onAudioStatusChanged - ", Integer.valueOf(r5.a)));
    L6:
        PublisherCallbacks r6 = r4.l();
        if (r6 == null) goto L11;
        r6.onAudioStatusChanged(r5);
        return;
    }

    private static final void a(e r3, od r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.l() != null) goto L11;
        l5 r5 = r3.p();
        if (r5 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r5.b("e", "callback is null");
    L8:
        if (r4 == null) goto L21;
        r4.c();
        return;
    L21:
        return;
    L11:
        l5 r0 = r3.p();
        if (r0 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onAdImpression");
    L15:
        PublisherCallbacks r6 = r3.l();
        if (r6 == null) goto L22;
        r6.onAdImpression(r4);
        return;
    }

    private static final void a(e r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$log");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onImraidLog");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onImraidLog(r4);
        return;
    }

    private static final void a(e r3, Map r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$params");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onAdClicked");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onAdClicked(r4);
        return;
    }

    private static final void a(e r3, byte[] r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$request");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onRequestPayloadCreated");
    L6:
        PublisherCallbacks r1 = r3.l();
        if (r1 == null) goto L10;
        r1.onRequestPayloadCreated(r4);
    L10:
        l5 r5 = r3.p();
        if (r5 == null) goto L15;
        r5.a();
        return;
    }

    private static final void b(e r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onAdWillShow");
    L6:
        PublisherCallbacks r4 = r3.l();
        if (r4 == null) goto L11;
        r4.onAdWillDisplay();
        return;
    }

    private static final void b(e r3, InMobiAdRequestStatus r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$reason");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onRequestPayloadCreationFailed");
    L6:
        PublisherCallbacks r1 = r3.l();
        if (r1 == null) goto L10;
        r1.onRequestPayloadCreationFailed(r4);
    L10:
        l5 r5 = r3.p();
        if (r5 == null) goto L15;
        r5.a();
        return;
    }

    private static final void b(e r3, Map r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$rewards");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onRewardsUnlocked");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onRewardsUnlocked(r4);
        return;
    }

    private static final void c(e r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", "callback - onUserLeftApplication");
    L6:
        PublisherCallbacks r4 = r3.l();
        if (r4 == null) goto L11;
        r4.onUserLeftApplication();
        return;
    }

    public static /* synthetic */ void j(e r0, InMobiAdRequestStatus r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void k(e r0, String r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void l(e r0, com.inmobi.ads.banner.a r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void m(e r0, AdMetaInfo r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void n(e r0) {
        b(r0);
    }

    public static /* synthetic */ void o(e r0, byte[] r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void p(e r0, InMobiAdRequestStatus r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void q(e r0, Map r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void r(e r0, Map r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void s(e r0) {
        c(r0);
    }

    public static /* synthetic */ void t(e r0) {
        a(r0);
    }

    public static /* synthetic */ void u(e r0, od r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void v(com.inmobi.ads.controllers.a r0, e r1, InMobiAdRequestStatus r2) {
        a(r0, r1, r2);
    }

    public final void a(byte r1) {
        this.a = r1;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    @CallSuper
    public void a(@NotNull final AdMetaInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        l5 r0 = this.f;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdDisplayed ", this));
    L7:
        if (this.a == 5) goto L14;
        this.e = r6;
        this.d.post(new l0(this, r6));
        l5 r7 = this.f;
        if (r7 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r7.e("e", "AdManager state - DISPLAYED");
    L12:
        this.a = 5;
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull final InMobiAdRequestStatus r4) {
        Intrinsics.checkNotNullParameter(r4, "status");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdFetchFailed ", this));
    L6:
        this.a = 3;
        this.d.post(new p0(this, r4));
    }

    public void a(@NotNull WatermarkData r5) {
        Intrinsics.checkNotNullParameter(r5, "watermarkData");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("setWatermark - ", r5.getWatermarkBase64EncodedString()));
    L6:
        this.g = r5;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull final com.inmobi.ads.banner.a r3) {
        Intrinsics.checkNotNullParameter(r3, "audioStatusInternal");
        this.d.post(new m0(this, r3));
    }

    public final void a(@NotNull PublisherCallbacks r4) {
        Intrinsics.checkNotNullParameter(r4, "callbacks");
        l5 r0 = this.f;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.c("e", Intrinsics.o("getSignals ", this));
    L7:
        if (j() == null) goto L17;
        com.inmobi.ads.controllers.a r1 = j();
        if (r1 == null) goto L12;
        r1.C0();
    L12:
        this.c = r4;
        com.inmobi.ads.controllers.a r5 = j();
        if (r5 == null) goto L18;
        r5.U();
        return;
    L18:
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@Nullable com.inmobi.ads.controllers.a r4, @NotNull InMobiAdRequestStatus r5) {
        Intrinsics.checkNotNullParameter(r5, "status");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdLoadFailed ", this));
    L6:
        b(r4, r5);
    }

    public final void a(@Nullable l5 r1) {
        this.f = r1;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@Nullable final od r4) {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdImpression ", this));
    L6:
        this.d.post(new n0(this, r4));
    }

    public final void a(@Nullable Boolean r1) {
        this.b = r1;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r3, "log");
        this.d.post(new h0(this, r3));
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull final Map<Object, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "params");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdInteraction ", this));
    L6:
        this.d.post(new e0(this, r4));
    }

    public void a(short r4) {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("submitAdLoadDroppedAtSDK ", this));
    L6:
        com.inmobi.ads.controllers.a r1 = j();
        if (r1 == null) goto L11;
        r1.a(r4);
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(@NotNull final byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "request");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onRequestCreated ", this));
    L6:
        this.d.post(new j0(this, r4));
    }

    public void a(@Nullable byte[] r6, @NotNull PublisherCallbacks r7) {
        Intrinsics.checkNotNullParameter(r7, "callbacks");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("load ", this));
    L6:
        boolean r3 = true;
        if (Intrinsics.c(this.b, Boolean.TRUE) == false) goto L17;
        p7.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
        l5 r8 = this.f;
        if (r8 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r8.c("e", "Cannot call load(byte[]) API after load() API is called");
    L12:
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
        com.inmobi.ads.controllers.a r9 = j();
        if (r9 == null) goto L43;
        r9.a(2140);
        return;
    L43:
        return;
    L17:
        this.b = Boolean.FALSE;
        this.a = 1;
        l5 r1 = this.f;
        if (r1 == null) goto L25;
        com.inmobi.ads.controllers.a r4 = j();
        if (r4 == null) goto L25;
        r4.a(r1);
    L25:
        if (j() == null) goto L44;
        com.inmobi.ads.controllers.a r2 = j();
        if (r2 != null) goto L30;
    L32:
        r3 = false;
    L33:
        if (r3 == false) goto L45;
        l5 r5 = this.f;
        if (r5 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r5.c("e", "load starting. Started INTERNAL_LOAD_TIMER");
    L38:
        this.c = r7;
        com.inmobi.ads.controllers.a r10 = j();
        if (r10 == null) goto L46;
        r10.a(r6);
        return;
    L46:
        return;
    L45:
        return;
    L30:
        if (r2.e((byte) 1) != true) goto L32;
    }

    public final boolean a(@NotNull String r8, @NotNull String r9) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r9, "placementString");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("canRender ", this));
    L6:
        byte r1 = this.a;
        if (r1 != 1) goto L18;
        p7.a((byte) 1, r8, Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", r9));
        l5 r10 = this.f;
        if (r10 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r10.b("e", "adload in progress");
    L12:
        com.inmobi.ads.controllers.a r11 = j();
        if (r11 == null) goto L62;
        short r12 = 2129;
    L16:
        r11.b(r12);
        return false;
    L62:
        return false;
    L18:
        if (r1 != 8) goto L28;
        p7.a((byte) 1, r8, Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", r9));
        l5 r13 = this.f;
        if (r13 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r13.b("e", "ad loading into view is in progress");
    L23:
        r11 = j();
        if (r11 == null) goto L63;
        r12 = 2164;
        goto L16
    L63:
        return false;
    L28:
        if (r1 != 5) goto L43;
        p7.a((byte) 1, r8, Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", r9));
        l5 r14 = this.f;
        if (r14 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r14.b("e", "ad active before renderAd");
    L33:
        com.inmobi.ads.controllers.a r15 = j();
        if (r15 == null) goto L37;
        r15.b(2130);
    L37:
        com.inmobi.ads.controllers.a r16 = j();
        if (r16 == null) goto L41;
        r16.q0();
    L41:
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        return false;
    L43:
        if (r1 != 7) goto L46;
        return true;
    L46:
        l5 r17 = this.f;
        if (r17 == null) goto L50;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r17.b("e", "ad in illegal state");
    L50:
        com.inmobi.ads.controllers.a r18 = j();
        if (r18 == null) goto L54;
        r18.b(2165);
    L54:
        com.inmobi.ads.controllers.a r19 = j();
        if (r19 == null) goto L58;
        r19.q0();
    L58:
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
    }

    @SuppressLint({"SwitchIntDef"})
    public final boolean a(@NotNull String r5, @NotNull String r6, @Nullable PublisherCallbacks r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, "placementString");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a(r5, Intrinsics.o("canProceedToLoad ", this));
    L6:
        PublisherCallbacks r1 = this.c;
        boolean r2 = false;
        if (r1 == null) goto L24;
        if (r7 == null) goto L24;
        if (r1.getType() != r7.getType()) goto L12;
        boolean r8 = true;
    L13:
        if (r8 == true) goto L24;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        p7.a((byte) 1, "e", "preload() and load() cannot be called on the same instance, please use a different instance.");
        l5 r9 = this.f;
        if (r9 == null) goto L18;
        r9.b(r5, "preload() and load() cannot be called on the same instance, please use a different instance.");
    L18:
        com.inmobi.ads.controllers.a r10 = j();
        if (r10 == null) goto L22;
        r10.a(2005);
    L22:
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
        return false;
    L12:
        r8 = false;
    L24:
        byte r11 = this.a;
        if (r11 != 8) goto L35;
        p7.a((byte) 1, r5, Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", r6));
        l5 r12 = this.f;
        if (r12 == null) goto L30;
        r12.b(r5, Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", r6));
    L30:
        com.inmobi.ads.controllers.a r13 = j();
        if (r13 == null) goto L72;
        short r14 = 2002;
    L34:
        r13.a(r14);
        return false;
    L72:
        return false;
    L35:
        if (r11 != 1) goto L45;
        p7.a((byte) 1, r5, Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", r6));
        l5 r15 = this.f;
        if (r15 == null) goto L40;
        r15.b(r5, Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", r6));
    L40:
        r13 = j();
        if (r13 == null) goto L73;
        r14 = 2001;
        goto L34
    L73:
        return false;
    L45:
        if (r11 != 5) goto L54;
        p7.a((byte) 1, r5, Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", r6));
        l5 r3 = this.f;
        if (r3 == null) goto L50;
        r3.b(r5, Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", r6));
    L50:
        b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        com.inmobi.ads.controllers.a r16 = j();
        if (r16 == null) goto L74;
        r16.b(2003);
        return false;
    L74:
        return false;
    L54:
        if (r11 != 0) goto L57;
    L58:
        boolean r17 = true;
    L60:
        if (r17 == false) goto L63;
    L64:
        r2 = true;
    L65:
        if (r2 == true) goto L68;
    L68:
        return true;
    L63:
        if (r11 != 3) goto L65;
    L57:
        if (r11 == 2) goto L58;
        r17 = false;
        goto L60
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void b() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdDismissed ", this));
    L6:
        this.d.post(new k0(this));
        l5 r1 = this.f;
        if (r1 == null) goto L11;
        r1.a();
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        l5 r5 = this.f;
        if (r5 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r5.a("e", Intrinsics.o("onAdFetchSuccess ", this));
    L6:
        l5 r6 = this.f;
        if (r6 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r6.e("e", "AdManager state - FETCHED");
    L10:
        this.a = 7;
        if (w() == false) goto L17;
        com.inmobi.ads.controllers.a r7 = j();
        if (r7 == null) goto L18;
        r7.c((byte) 2);
        return;
    L18:
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull final InMobiAdRequestStatus r4) {
        Intrinsics.checkNotNullParameter(r4, "reason");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onRequestCreationFailed ", this));
    L6:
        this.d.post(new i0(this, r4));
    }

    public final void b(@Nullable WatermarkData r1) {
        this.g = r1;
    }

    public final void b(@Nullable PublisherCallbacks r1) {
        this.c = r1;
    }

    public final void b(@Nullable final com.inmobi.ads.controllers.a r5, @NotNull final InMobiAdRequestStatus r6) {
        Intrinsics.checkNotNullParameter(r6, "status");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onLoadFailure ", this));
    L6:
        l5 r1 = this.f;
        if (r1 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r1.e("e", "AdManager state - LOAD_FAILED");
    L10:
        this.a = 3;
        this.d.post(new o0(r5, this, r6));
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull final Map<Object, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "rewards");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdRewardActionCompleted ", this));
    L6:
        this.d.post(new f0(this, r4));
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void c(@NotNull AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdLoadSucceeded ", this));
    L6:
        this.e = r4;
        com.inmobi.ads.controllers.a r5 = j();
        if (r5 == null) goto L11;
        r5.c((byte) 1);
        return;
    }

    public final void d(@Nullable AdMetaInfo r1) {
        this.e = r1;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void e() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onAdWillShow ", this));
    L6:
        byte r1 = this.a;
        if (r1 != 4) goto L9;
        return;
    L9:
        if (r1 == 5) goto L17;
        this.d.post(new g0(this));
        l5 r2 = this.f;
        if (r2 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r2.e("e", "AdManager state - WILL_DISPLAY");
    L14:
        this.a = 4;
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void h() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("onUserLeftApplication ", this));
    L6:
        this.d.post(new q0(this));
    }

    @Nullable
    public abstract com.inmobi.ads.controllers.a j();

    @NotNull
    public final JSONObject k() {
        AdMetaInfo r0 = this.e;
        if (r0 != null) goto L5;
        JSONObject r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return new JSONObject();
    L5:
        r1 = r0.getBidInfo();
        goto L6
    }

    @Nullable
    public final PublisherCallbacks l() {
        return this.c;
    }

    @NotNull
    public final String m() {
        AdMetaInfo r0 = this.e;
        if (r0 == null) goto L7;
        String r1 = r0.getCreativeID();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return "";
    }

    @Nullable
    public final AdMetaInfo n() {
        return this.e;
    }

    public final byte o() {
        if (w() == false) goto L5;
        return 2;
    L5:
        return 1;
    }

    @Nullable
    public final l5 p() {
        return this.f;
    }

    public final byte q() {
        return this.a;
    }

    @NotNull
    public final Handler s() {
        return this.d;
    }

    @Nullable
    public final WatermarkData t() {
        return this.g;
    }

    public abstract boolean u();

    @Nullable
    public final Boolean v() {
        return this.b;
    }

    public final boolean w() {
        PublisherCallbacks r0 = this.c;
        if (r0 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0.getType() != 1) goto L8;
        return true;
    }

    public void x() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        r0.a("e", Intrinsics.o("submitAdLoadCalled ", this));
    L6:
        com.inmobi.ads.controllers.a r1 = j();
        if (r1 == null) goto L11;
        r1.x0();
        return;
    }
}
