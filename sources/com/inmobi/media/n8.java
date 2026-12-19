package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class n8 extends com.inmobi.ads.controllers.a {
    public static final /* synthetic */ int P = 0;

    @Nullable
    public WeakReference<View> M;
    public boolean N;
    public int O;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ n8 a;

        public a(n8 r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.a.H0();
            return Unit.a;
        }
    }

    public static final class b extends Lambda implements Function1<g4, Unit> {
        public final /* synthetic */ n8 a;

        public b(n8 r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(g4 r4) {
            g4 r5 = r4;
            Intrinsics.checkNotNullParameter(r5, "it");
            this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, qd.a(r5));
            return Unit.a;
        }
    }

    public n8(@NotNull Context r3, @NotNull x r4, @Nullable com.inmobi.ads.controllers.a.AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "placement");
        super(r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        Intrinsics.o("Creating new adUnit for adPlacement-ID : ", Long.valueOf(r4.l()));
        a(r3, r4, r5);
    }

    public static final void a(n8 r2, ye r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        l5 r4 = r2.j;
        if (r4 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r4.c("n8", "start tracking for impression");
    L6:
        if (r3 == null) goto L10;
        r3.a(null);
        return;
    }

    public final void F0() {
        super.m();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        l5 r1 = this.j;
        if (r1 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r1.b("n8", Intrinsics.o("SDK encountered unexpected error in destroying native ad unit; ", e.getMessage()));
    L9:
        w5.a.a(new g2(e));
    }

    public final boolean G0() {
        i r0 = r();
        if (r0 == null) goto L18;
        Object r1 = r0.getDataModel();
        if ((r1 instanceof u8) == false) goto L7;
        u8 r2 = (u8) r1;
    L8:
        if (r2 == null) goto L19;
        u8.b r3 = r2.q;
        if (r3 == null) goto L20;
        u8.b.a r4 = r3.b;
        if (r4 != null) goto L17;
        return false;
    L17:
        return r4.g;
    L20:
        return false;
    L19:
        return false;
    L7:
        r2 = null;
        goto L8
    L18:
        return false;
    }

    public final void H0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.c("n8", "renderAdPostInternetCheck");
    L6:
        o0();
    L16:
        e = move-exception;
        l5 r3 = this.j;
        if (r3 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r3.a("n8", "Exception while loading ad.", e);
    L21:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2134);
        return;
    L8:
        if (s0() == false) goto L14;
        l5 r1 = this.j;     // Catch: IllegalStateException -> L16
        if (r1 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");     // Catch: IllegalStateException -> L16
        r1.b("n8", "render ad is blocked");     // Catch: IllegalStateException -> L16
        return;
    L24:
        return;
    L14:
        p0 r2 = z();     // Catch: IllegalStateException -> L16
        r2.getClass();     // Catch: IllegalStateException -> L16
        r2.g = SystemClock.elapsedRealtime();     // Catch: IllegalStateException -> L16
        j0();     // Catch: IllegalStateException -> L16
    }

    @Override // com.inmobi.ads.controllers.a
    public byte R() {
        return 0;
    }

    @Nullable
    public final View a(@Nullable View r9, @NotNull ViewGroup r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "parent");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "getAdView");
    L6:
        boolean r4 = false;
        View r5 = null;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) goto L9;
        l5 r12 = this.j;
        if (r12 == null) goto L63;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r12.b("n8", "getPrimaryView called on background thread");
    L63:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, 2150);
        return null;
    L9:
        if (s4.a.a() == true) goto L16;
        F0();
        l5 r13 = this.j;
        if (r13 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r13.b("n8", "dropping because of GDPR");
    L14:
        return null;
    L16:
        if (b0() == false) goto L24;
        l5 r14 = this.j;
        if (r14 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r14.c("n8", "Ad has expired.");
    L21:
        F0();
        return null;
    L24:
        if (V() != 4) goto L26;
        r4 = true;
    L26:
        if (r4 == false) goto L28;
    L44:
        i8 r1 = O();
        if (r1 == null) goto L58;
        boolean r2 = this.N;
        l5 r3 = r1.j;
        if (r3 == null) goto L50;
        String r6 = r1.l;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r3.a(r6, Intrinsics.o("showOnLockScreen - ", Boolean.valueOf(r2)));
    L50:
        r1.C = r2;
        r1.A = r11;
        final ye r15 = r1.getViewableAd();
        if (r15 == null) goto L54;
        r5 = r15.a(r9, r10, true);
    L54:
        this.M = new WeakReference(r5);
        Handler r16 = L();
        if (r16 == null) goto L58;
        r16.post(new wi(this, r15));
    L58:
        return r5;
    L28:
        if (V() == 6) goto L44;
        l5 r17 = this.j;
        if (r17 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r17.b("n8", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
    L33:
        p7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
        l5 r18 = this.j;
        if (r18 == null) goto L37;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r18.b("n8", "Ad Load is not complete");
    L37:
        WeakReference<View> r19 = this.M;
        if (r19 == null) goto L43;
        View r20 = r19.get();
        if (r20 == null) goto L43;
        View r110 = new View(vc.d());
        r110.setLayoutParams(r20.getLayoutParams());
        return r110;
    L43:
        return null;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    public void a(int r1, @NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    @Override // com.inmobi.ads.controllers.a
    public void a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super.a(r2);
        b(r2);
    }

    @Override // com.inmobi.ads.controllers.a
    public void a(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r7) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "handleAdScreenDismissed");
    L7:
        if (V() != 6) goto L16;
        int r1 = this.O;
        if (r1 <= 0) goto L11;
        this.O = r1 - 1;
        goto L16
    L11:
        l5 r2 = this.j;
        if (r2 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r2.e("n8", "AdUnit " + this + " state - READY");
    L15:
        d((byte) 4);
    L16:
        l5 r3 = this.j;
        if (r3 == null) goto L21;
        r3.c("InMobi", Intrinsics.o("Successfully dismissed fullscreen for placement id: ", Q()));
    L21:
        if (this.O == 0) goto L23;
        return;
    L23:
        if (V() != 4) goto L40;
        if (r7 == null) goto L30;
        l5 r4 = this.j;
        if (r4 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r4.c("n8", "callback - onAdDismissed");
    L29:
        r7.b();
    L34:
        l5 r8 = this.j;
        if (r8 == null) goto L41;
        r8.a();
        return;
    L41:
        return;
    L30:
        l5 r9 = this.j;
        if (r9 == null) goto L34;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r9.b("n8", "Listener was garbage collected. Unable to give callback");
        goto L34
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.te
    @UiThread
    public void a(@NotNull e r5, boolean r6, short r7) {
        Intrinsics.checkNotNullParameter(r5, "ad");
        l5 r0 = this.j;
        if (r0 == null) goto L58;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "onVastProcessCompleted");
    L58:
        if (r6 == true) goto L59;
        l5 r8 = this.j;
        if (r8 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r8.b("n8", Intrinsics.o("VAST processing failed - ", Short.valueOf(r7)));
    L12:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, r7);
        return;
    L59:
        super.a(r5, r6, r7);     // Catch: Exception -> L15 IllegalStateException -> L17
    L22:
        e r9 = t();     // Catch: Exception -> L15
        if (r9 != null) goto L31;
        l5 r10 = this.j;     // Catch: Exception -> L15
        if (r10 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");     // Catch: Exception -> L15
        r10.b("n8", "current ad is null. failing");     // Catch: Exception -> L15
    L28:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 55);     // Catch: Exception -> L15
        return;
    L31:
        if (Y() == 0) goto L33;
        l5 r11 = this.j;     // Catch: Exception -> L15
        if (r11 == null) goto L43;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");     // Catch: Exception -> L15
        r11.a("n8", "start OMID session for current AD");     // Catch: Exception -> L15
    L43:
        a(r9);     // Catch: Exception -> L15
    L45:
        if (r9.G() == false) goto L62;
        b(true);     // Catch: Exception -> L15
        l5 r12 = this.j;     // Catch: Exception -> L15
        if (r12 == null) goto L50;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");     // Catch: Exception -> L15
        r12.a("n8", "handleInterActive");     // Catch: Exception -> L15
    L50:
        a0();     // Catch: Exception -> L15
        return;
    L62:
        return;
    L33:
        if (r9.G() == true) goto L45;
        l5 r13 = this.j;     // Catch: Exception -> L15
        if (r13 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");     // Catch: Exception -> L15
        r13.a("n8", "start OMID session for HTML ad");     // Catch: Exception -> L15
    L38:
        a(true, null);     // Catch: Exception -> L15
        goto L45
    L17:
        e = move-exception;
        l5 r14 = this.j;     // Catch: Exception -> L15
        if (r14 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");     // Catch: Exception -> L15
        r14.b("n8", Intrinsics.o("Exception while onVastProcessCompleted : ", e.getMessage()));     // Catch: Exception -> L15
    L15:
        e = move-exception;
        l5 r15 = this.j;
        if (r15 == null) goto L56;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r15.a("n8", "Exception while loading ad.", e);
    L56:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 13);
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void a(@NotNull m0 r5) {
        Intrinsics.checkNotNullParameter(r5, "adSet");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "handleAdFetchSuccessful");
    L7:
        if (V() != 1) goto L10;
        e(r5);
    L10:
        if (Intrinsics.c("html", M()) == false) goto L12;
    L17:
        a(Q(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 57);
        l5 r6 = this.j;
        if (r6 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r6.b("n8", "invalid markup. fetch failed");
        return;
    L23:
        return;
    L12:
        if (Intrinsics.c("htmlUrl", M()) == true) goto L17;
        if (Intrinsics.c("unknown", M()) == true) goto L17;
        super.a(r5);
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void a(@NotNull x r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "placement");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "handleAssetAvailabilityChanged");
    L6:
        super.a(r5, r6);
        if (r6 == true) goto L23;
        if (Intrinsics.c(Q(), r5) == true) goto L11;
        return;
    L11:
        if (2 != V()) goto L13;
    L14:
        d((byte) 0);
        l5 r7 = this.j;
        if (r7 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r7.e("n8", "AdUnit " + this + " state - CREATED");
    L18:
        com.inmobi.ads.controllers.a.AbstractC0556a r8 = y();
        if (r8 == null) goto L43;
        r8.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
        return;
    L43:
        return;
    L13:
        if (4 == V()) goto L14;
        return;
    L23:
        if (Intrinsics.c(Q(), r5) == true) goto L25;
        return;
    L25:
        if (2 == V()) goto L27;
        return;
    L27:
        if (y() != null) goto L29;
        return;
    L29:
        if (A() != null) goto L31;
        return;
    L31:
        if (f0() == false) goto L33;
        c(true);
        l();
        return;
    L33:
        v0();
    }

    @Override // com.inmobi.ads.controllers.a
    public void a(boolean r5, @NotNull InMobiAdRequestStatus r6) {
        Intrinsics.checkNotNullParameter(r6, "status");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "onDidParseAfterFetch");
    L6:
        super.a(r5, r6);
        if (V() != 2) goto L16;
        com.inmobi.ads.controllers.a.AbstractC0556a r7 = y();
        if (r7 == null) goto L22;
        l5 r8 = this.j;
        if (r8 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r8.c("n8", "callback - onFetchSuccess");
    L15:
        e(r7);
        return;
    L22:
        return;
    L16:
        l5 r9 = this.j;
        if (r9 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r9.b("n8", "invalid state - ignore parse callback");
        return;
    }

    @VisibleForTesting
    public final void b(@Nullable Context r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "setContainerContext");
    L6:
        i r1 = r();
        if ((r1 instanceof i8) == false) goto L10;
        i8 r2 = (i8) r1;
        r2.getClass();
        r2.w = new WeakReference(r4);
        vc.a(r4, r2);
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    public void b(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r7) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "handleAdScreenDisplayed");
    L7:
        if (V() != 4) goto L14;
        l5 r1 = this.j;
        if (r1 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r1.e("n8", "AdUnit " + this + " state change - RENDERED");
    L12:
        d((byte) 6);
    L16:
        l5 r2 = this.j;
        if (r2 == null) goto L21;
        r2.c("InMobi", Intrinsics.o("Successfully displayed fullscreen for placement id: ", Q()));
    L21:
        if (this.O != 0) goto L33;
        if (r7 == null) goto L28;
        l5 r3 = this.j;
        if (r3 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r3.c("n8", "callback - onAdDisplayed");
    L27:
        d(r7);
        return;
    L28:
        l5 r8 = this.j;
        if (r8 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r8.b("n8", "listener is null. cannot give AdDisplayed callback");
        return;
    L35:
        return;
    L33:
        return;
    L14:
        if (V() != 6) goto L16;
        this.O++;
        goto L16
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    public void f() {
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void i0() {
        if (e0() == false) goto L9;
        l5 r0 = this.j;
        if (r0 == null) goto L59;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.b("n8", "Ad unit is already destroyed! Returning ...");
        return;
    L59:
        return;
    L9:
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        boolean r4 = true;
        if (l0() == false) goto L19;
        l5 r3 = this.j;
        if (r3 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r3.b("n8", "Some of the dependency libraries for InMobiNative not found");
    L15:
        if (r1 == null) goto L55;
        r1.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
    L55:
        r4 = false;
    L56:
        if (r4 == false) goto L60;
        super.i0();
        return;
    L60:
        return;
    L19:
        if (1 != V()) goto L21;
    L51:
        l5 r2 = this.j;
        if (r2 == null) goto L55;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r2.b("n8", "An ad load is already in progress");
        goto L55
    L21:
        if (2 == V()) goto L51;
        l5 r5 = this.j;
        if (r5 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r5.c("n8", Intrinsics.o("Fetching a Native ad for placement id: ", Q()));
    L28:
        if (4 == V()) goto L30;
    L50:
        k0();
        goto L56
    L30:
        if (b0() == true) goto L45;
        l5 r6 = this.j;
        if (r6 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r6.c("n8", "An ad is ready with the ad unit. Signaling ad load success ...");
    L35:
        if (r1 == null) goto L55;
        b(A());
        l5 r7 = this.j;
        if (r7 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r7.c("n8", "callback - onFetchSuccess");
    L40:
        l5 r8 = this.j;
        if (r8 == null) goto L44;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r8.c("n8", "callback - onLoadSuccess");
    L44:
        e(r1);
        f(r1);
        goto L55
    L45:
        l5 r9 = this.j;
        if (r9 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r9.b("n8", "ad is expired - destroy");
    L49:
        F0();
        goto L50
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void n0() {
        if (t0() == false) goto L9;
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.c("n8", "renderAd without internet check");
    L8:
        H0();
        return;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r1.c("n8", "renderAd");
    L13:
        a(new a(this), new b(this));
    }

    @Override // com.inmobi.ads.controllers.a
    @NotNull
    public HashMap<String, String> v() {
        HashMap<String, String> r0 = new HashMap();
        r0.put("a-parentViewWidth", String.valueOf(w3.a.d().a));
        r0.put("a-productVersion", "NS-1.0.0-20160411");
        r0.put("trackerType", "url_ping");
        return r0;
    }

    @Override // com.inmobi.ads.controllers.a
    public void v0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.a("n8", "signalSuccess");
    L6:
        D().a(hashCode(), new f9(this));
    }

    @Override // com.inmobi.ads.controllers.a
    @NotNull
    public String x() {
        return "native";
    }
}
