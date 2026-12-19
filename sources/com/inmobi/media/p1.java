package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class p1 extends com.inmobi.ads.controllers.a implements Application.ActivityLifecycleCallbacks {
    public final String M;

    @NotNull
    public final String N;
    public boolean O;
    public int P;

    @NotNull
    public final q1 Q;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ p1 a;

        public a(p1 r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            p1 r0 = this.a;
            l5 r1 = r0.j;
            if (r1 == null) goto L6;
            String r2 = p1.a(r0);
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r1.c(r2, "loadWithRetry success");
        L6:
            p1.b(this.a);
            return Unit.a;
        }
    }

    public static final class b extends Lambda implements Function1<g4, Unit> {
        public final /* synthetic */ p1 a;

        public b(p1 r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(g4 r4) {
            g4 r5 = r4;
            Intrinsics.checkNotNullParameter(r5, "it");
            p1 r0 = this.a;
            l5 r1 = r0.j;
            if (r1 == null) goto L6;
            String r2 = p1.a(r0);
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r1.b(r2, Intrinsics.o("loadWithRetry error - ", r5));
        L6:
            this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, qd.a(r5));
            return Unit.a;
        }
    }

    public p1(@NotNull Context r3, @NotNull x r4, @Nullable com.inmobi.ads.controllers.a.AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "placement");
        super(r3, r4, r5);
        String r0 = p1.class.getSimpleName();
        this.M = r0;
        this.N = "InMobi";
        this.Q = new q1();
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        Intrinsics.o("Creating new adUnit for adPlacement-ID : ", Long.valueOf(r4.l()));
        a(r3, r4, r5);
    }

    public static final /* synthetic */ String a(p1 r0) {
        return r0.M;
    }

    public static final void a(p1 r5, ub r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$renderView");
        int r0 = r5.g.indexOf(r6);
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = r5.y();     // Catch: Exception -> L11
        l5 r2 = r5.j;     // Catch: Exception -> L11
        if (r2 == null) goto L7;
        String r3 = r5.M;     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Exception -> L11
        r2.a(r3, "callback onShowNextPodAd");     // Catch: Exception -> L11
    L7:
        if (r1 == null) goto L15;
        r1.a(r7, r0, r6);     // Catch: Exception -> L11
        return;
    L15:
        return;
    L11:
        r5.b(r0, false);
        r5.f(r0);
    }

    public static final /* synthetic */ void b(p1 r0) {
        r0.K0();
    }

    public static final void c(p1 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l5 r0 = r3.j;
        if (r0 == null) goto L6;
        String r1 = r3.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "start loading html ad");
    L6:
        r3.w0();
    }

    public static final void d(p1 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
    L12:
        e = move-exception;
        l5 r1 = r3.j;
        if (r1 == null) goto L24;
        String r4 = r3.M;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r1.b(r4, Intrinsics.o("BannerAdUnit.onAdScreenDismissed threw unexpected error: ", e.getMessage()));
        return;
    L24:
        return;
    L4:
        if (r3.V() != 7) goto L20;
        int r0 = r3.P - 1;     // Catch: Exception -> L12
        r3.P = r0;     // Catch: Exception -> L12
        if (r0 != 0) goto L21;
        r3.d((byte) 6);     // Catch: Exception -> L12
        com.inmobi.ads.controllers.a.AbstractC0556a r2 = r3.y();     // Catch: Exception -> L12
        if (r2 == null) goto L22;
        r2.b();     // Catch: Exception -> L12
        return;
    L22:
        return;
    L21:
        return;
    }

    public static final void e(p1 r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
    L21:
        e = move-exception;
        l5 r2 = r5.j;
        if (r2 == null) goto L32;
        String r6 = r5.M;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r2.b(r6, Intrinsics.o("BannerAdUnit.onAdScreenDisplayed threw unexpected error: ", e.getMessage()));
        return;
    L32:
        return;
    L4:
        if (r5.V() != 6) goto L18;
        r5.P++;     // Catch: Exception -> L21
        r5.d((byte) 7);     // Catch: Exception -> L21
        l5 r1 = r5.j;     // Catch: Exception -> L21
        if (r1 == null) goto L9;
        String r3 = r5.M;     // Catch: Exception -> L21
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Exception -> L21
        r1.e(r3, "AdUnit " + r5 + " state - ACTIVE");     // Catch: Exception -> L21
    L9:
        l5 r4 = r5.j;     // Catch: Exception -> L21
        if (r4 == null) goto L13;
        r4.a(r5.N, Intrinsics.o("Successfully displayed banner ad for placement Id : ", r5.Q()));     // Catch: Exception -> L21
    L13:
        com.inmobi.ads.controllers.a.AbstractC0556a r7 = r5.y();     // Catch: Exception -> L21
        if (r7 == null) goto L28;
        r5.d(r7);     // Catch: Exception -> L21
        return;
    L28:
        return;
    L18:
        if (r5.V() != 7) goto L30;
        r5.P++;     // Catch: Exception -> L21
        return;
    }

    public static final void f(p1 r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
    L10:
        e = move-exception;
        l5 r2 = r5.j;
        if (r2 == null) goto L21;
        String r6 = r5.M;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r2.b(r6, Intrinsics.o("BannerAdUnit.onRenderViewVisible threw unexpected error: ", e.getMessage()));
        return;
    L21:
        return;
    L4:
        if (r5.V() != 4) goto L18;
        r5.d((byte) 6);     // Catch: Exception -> L10
        l5 r1 = r5.j;     // Catch: Exception -> L10
        if (r1 == null) goto L19;
        String r3 = r5.M;     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Exception -> L10
        r1.e(r3, "AdUnit " + r5 + " state - RENDERED");     // Catch: Exception -> L10
        return;
    L19:
        return;
    }

    public static final void g(p1 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.g0() == false) goto L17;
        r4.a(System.currentTimeMillis());
        m0 r0 = r4.G();
        if (r0 == null) goto L17;
        LinkedList<e> r1 = r0.f();
        if (r1 == null) goto L17;
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L12:
        if (r3.hasNext() == false) goto L17;
        Object r5 = r3.next();
        int r6 = r2 + 1;
        if (r2 >= 0) goto L16;
        kotlin.collections.r.v();
    L16:
        e r7 = (e) r5;
        r4.J().add(Integer.valueOf(r2));
        r2 = r6;
    L17:
        r4.w0();
    }

    @Override // com.inmobi.ads.controllers.a
    @Nullable
    public ub E() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("htmlAdContainer getter ", this));
    L6:
        ub r2 = super.E();
        if (Q().p() == false) goto L10;
        if (r2 == null) goto L10;
        r2.e();
    L10:
        return r2;
    }

    public boolean F0() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = this.M;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("canProceedToLoad ", this));
    L7:
        if (l0() == false) goto L15;
        l5 r1 = this.j;
        if (r1 == null) goto L12;
        String r4 = this.M;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r1.b(r4, "Some of the dependency libraries for Banner not found");
    L12:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
        return false;
    L15:
        if (1 != V()) goto L17;
    L32:
        p7.a((byte) 1, this.N, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
        l5 r3 = this.j;
        if (r3 == null) goto L37;
        String r5 = this.M;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r3.b(r5, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
    L37:
        if (1 != V()) goto L39;
        short r6 = 2008;
    L40:
        a(r6);
        return false;
    L39:
        r6 = 2011;
        goto L40
    L17:
        if (2 == V()) goto L32;
        if (7 != V()) goto L26;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, 2010);
        l5 r7 = this.j;
        if (r7 == null) goto L25;
        String r8 = this.M;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", Long.valueOf(Q().l())));
    L25:
        return false;
    L26:
        l5 r9 = this.j;
        if (r9 == null) goto L30;
        r9.a(this.N, Intrinsics.o("Fetching a Banner ad for placement id: ", Q()));
    L30:
        k0();
        return true;
    }

    public final boolean G0() {
        if (V() != 7) goto L5;
        return true;
    L5:
        return false;
    }

    public final void H0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("onPause ", this));
    L6:
        byte r2 = V();
        if (r2 != 4) goto L9;
    L13:
        i r3 = r();
        Context r4 = A();
        if (r3 == null) goto L21;
        if (r4 == null) goto L22;
        ye r5 = r3.getViewableAd();
        if (r5 == null) goto L24;
        r5.a(r4, (byte) 1);
        return;
    L24:
        return;
    L22:
        return;
    L21:
        return;
    L9:
        if (r2 == 6) goto L13;
        if (r2 == 7) goto L13;
    }

    public final void I0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("onResume ", this));
    L6:
        byte r2 = V();
        if (r2 != 4) goto L9;
    L13:
        i r3 = r();
        Context r4 = A();
        if (r3 == null) goto L21;
        if (r4 == null) goto L22;
        ye r5 = r3.getViewableAd();
        if (r5 == null) goto L24;
        r5.a(r4, (byte) 0);
        return;
    L24:
        return;
    L22:
        return;
    L21:
        return;
    L9:
        if (r2 == 6) goto L13;
        if (r2 == 7) goto L13;
    }

    public final void J0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("registerLifeCycleCallbacks ", this));
    L6:
        Context r2 = A();
        if (r2 == null) goto L10;
        vc.a(r2, this);
        return;
    }

    public final void K0() {
        l5 r0 = this.j;
        if (r0 == null) goto L21;
        String r2 = this.M;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "renderAdPostInternetCheck");
    L21:
    L14:
        e = move-exception;
        l5 r3 = this.j;
        if (r3 == null) goto L19;
        String r4 = this.M;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.a(r4, "Exception while loading ad.", e);
    L19:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2134);
        return;
    L7:
        if (s0() == false) goto L9;
        return;
    L9:
        p0 r1 = z();     // Catch: IllegalStateException -> L14
        r1.getClass();     // Catch: IllegalStateException -> L14
        r1.g = SystemClock.elapsedRealtime();     // Catch: IllegalStateException -> L14
        j0();     // Catch: IllegalStateException -> L14
        Handler r5 = L();     // Catch: IllegalStateException -> L14
        if (r5 == null) goto L23;
        r5.post(new cj(this));     // Catch: IllegalStateException -> L14
        return;
    }

    public final void L0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("unregisterLifeCycleCallbacks ", this));
    L6:
        Context r2 = A();
        if ((r2 instanceof Activity) == false) goto L9;
        Activity r3 = (Activity) r2;
    L10:
        if (r3 == null) goto L17;
        Application r4 = r3.getApplication();
        if (r4 == null) goto L18;
        r4.unregisterActivityLifecycleCallbacks(this);
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r3 = null;
        goto L10
    }

    @Override // com.inmobi.ads.controllers.a
    public byte R() {
        return 0;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    @WorkerThread
    public void a(int r5, @NotNull ub r6) {
        Intrinsics.checkNotNullParameter(r6, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = this.M;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("loadPodAd ", this));
    L7:
        if (J().contains(Integer.valueOf(r5)) == true) goto L9;
    L16:
        l5 r7 = this.j;
        if (r7 == null) goto L20;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.c(r1, "No more ads present in pod adSet or current adSet is not pod adSet");
    L20:
        ArrayList<ub> r8 = this.g;
        ub r9 = r8.get(r8.indexOf(r6));
        if (r9 == null) goto L26;
        r9.a(false);
        return;
    L26:
        return;
    L9:
        if (r5 <= this.g.indexOf(r6)) goto L16;
        g(r5);
        Handler r10 = L();
        if (r10 == null) goto L25;
        r10.post(new bj(this));
        return;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    @WorkerThread
    public void a(final int r6, @NotNull final ub r7, @Nullable Context r8) {
        Intrinsics.checkNotNullParameter(r7, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = this.M;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "showPodAdAtIndex " + this + " index - " + r6);
    L7:
        if (g0() == true) goto L17;
        l5 r9 = this.j;
        if (r9 == null) goto L12;
        String r10 = this.M;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "Cannot show an pod ad as isPod is not set.");
    L12:
        ArrayList<ub> r11 = this.g;
        ub r12 = r11.get(r11.indexOf(r7));
        if (r12 == null) goto L52;
        r12.b(false);
        return;
    L52:
        return;
    L17:
        l5 r1 = this.j;
        if (r1 == null) goto L21;
        String r3 = this.M;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, Intrinsics.o("isInValidShowPodIndex ", this));
    L21:
        boolean r4 = true;
        if (J().contains(Integer.valueOf(r6)) == true) goto L24;
    L37:
        if (r4 == false) goto L47;
        l5 r13 = this.j;
        if (r13 == null) goto L42;
        String r14 = this.M;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, "Cannot show an pod ad with invalid index passed");
    L42:
        ArrayList<ub> r15 = this.g;
        ub r16 = r15.get(r15.indexOf(r7));
        if (r16 == null) goto L53;
        r16.b(false);
        return;
    L53:
        return;
    L47:
        super.a(r6, r7, r8);
        Handler r17 = L();
        if (r17 == null) goto L54;
        r17.post(new yi(this, r7, r6));
        return;
    L54:
        return;
    L24:
        if (r6 <= this.g.indexOf(r7)) goto L37;
        if (this.g.get(r6) == null) goto L37;
        ub r5 = this.g.get(r6);
        if (r5 != null) goto L31;
    L33:
        boolean r18 = false;
    L34:
        if (r18 == true) goto L37;
        r4 = false;
        goto L37
    L31:
        if (r5.p0 == true) goto L33;
        r18 = true;
        goto L34
    }

    @Override // com.inmobi.media.wb
    public void a(@NotNull com.inmobi.ads.banner.a r4) {
        Intrinsics.checkNotNullParameter(r4, "audioStatusInternal");
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        if (r1 == null) goto L6;
        r1.a(r4);
    L6:
        q1 r2 = this.Q;
        r2.getClass();
        Intrinsics.checkNotNullParameter(r4, "audioStatusInternal");
        if (r2.a == false) goto L10;
        return;
    L10:
        if (r4 != com.inmobi.ads.banner.a.e) goto L13;
        r2.a = true;
        k5 r0 = k5.c;
        r0.a = System.currentTimeMillis();
        r0.b++;
        return;
    }

    @Override // com.inmobi.media.wb
    public void a(boolean r2) {
        k5.c.a(r2);
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void a(boolean r3, @NotNull InMobiAdRequestStatus r4) {
        Intrinsics.checkNotNullParameter(r4, "status");
        super.a(r3, r4);
        l5 r5 = this.j;
        if (r5 == null) goto L6;
        String r6 = this.M;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.a(r6, Intrinsics.o("onDidParseAfterFetch ", this));
    L6:
        l5 r7 = this.j;
        if (r7 == null) goto L11;
        r7.a(this.N, Intrinsics.o("Banner ad fetch successful for placement id: ", Q()));
    L11:
        if (V() != 2) goto L17;
        com.inmobi.ads.controllers.a.AbstractC0556a r8 = y();
        if (r8 == null) goto L18;
        e(r8);
        return;
    L18:
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    public void b(@Nullable ub r5, short r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("handleRenderViewSignaledAdFailed ", this));
    L6:
        super.b(r5, r6);
        if (g0() == false) goto L17;
        int r7 = this.g.indexOf(r5);
        com.inmobi.ads.controllers.a.a(this, r7, false, 2, null);
        if (r7 <= 0) goto L17;
        if (V() != 6) goto L17;
        c((byte) 1);
        ub r8 = this.g.get(I());
        if (r8 == null) goto L17;
        r8.a(false);
    L17:
        if (V() != 2) goto L24;
        l5 r9 = this.j;
        if (r9 == null) goto L22;
        r9.a(this.N, Intrinsics.o("Failed to load the Banner markup in the WebView for placement id: ", Q()));
    L22:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, r6);
        return;
    }

    public final void d(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("load ", this));
    L6:
        if (r5 == false) goto L11;
        l5 r2 = this.j;
        if (r2 == null) goto L11;
        r2.a(this.N, Intrinsics.o("Initiating Banner refresh for placement id: ", Q()));
    L11:
        this.O = r5;
        i0();
    }

    @Override // com.inmobi.media.wb
    public synchronized void e(@NotNull ub r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "renderView");     // Catch: Throwable -> L13
        l5 r0 = this.j;     // Catch: Throwable -> L13
        if (r0 == null) goto L7;
        String r1 = this.M;     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");     // Catch: Throwable -> L13
        r0.c(r1, Intrinsics.o("onAdScreenDismissed ", this));     // Catch: Throwable -> L13
    L7:
        super.e(r4);     // Catch: Throwable -> L13
        Handler r5 = L();     // Catch: Throwable -> L13
        if (r5 == null) goto L11;
        r5.post(new xi(this));     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final void e(@Nullable String r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setAdSize ", this));
    L6:
        x r2 = Q();
        Intrinsics.e(r4);
        r2.a(r4);
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    public void f() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("closeAll ", this));
        return;
    }

    @Override // com.inmobi.media.wb
    public synchronized void f(@NotNull ub r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "renderView");     // Catch: Throwable -> L13
        l5 r0 = this.j;     // Catch: Throwable -> L13
        if (r0 == null) goto L7;
        String r1 = this.M;     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");     // Catch: Throwable -> L13
        r0.c(r1, Intrinsics.o("onAdScreenDisplayed ", this));     // Catch: Throwable -> L13
    L7:
        super.f(r4);     // Catch: Throwable -> L13
        Handler r5 = L();     // Catch: Throwable -> L13
        if (r5 == null) goto L11;
        r5.post(new aj(this));     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.inmobi.ads.controllers.a
    public void i0() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("load ", this));
    L7:
        if (F0() == false) goto L10;
        super.i0();
        return;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.wb
    public void j(@NotNull ub r4) {
        Intrinsics.checkNotNullParameter(r4, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("onRenderViewVisible ", this));
    L6:
        super.j(r4);
        Handler r5 = L();
        if (r5 == null) goto L11;
        r5.post(new zi(this));
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    public void l(@Nullable ub r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = this.M;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("handleRenderViewSignaledAdReady ", this));
    L6:
        super.l(r5);
        if (g0() == false) goto L17;
        if (this.g.indexOf(r5) <= 0) goto L17;
        if (V() != 6) goto L17;
        c((byte) 1);
        ub r6 = this.g.get(I());
        if (r6 == null) goto L43;
        r6.a(true);
        return;
    L43:
        return;
    L17:
        if (V() != 2) goto L36;
        c((byte) 1);
        d((byte) 4);
        l5 r7 = this.j;
        if (r7 == null) goto L22;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.e(r1, "AdUnit " + this + " state - READY");
    L22:
        y0();
        D0();
        l5 r8 = this.j;
        if (r8 == null) goto L26;
        r8.a(this.N, Intrinsics.o("Successfully loaded Banner ad markup in the WebView for placement id: ", Q()));
    L26:
        com.inmobi.ads.controllers.a.AbstractC0556a r9 = y();
        if (r9 != null) goto L29;
        Unit r10 = null;
    L30:
        if (r10 != null) goto L35;
        l5 r11 = this.j;
        if (r11 == null) goto L35;
        String r3 = this.M;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r11.b(r3, "AdUnit listener is null");
    L35:
        p();
        return;
    L29:
        f(r9);
        r10 = Unit.a;
        goto L30
    L36:
        l5 r12 = this.j;
        if (r12 == null) goto L44;
        String r4 = this.M;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r12.c(r4, Intrinsics.o("AdUnit is not in available state, ignoring the ad ready signal - ", Byte.valueOf(V())));
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    public boolean l0() {
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("missingPrerequisitesForAd ", this));
        return false;
    L8:
        return false;
    }

    @Override // com.inmobi.ads.controllers.a
    public void m() {
        this.Q.a = false;
        super.m();
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void n0() {
        if (t0() == false) goto L9;
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        String r2 = this.M;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "renderAd without internet check");
    L8:
        K0();
        return;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        String r3 = this.M;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, "renderAd");
    L13:
        a(new a(this), new b(this));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r2, @Nullable Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        String r5 = this.M;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, Intrinsics.o("onActivityCreated ", this));
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("onActivityDestroyed ", this));
    L6:
        Context r2 = A();
        if (Intrinsics.c(r2, r4) == false) goto L12;
        if (r2 == null) goto L11;
        ((Activity) r2).getApplication().unregisterActivityLifecycleCallbacks(this);
        m();
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        String r0 = this.M;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.a(r0, Intrinsics.o("onActivityPaused ", this));
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        String r0 = this.M;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.a(r0, Intrinsics.o("onActivityResumed ", this));
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "outState");
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        String r5 = this.M;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, Intrinsics.o("onActivitySaveInstanceState ", this));
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("onActivityStarted ", this));
    L7:
        if (Intrinsics.c(A(), r4) == false) goto L10;
        I0();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("onActivityStopped ", this));
    L7:
        if (Intrinsics.c(A(), r4) == false) goto L10;
        H0();
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    @NotNull
    public HashMap<String, String> v() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.M;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("adSpecificRequestParams getter ", this));
    L6:
        HashMap<String, String> r2 = new HashMap();
        if (this.O == false) goto L9;
        String r3 = "1";
    L10:
        r2.put("u-rt", r3);
        r2.put("mk-ad-slot", Q().a());
        return r2;
    L9:
        r3 = "0";
        goto L10
    }

    @Override // com.inmobi.ads.controllers.a
    @NotNull
    public String x() {
        return "banner";
    }
}
