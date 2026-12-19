package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class q9 extends com.inmobi.ads.controllers.e {

    @NotNull
    private final String o;
    private final String p;

    @Nullable
    private n8 q;

    public q9(@NotNull PublisherCallbacks r2) {
        Intrinsics.checkNotNullParameter(r2, "callbacks");
        this.o = "InMobi";
        this.p = q9.class.getSimpleName();
        b(r2);
    }

    public static /* synthetic */ void A(q9 r0, boolean r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void B(q9 r0, AdMetaInfo r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void C(q9 r0) {
        c(r0);
    }

    public static /* synthetic */ void D(q9 r0) {
        a(r0);
    }

    private static final void a(q9 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onAdImpressed");
    L6:
        PublisherCallbacks r4 = r3.l();
        if (r4 == null) goto L11;
        r4.onAdImpressed();
        return;
    }

    private static final void a(q9 r3, AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$info");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onAdFetchSuccessful");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onAdFetchSuccessful(r4);
        return;
    }

    public static /* synthetic */ void a(q9 r0, kb r1, Context r2, boolean r3, String r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = true;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = "native";
    L8:
        r0.a(r1, r2, r3, r4);
    }

    private static final void a(q9 r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        l5 r0 = r4.p();
        if (r0 == null) goto L6;
        String r1 = r4.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("callback -onAudioStateChanged - ", Boolean.valueOf(r5)));
    L6:
        PublisherCallbacks r6 = r4.l();
        if (r6 == null) goto L11;
        r6.onAudioStateChanged(r5);
        return;
    }

    private static final void b(q9 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onVideoCompleted");
    L6:
        PublisherCallbacks r4 = r3.l();
        if (r4 == null) goto L11;
        r4.onVideoCompleted();
        return;
    }

    private static final void b(q9 r3, AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$info");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onAdLoadSucceeded");
    L6:
        PublisherCallbacks r5 = r3.l();
        if (r5 == null) goto L11;
        r5.onAdLoadSucceeded(r4);
        return;
    }

    private static final void c(q9 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.p();
        if (r0 == null) goto L6;
        String r1 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "callback - onVideoSkipped");
    L6:
        PublisherCallbacks r4 = r3.l();
        if (r4 == null) goto L11;
        r4.onVideoSkipped();
        return;
    }

    public static /* synthetic */ void y(q9 r0, AdMetaInfo r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void z(q9 r0) {
        b(r0);
    }

    @Nullable
    public final String A() {
        n8 r0 = this.q;
        if (r0 == null) goto L22;
        i r1 = r0.r();
        if (r1 == null) goto L21;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L23;
        u8.b r4 = r3.q;
        if (r4 == null) goto L24;
        u8.b.a r5 = r4.b;
        if (r5 != null) goto L20;
        return null;
    L20:
        return r5.b;
    L24:
        return null;
    L23:
        return null;
    L10:
        r3 = null;
        goto L11
    L21:
        return null;
    L22:
        return null;
    }

    @Nullable
    public final String B() {
        n8 r0 = this.q;
        if (r0 == null) goto L22;
        i r1 = r0.r();
        if (r1 == null) goto L21;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L23;
        u8.b r4 = r3.q;
        if (r4 == null) goto L24;
        u8.b.a r5 = r4.b;
        if (r5 != null) goto L20;
        return null;
    L20:
        return r5.c;
    L24:
        return null;
    L23:
        return null;
    L10:
        r3 = null;
        goto L11
    L21:
        return null;
    L22:
        return null;
    }

    @Nullable
    public final String C() {
        n8 r0 = this.q;
        if (r0 == null) goto L22;
        i r1 = r0.r();
        if (r1 == null) goto L21;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L23;
        u8.b r4 = r3.q;
        if (r4 == null) goto L24;
        u8.b.a r5 = r4.b;
        if (r5 != null) goto L20;
        return null;
    L20:
        return r5.f;
    L24:
        return null;
    L23:
        return null;
    L10:
        r3 = null;
        goto L11
    L21:
        return null;
    L22:
        return null;
    }

    public final float D() {
        n8 r0 = this.q;
        if (r0 == null) goto L20;
        i r1 = r0.r();
        if (r1 == null) goto L20;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L20;
        u8.b r4 = r3.q;
        if (r4 == null) goto L20;
        u8.b.a r5 = r4.b;
        if (r5 == null) goto L20;
        return r5.e;
    L10:
        r3 = null;
    L20:
        return 0.0f;
    }

    @Nullable
    public final String E() {
        n8 r0 = this.q;
        if (r0 == null) goto L22;
        i r1 = r0.r();
        if (r1 == null) goto L21;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L23;
        u8.b r4 = r3.q;
        if (r4 == null) goto L24;
        u8.b.a r5 = r4.b;
        if (r5 != null) goto L20;
        return null;
    L20:
        return r5.a;
    L24:
        return null;
    L23:
        return null;
    L10:
        r3 = null;
        goto L11
    L21:
        return null;
    L22:
        return null;
    }

    @Nullable
    public final JSONObject F() {
        n8 r0 = this.q;
        if (r0 == null) goto L19;
        i r1 = r0.r();
        if (r1 == null) goto L18;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L20;
        u8.b r4 = r3.q;
        if (r4 != null) goto L17;
        return null;
    L17:
        return r4.a;
    L20:
        return null;
    L10:
        r3 = null;
        goto L11
    L18:
        return null;
    L19:
        return null;
    }

    public final boolean G() {
        n8 r0 = this.q;
        if (r0 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0.V() != 4) goto L8;
        return true;
    }

    public final boolean H() {
        n8 r0 = this.q;
        if (r0 != null) goto L6;
        return false;
    L6:
        return r0.G0();
    }

    @Nullable
    public final Boolean I() {
        n8 r0 = this.q;
        if (r0 != null) goto L6;
        return null;
    L6:
        return Boolean.valueOf(r0.r() instanceof s9);
    }

    @UiThread
    public final void J() {
        if (Intrinsics.c(v(), Boolean.FALSE) == false) goto L9;
        l5 r0 = p();
        if (r0 == null) goto L30;
        r0.b(this.o, "Cannot call load() API after calling load(byte[])");
        return;
    L30:
        return;
    L9:
        a(Boolean.TRUE);
        n8 r1 = this.q;
        if (r1 != null) goto L12;
        return;
    L12:
        if (a(this.o, String.valueOf(r1.Q()), l()) == false) goto L32;
        n8 r2 = this.q;
        if (r2 != null) goto L17;
    L19:
        boolean r3 = false;
    L20:
        if (r3 == false) goto L33;
        l5 r4 = p();
        if (r4 == null) goto L25;
        String r5 = this.p;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.c(r5, "internal load timer started");
    L25:
        a((byte) 1);
        n8 r6 = this.q;
        if (r6 == null) goto L34;
        r6.i0();
        return;
    L34:
        return;
    L33:
        return;
    L17:
        if (r2.e((byte) 1) != true) goto L19;
        r3 = true;
        goto L20
    }

    public final void K() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "pause called");
    L6:
        n8 r1 = this.q;
        if (r1 == null) goto L27;
        l5 r3 = r1.j;
        if (r3 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r3.a("n8", "onPause");
    L14:
        if (r1.V() == 4) goto L16;
        return;
    L16:
        if ((r1.A() instanceof Activity) == true) goto L26;
        i r4 = r1.r();
        if ((r4 instanceof i8) == false) goto L20;
        i8 r5 = (i8) r4;
    L21:
        if (r5 == null) goto L28;
        r5.p();
        return;
    L28:
        return;
    L20:
        r5 = null;
        goto L21
    L26:
        return;
    }

    public final void L() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r0.a(r3, "reportAdClickAndOpenLandingPage");
    L6:
        n8 r1 = this.q;
        if (r1 == null) goto L42;
        l5 r4 = r1.j;
        if (r4 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r4.a("n8", "reportAdClickAndOpenLandingPage");
    L13:
        i r2 = r1.r();
        if (r2 != null) goto L16;
        l5 r5 = r1.j;
        if (r5 == null) goto L43;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r5.b("n8", "container is null. ignoring");
        return;
    L43:
        return;
    L16:
        if ((r2 instanceof i8) == false) goto L18;
        i8 r6 = (i8) r2;
    L19:
        if (r6 != null) goto L21;
        u8 r7 = null;
    L23:
        if ((r7 instanceof u8) == false) goto L39;
        u8.b r8 = r7.q;
        if (r8 != null) goto L27;
        o8 r9 = null;
    L28:
        if (r9 == null) goto L40;
        l5 r10 = r1.j;
        if (r10 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r10.c("n8", "reporting ad click and opening landing page");
    L33:
        r6.a(null, r9);
        r6.a(r9, true);
        return;
    L40:
        return;
    L27:
        r9 = r8.c;
        goto L28
    L39:
        return;
    L21:
        r7 = r6.b;
        goto L23
    L18:
        r6 = null;
        goto L19
    }

    public final void M() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "resume called");
    L6:
        n8 r1 = this.q;
        if (r1 == null) goto L27;
        l5 r3 = r1.j;
        if (r3 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r3.a("n8", "onResume");
    L14:
        if (r1.V() == 4) goto L16;
        return;
    L16:
        if ((r1.A() instanceof Activity) == true) goto L26;
        i r4 = r1.r();
        if ((r4 instanceof i8) == false) goto L20;
        i8 r5 = (i8) r4;
    L21:
        if (r5 == null) goto L28;
        r5.q();
        return;
    L28:
        return;
    L20:
        r5 = null;
        goto L21
    L26:
        return;
    }

    public final void N() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r0.a(r3, "takeAction");
    L6:
        n8 r1 = this.q;
        if (r1 == null) goto L22;
        i8 r2 = r1.O();
        if (r2 == null) goto L31;
        l5 r4 = r2.j;
        if (r4 == null) goto L15;
        String r5 = r2.l;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, "takeAction");
    L15:
        o8 r6 = r2.D;
        String r7 = r2.E;
        Intent r8 = r2.F;
        Context r9 = r2.w.get();
        if (r6 == null) goto L19;
        if (r7 == null) goto L19;
        r2.a(r6, r6.h, r7);
        return;
    L19:
        if (r8 == null) goto L28;
        if (r9 == null) goto L29;
        vc.a.a(r9, r8);
        return;
    L29:
        return;
    L28:
        return;
    L31:
        return;
    L22:
        l5 r10 = p();
        if (r10 == null) goto L32;
        String r11 = this.p;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.b(r11, "InMobiNative is not initialized. Ignoring takeAction");
        return;
    }

    public final void a(@NotNull kb r9, @NotNull Context r10) {
        Intrinsics.checkNotNullParameter(r9, "pubSettings");
        Intrinsics.checkNotNullParameter(r10, "context");
        if (this.q != null) goto L5;
        a(this, r9, r10, false, null, 8, null);
    L5:
        l5 r11 = p();
        if (r11 == null) goto L9;
        String r12 = this.p;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.a(r12, "showOnLockScreen");
    L9:
        n8 r13 = this.q;
        if (r13 == null) goto L14;
        r13.N = true;
        return;
    }

    public final void a(@NotNull kb r7, @NotNull Context r8, boolean r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r7, "pubSettings");
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r10, "logType");
        n8 r1 = this.q;
        String r2 = "activity";
        if (r1 != null) goto L9;
        x.a r3 = new x.a("native").a(r7.a);
        Intrinsics.checkNotNullParameter(r8, "context");
        if ((r8 instanceof Activity) == true) goto L8;
        r2 = "others";
    L8:
        this.q = new n8(r8, r3.d(r2).c(r7.b).a(r7.c).a(r7.d).e(r7.e).b(r7.f).a(), this);
    L17:
        if (r9 == false) goto L19;
        x();
    L19:
        String r11 = r7.e;
        if (r11 == null) goto L38;
        l5 r0 = p();
        if (r0 == null) goto L26;
        r0.a();
    L26:
        sb r4 = sb.a;
        a(r4.a(r10, r11, false));
        l5 r12 = p();
        if (r12 == null) goto L33;
        n8 r13 = this.q;
        if (r13 == null) goto L33;
        r13.a(r12);
    L33:
        l5 r14 = p();
        if (r14 == null) goto L37;
        String r15 = this.p;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r14.c(r15, "adding mNativeAdUnit to referenceTracker");
    L37:
        n8 r16 = this.q;
        Intrinsics.e(r16);
        r4.a(r16, p());
    L38:
        l5 r17 = p();
        if (r17 == null) goto L42;
        String r18 = this.p;
        Intrinsics.checkNotNullExpressionValue(r18, "TAG");
        r17.c(r18, "load called");
    L42:
        n8 r19 = this.q;
        if (r19 == null) goto L47;
        r19.b(r7.c);
        return;
    L47:
        return;
    L9:
        r1.a(r8);
        n8 r5 = this.q;
        if (r5 == null) goto L17;
        Intrinsics.checkNotNullParameter(r8, "context");
        if ((r8 instanceof Activity) == true) goto L16;
        r2 = "others";
    L16:
        r5.d(r2);
        goto L17
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void a(final boolean r3) {
        s().post(new nj(this, r3));
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void b(@NotNull final AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "onAdFetchSuccess");
    L6:
        d(r5);
        InMobiAdRequestStatus r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        n8 r3 = this.q;
        if (r3 != null) goto L15;
        l5 r6 = p();
        if (r6 == null) goto L13;
        String r4 = this.p;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        String r7 = "adunit is null. load failed.";
    L12:
        r6.b(r4, r7);
    L13:
        a(null, r1);
        return;
    L15:
        if (r3.t() != null) goto L20;
        r6 = p();
        if (r6 == null) goto L13;
        r4 = this.p;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r7 = "adObject is null. load failed";
        goto L12
    L20:
        super.b(r5);
        s().post(new lj(this, r5));
        if (G() == true) goto L43;
        l5 r8 = p();
        if (r8 == null) goto L26;
        String r9 = this.p;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.c(r9, "ad is ready. start ad render");
    L26:
        n8 r10 = this.q;
        if (r10 != null) goto L30;
        return;
    L30:
        if (r10.t0() == false) goto L36;
        l5 r11 = r10.j;
        if (r11 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r11.c("n8", "renderAd without internet check");
    L35:
        r10.H0();
        return;
    L36:
        l5 r12 = r10.j;
        if (r12 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r12.c("n8", "renderAd");
    L40:
        r10.a(new n8.a(r10), new n8.b(r10));
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void c() {
        s().post(new mj(this));
    }

    @Override // com.inmobi.ads.controllers.e, com.inmobi.ads.controllers.a.AbstractC0556a
    public void c(@NotNull final AdMetaInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.b(r2, "onAdLoadSucceeded");
    L6:
        super.c(r5);
        a((byte) 2);
        l5 r1 = p();
        if (r1 == null) goto L10;
        String r3 = this.p;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.e(r3, "AdManager state - LOADED");
    L10:
        s().post(new oj(this, r5));
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void d() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.b(r1, "onAdShowFailed");
    L6:
        l5 r2 = p();
        if (r2 == null) goto L11;
        r2.a();
        return;
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void f() {
        s().post(new jj(this));
    }

    @Override // com.inmobi.ads.controllers.a.AbstractC0556a
    public void i() {
        s().post(new kj(this));
    }

    @Override // com.inmobi.ads.controllers.e
    @Nullable
    public com.inmobi.ads.controllers.a j() {
        return this.q;
    }

    @Override // com.inmobi.ads.controllers.e
    public boolean u() {
        if (this.q == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void y() {
        l5 r0 = p();
        if (r0 == null) goto L6;
        String r1 = this.p;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "destroy called");
    L6:
        n8 r2 = this.q;
        if (r2 == null) goto L10;
        r2.F0();
    L10:
        this.q = null;
        l5 r3 = p();
        if (r3 == null) goto L15;
        r3.a();
        return;
    }

    @Nullable
    public final String z() {
        n8 r0 = this.q;
        if (r0 == null) goto L22;
        i r1 = r0.r();
        if (r1 == null) goto L21;
        Object r2 = r1.getDataModel();
        if ((r2 instanceof u8) == false) goto L10;
        u8 r3 = (u8) r2;
    L11:
        if (r3 == null) goto L23;
        u8.b r4 = r3.q;
        if (r4 == null) goto L24;
        u8.b.a r5 = r4.b;
        if (r5 != null) goto L20;
        return null;
    L20:
        return r5.d;
    L24:
        return null;
    L23:
        return null;
    L10:
        r3 = null;
        goto L11
    L21:
        return null;
    L22:
        return null;
    }
}
