package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class k6 extends com.inmobi.ads.controllers.a {
    public int M;
    public boolean N;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ k6 a;

        public a(k6 r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            k6.a(this.a);
            return Unit.a;
        }
    }

    public static final class b extends Lambda implements Function1<g4, Unit> {
        public final /* synthetic */ k6 a;

        public b(k6 r1) {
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

    public k6(@NotNull Context r3, @NotNull x r4, @Nullable com.inmobi.ads.controllers.a.AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "adPlacement");
        super(r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        Intrinsics.o("Creating new adUnit for adPlacement-ID : ", Long.valueOf(r4.l()));
        a(r3, r4, r5);
        d("activity");
    }

    public static final /* synthetic */ void a(k6 r0) {
        r0.J0();
    }

    public static final void a(k6 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a(r2, false);
    }

    public static final void a(final k6 r1, ub r2, Context r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$renderView");
        final int r4 = r1.g.indexOf(r2);
        if (p4.a(r4, r1.g) == true) goto L5;
        return;
    L5:
        short r5 = r1.b(r3);
        if (r5 == 0) goto L8;
        r1.f(r4);
    L8:
        if (r5 != 0) goto L10;
        boolean r6 = true;
    L11:
        r1.b(r4, r6);
        Handler r7 = r1.L();
        if (r7 == null) goto L16;
        r7.post(new gh(r1, r4));
        return;
    L16:
        return;
    L10:
        r6 = false;
        goto L11
    }

    public static final void b(k6 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.n();
        l5 r0 = r4.j;
        if (r0 == null) goto L7;
        r0.a("InMobiInterstitial", Intrinsics.o("Interstitial ad dismissed for placement id: ", r4.Q()));
    L7:
        if (r4.y() == null) goto L12;
        com.inmobi.ads.controllers.a.AbstractC0556a r5 = r4.y();
        if (r5 == null) goto L18;
        r5.b();
        return;
    L18:
        return;
    L12:
        l5 r6 = r4.j;
        if (r6 == null) goto L19;
        r6.a("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        return;
    }

    public static final void c(k6 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a(r1.y());
    }

    public static final void d(k6 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b(r1.y());
    }

    public static final void e(k6 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.w0();
        if (r4.g0() == false) goto L16;
        m0 r0 = r4.G();
        if (r0 == null) goto L9;
        LinkedList<e> r1 = r0.f();
        if (r1 == null) goto L9;
        int r2 = r1.size();
    L12:
        if (1 >= r2) goto L19;
        int r3 = 1;
    L14:
        r3 = r3 + 1;
        r4.g(r4.H() + 1);
        r4.w0();
        if (r3 < r2) goto L14;
        return;
    L19:
        return;
    L9:
        r2 = 0;
        goto L12
    }

    @Override // com.inmobi.ads.controllers.a
    @Nullable
    public ub E() {
        ub r0 = super.E();
        if (this.N == false) goto L7;
        if (r0 == null) goto L7;
        r0.e();
    L7:
        return r0;
    }

    @UiThread
    public final boolean F0() {
        if (l0() == false) goto L10;
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.c("k6", "Some of the dependency libraries for Interstitial not found");
    L8:
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
        return false;
    L10:
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        if (r1 != null) goto L13;
        return false;
    L13:
        byte r5 = V();
        if (r5 != 1) goto L23;
        l5 r2 = this.j;
        if (r2 == null) goto L19;
        r2.b("InMobiInterstitial", Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", Q()));
    L19:
        InMobiAdRequestStatus r3 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD);
        short r6 = 2008;
    L20:
        a(r3, false, r6);
    L21:
        boolean r4 = true;
    L49:
        if (r4 == false) goto L52;
        return false;
    L52:
        if (4 == V()) goto L54;
    L68:
        k0();
        return true;
    L54:
        if (b0() == false) goto L56;
        m();
        goto L68
    L56:
        l5 r7 = this.j;
        if (r7 == null) goto L60;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r7.c("k6", "An ad is ready with the ad unit. Signaling ad load success ...");
    L60:
        com.inmobi.ads.controllers.a.AbstractC0556a r8 = y();
        if (r8 != null) goto L66;
        l5 r9 = this.j;
        if (r9 == null) goto L67;
        r9.b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
    L67:
        return false;
    L66:
        e(r8);
        f(r8);
        goto L67
    L23:
        if (r5 != 7) goto L26;
    L27:
        boolean r10 = true;
    L29:
        if (r10 == false) goto L36;
        l5 r11 = this.j;
        if (r11 == null) goto L34;
        r11.b("InMobiInterstitial", Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", Q()));
    L34:
        r3 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE);
        r6 = 2010;
        goto L20
    L36:
        if (r5 == 2) goto L38;
        r4 = false;
        goto L49
    L38:
        if (Intrinsics.c("html", M()) == false) goto L40;
    L43:
        l5 r12 = this.j;
        if (r12 == null) goto L47;
        r12.b("InMobiInterstitial", Intrinsics.o("An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ", Q()));
    L47:
        r3 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD);
        r6 = 2011;
        goto L20
    L40:
        if (Intrinsics.c("htmlUrl", M()) == true) goto L43;
        e(r1);
        goto L21
    L26:
        if (r5 == 6) goto L27;
        r10 = false;
        goto L29
    }

    public final boolean G0() {
        e r0 = t();
        if (r0 != null) goto L6;
        return false;
    L6:
        AdConfig r1 = q();
        Intrinsics.e(r1);
        boolean r2 = r0.a(r1.getCacheConfig(x()).getTimeToLive());
        if (r2 == false) goto L13;
        l5 r3 = this.j;
        if (r3 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r3.b("k6", "Top ad has expired, failing show of ad.");
    L13:
        return !r2;
    }

    public final void H0() {
        i r0 = r();
        if (r0 != null) goto L5;
        return;
    L5:
        this.N = true;
        r0.e();
    }

    public final boolean I0() {
        if (V() != 4) goto L5;
        return true;
    L5:
        return false;
    }

    public final void J0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.c("k6", "renderAdPostInternetCheck");
    L6:
        o0();
    L39:
        e = move-exception;
        l5 r3 = this.j;
        if (r3 == null) goto L44;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r3.a("k6", "Exception while loading ad.", e);
    L44:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2134);
        return;
    L8:
        if (s0() == false) goto L10;
        return;
    L10:
        p0 r1 = z();     // Catch: IllegalStateException -> L39
        r1.getClass();     // Catch: IllegalStateException -> L39
        r1.g = SystemClock.elapsedRealtime();     // Catch: IllegalStateException -> L39
        j0();     // Catch: IllegalStateException -> L39
        String r2 = M();     // Catch: IllegalStateException -> L39
        int r4 = r2.hashCode();     // Catch: IllegalStateException -> L39
        if (r4 == (-1084172778)) goto L28;
        if (r4 == 3213227) goto L21;
        if (r4 == 1236050372) goto L18;
    L29:
        l5 r5 = this.j;     // Catch: IllegalStateException -> L39
        if (r5 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");     // Catch: IllegalStateException -> L39
        String r6 = Intrinsics.o("Cannot handle markupType: ", M());     // Catch: IllegalStateException -> L39
    L33:
        r5.c("k6", r6);     // Catch: IllegalStateException -> L39
        return;
    L49:
        return;
    L18:
        if (r2.equals("htmlUrl") == false) goto L29;
    L23:
        Handler r7 = L();     // Catch: IllegalStateException -> L39
        if (r7 == null) goto L47;
        r7.post(new jh(this));     // Catch: IllegalStateException -> L39
        return;
    L47:
        return;
    L21:
        if (r2.equals("html") == true) goto L23;
    L28:
        if (r2.equals("inmobiJson") == false) goto L29;
        r5 = this.j;     // Catch: IllegalStateException -> L39
        if (r5 == null) goto L51;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");     // Catch: IllegalStateException -> L39
        r6 = "Waiting for Vast Processing";
        goto L33
    }

    public boolean K0() {
        if (2 != V()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void L0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        r0.c("InMobiInterstitial", Intrinsics.o("Successfully loaded Interstitial ad markup in the WebView for placement id: ", Q()));
    L6:
        p();
        v0();
    }

    @Override // com.inmobi.ads.controllers.a
    @Nullable
    public Integer N() {
        AdConfig r0 = q();
        if (r0 != null) goto L6;
        return null;
    L6:
        return Integer.valueOf(r0.getMinimumRefreshInterval());
    }

    @Override // com.inmobi.ads.controllers.a
    public byte R() {
        return 1;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.td
    public void a(byte r7) {
        if (r7 == 1) goto L5;
    L29:
        super.a(r7);
        return;
    L5:
        if (g0() == false) goto L29;
        if (V() == 2) goto L9;
        o();
        return;
    L9:
        if (J().isEmpty() == false) goto L15;
        l5 r8 = this.j;
        if (r8 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r8.b("k6", "RenderView time out, none of the ad provided success");
    L14:
        o();
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2139);
        return;
    L15:
        c((byte) 1);
        l5 r9 = this.j;
        if (r9 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r9.c("k6", Intrinsics.o("RenderView time out, providing success based on ", J().first()));
    L19:
        Integer r10 = J().first();
        Intrinsics.checkNotNullExpressionValue(r10, "mRenderableAdIndexes.first()");
        h(r10.intValue());
        L0();
        int r11 = this.g.size() - 1;
        if (r11 < 0) goto L33;
        int r2 = 0;
    L22:
        int r3 = r2 + 1;
        if (J().contains(Integer.valueOf(r2)) == true) goto L25;
        com.inmobi.ads.controllers.a.a(this, r2, false, 2, null);
    L25:
        if (r3 > r11) goto L35;
        r2 = r3;
        goto L22
    L35:
        return;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    public void a(int r1, @NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    @WorkerThread
    public void a(int r6, @NotNull final ub r7, @Nullable final Context r8) {
        Intrinsics.checkNotNullParameter(r7, "renderView");
        if (g0() == true) goto L9;
        l5 r9 = this.j;
        if (r9 == null) goto L41;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r9.c("k6", "Cannot show an pod ad as isPod is not set.");
        return;
    L41:
        return;
    L9:
        boolean r3 = true;
        if (J().contains(Integer.valueOf(r6)) == true) goto L12;
    L27:
        if (r3 == false) goto L34;
        l5 r10 = this.j;
        if (r10 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r10.c("k6", "Cannot show an pod ad with invalid index passed");
    L32:
        b(this.g.indexOf(r7), false);
        return;
    L34:
        if (r8 != null) goto L36;
        r8 = A();
    L36:
        super.a(r6, r7, r8);
        Handler r11 = L();
        if (r11 == null) goto L42;
        r11.post(new hh(this, r7, r8));
        return;
    L42:
        return;
    L12:
        if (r6 <= this.g.indexOf(r7)) goto L27;
        if (r6 >= this.g.size()) goto L27;
        if (this.g.get(r6) == null) goto L27;
        ub r0 = this.g.get(r6);
        if (r0 != null) goto L21;
    L23:
        boolean r1 = false;
    L24:
        if (r1 == true) goto L27;
        r3 = false;
        goto L27
    L21:
        if (r0.p0 == true) goto L23;
        r1 = true;
        goto L24
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void a(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.a("k6", "handleAdScreenDismissed");
    L7:
        if (V() != 7) goto L15;
        int r7 = this.M - 1;
        this.M = r7;
        if (r7 != 1) goto L27;
        d((byte) 6);
        l5 r8 = this.j;
        if (r8 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r8.e("k6", "AdUnit " + this + " state - RENDERED");
        return;
    L31:
        return;
    L27:
        return;
    L15:
        if (V() != 6) goto L29;
        this.M--;
        l5 r1 = this.j;
        if (r1 == null) goto L20;
        r1.c("InMobiInterstitial", Intrinsics.o("Interstitial ad dismissed for placement id: ", Q()));
    L20:
        if (r6 == null) goto L22;
        r6.b();
        return;
    L22:
        l5 r9 = this.j;
        if (r9 == null) goto L32;
        r9.a("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        return;
    L32:
        return;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.te
    @UiThread
    public void a(@NotNull e r3, boolean r4, short r5) {
        Intrinsics.checkNotNullParameter(r3, "ad");
        if (r4 == true) goto L21;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, r5);
        return;
    L21:
        super.a(r3, r4, r5);     // Catch: IllegalStateException -> L7
    L12:
        e r6 = t();
        if (r6 != null) goto L17;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 55);
        return;
    L17:
        if (r6.G() == false) goto L19;
        b(true);
        a0();
        return;
    L19:
        a(r6);
        return;
    L7:
        e = move-exception;
        l5 r7 = this.j;
        if (r7 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r7.b("k6", Intrinsics.o("Exception while onVastProcessCompleted : ", e.getMessage()));
        goto L12
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    @WorkerThread
    public void a(@NotNull ub r4, @Nullable Context r5) {
        Intrinsics.checkNotNullParameter(r4, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r1, "AdUnit.TAG");
        r0.a(r1, Intrinsics.o("closeCurrentPodAd ", this));
    L7:
        if (g0() == false) goto L13;
        Integer r2 = J().higher(Integer.valueOf(this.g.indexOf(r4)));
        if (r2 == null) goto L11;
        a(r2.intValue(), r4, r5);
        return;
    L11:
        f();
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void a(@NotNull x r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "placement");
        super.a(r4, r5);
        if (r5 == true) goto L16;
        if (Intrinsics.c(Q(), r4) == true) goto L7;
        return;
    L7:
        if (2 != V()) goto L9;
    L10:
        d((byte) 0);
        l5 r6 = this.j;
        if (r6 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r6.e("k6", "AdUnit " + this + " state - CREATED");
    L14:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), false, 0);
        return;
    L9:
        if (4 == V()) goto L10;
        return;
    L16:
        if (Intrinsics.c(Q(), r4) == true) goto L18;
        return;
    L18:
        if (2 != V()) goto L32;
        l5 r7 = this.j;
        if (r7 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r7.c("k6", "Asset are ready now");
    L24:
        if (f0() == false) goto L26;
        c(true);
        l();
        return;
    L26:
        v0();
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    public void a(boolean r6, @NotNull InMobiAdRequestStatus r7) {
        Intrinsics.checkNotNullParameter(r7, "status");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.a("k6", Intrinsics.o("onDidParseAfterFetch - parsingResult - ", Boolean.valueOf(r6)));
    L6:
        super.a(r6, r7);
        if (V() != 2) goto L23;
        l5 r8 = this.j;
        if (r8 == null) goto L13;
        r8.c("InMobiInterstitial", Intrinsics.o("Interstitial ad successfully fetched for placement id: ", Q()));
    L13:
        if (Intrinsics.c(M(), "inmobiJson") == false) goto L21;
        String r9 = Q().m();
        if (r9 == null) goto L21;
        sb r10 = sb.a;
        l5 r1 = this.j;
        Intrinsics.checkNotNullParameter("intNative", "logType");
        Intrinsics.checkNotNullParameter(r9, "placementType");
        TelemetryConfig.LoggingConfig r2 = sb.d.getLoggingConfig();
        if (r1 == null) goto L21;
        r1.a(new l5.a(r10.a("intNative", r9, r2), r10.b("intNative", r9, r2)));
    L21:
        u0();
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    public void a(@Nullable byte[] r2) {
        if (F0() == false) goto L6;
        super.a(r2);
        return;
    }

    public final short b(Context r8) {
        l5 r0 = this.j;     // Catch: Exception -> L39
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");     // Catch: Exception -> L39
        r0.c("k6", ">>> Starting InMobiAdActivity to display interstitial ad ...");     // Catch: Exception -> L39
    L6:
        i r1 = r();     // Catch: Exception -> L39
        if (r1 != null) goto L11;
        return 2155;
    L11:
        if (Intrinsics.c("unknown", r1.getMarkupType()) == false) goto L14;
        return 2156;
    L14:
        int r2 = InMobiAdActivity.j.a(r1);     // Catch: Exception -> L39
        Intent r3 = new Intent(r8, InMobiAdActivity.class);     // Catch: Exception -> L39
        l5 r4 = this.j;     // Catch: Exception -> L39
        if (r4 == null) goto L18;
        String r5 = UUID.randomUUID().toString();     // Catch: Exception -> L39
        Intrinsics.checkNotNullExpressionValue(r5, "randomUUID().toString()");     // Catch: Exception -> L39
        InMobiAdActivity.b r6 = InMobiAdActivity.b.a;     // Catch: Exception -> L39
        String r7 = r5.toString();     // Catch: Exception -> L39
        Intrinsics.checkNotNullParameter(r7, "key");     // Catch: Exception -> L39
        Intrinsics.checkNotNullParameter(r4, "obj");     // Catch: Exception -> L39
        ((HashMap) InMobiAdActivity.b.b).put(r7, new WeakReference(r4));     // Catch: Exception -> L39
        r3.putExtra("loggerCacheKey", r5);     // Catch: Exception -> L39
    L18:
        r3.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", r2);     // Catch: Exception -> L39
        r3.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);     // Catch: Exception -> L39
        String r9 = M();     // Catch: Exception -> L39
        if (Intrinsics.c(r9, "html") == false) goto L22;
        int r10 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L25:
        r3.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", r10);     // Catch: Exception -> L39
        r3.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);     // Catch: Exception -> L39
        if (r8 != null) goto L30;
        return 2157;
    L30:
        if (g0() == true) goto L32;
    L37:
        vc.a.a(r8, r3);     // Catch: Exception -> L39
        return 0;
    L32:
        if (K() != (-1)) goto L35;
        a(System.currentTimeMillis());     // Catch: Exception -> L39
    L35:
        if (H() <= 0) goto L37;
        r3.setFlags(603979776);     // Catch: Exception -> L39
        goto L37
    L22:
        if (Intrinsics.c(r9, "htmlUrl") == false) goto L24;
        r10 = 202;
        goto L25
    L24:
        r10 = 201;
    L39:
        e = move-exception;
        l5 r11 = this.j;
        if (r11 == null) goto L44;
        r11.b("InMobiInterstitial", "Cannot show ad; SDK encountered an unexpected error");
    L44:
        w5.a.a(new g2(e));
        return 2154;
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void b(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r5) {
        if (V() != 6) goto L14;
        int r0 = this.M + 1;
        this.M = r0;
        if (r0 != 1) goto L12;
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        r1.c("InMobiInterstitial", Intrinsics.o("Successfully displayed Interstitial for placement id: ", Q()));
    L10:
        if (r5 == null) goto L17;
        c((byte) 4);
        d(r5);
        return;
    L17:
        return;
    L12:
        d((byte) 7);
        return;
    L14:
        if (V() != 7) goto L20;
        this.M++;
        return;
    }

    public final void b(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r1, short r2) {
        a(true, r2);
        d((byte) 0);
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void b(@Nullable ub r11, short r12) {
        super.b(r11, r12);
        if (g0() == false) goto L30;
        int r13 = this.g.indexOf(r11);
        boolean r1 = false;
        com.inmobi.ads.controllers.a.a(this, r13, false, 2, null);
        int r0 = this.g.size() - 1;
        if (r0 < 0) goto L19;
        int r5 = 0;
        boolean r6 = true;
        boolean r7 = true;
    L7:
        int r8 = r5 + 1;
        if (r5 != r13) goto L11;
    L16:
        if (r8 > r0) goto L17;
        r5 = r8;
        goto L7
    L17:
        r1 = r6;
        r5 = -1;
    L20:
        if (r5 == (-1)) goto L29;
        if (r7 == true) goto L23;
        return;
    L23:
        if (V() != 2) goto L35;
        c((byte) 1);
        h(r5);
        l5 r14 = this.j;
        if (r14 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r14.c("k6", "Providing success based on currIndex " + I() + " as " + r13 + " failed");
    L28:
        L0();
        return;
    L35:
        return;
    L29:
        if (r1 == true) goto L30;
        return;
    L11:
        if (this.g.get(r5) == null) goto L16;
        if (J().contains(Integer.valueOf(r5)) == true) goto L20;
        r6 = false;
        r7 = false;
        goto L16
    L19:
        r1 = true;
        r5 = -1;
        r7 = true;
    L30:
        d(r12);
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    @WorkerThread
    public boolean b(@NotNull ub r3) {
        Intrinsics.checkNotNullParameter(r3, "renderView");
        if (g0() == false) goto L8;
        int r4 = this.g.indexOf(r3);
        if (J().higher(Integer.valueOf(r4)) == null) goto L9;
        return true;
    L9:
        return false;
    L8:
        return false;
    }

    @Override // com.inmobi.ads.controllers.a
    public void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "monetizationContext");
        super.d("activity");
    }

    public final void d(short r4) {
        if (V() != 2) goto L10;
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        r0.c("InMobiInterstitial", Intrinsics.o("Failed to load the Interstitial markup in the WebView for placement id: ", Q()));
    L8:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, r4);
        return;
    }

    @Override // com.inmobi.media.wb
    public synchronized void e(@NotNull ub r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "renderView");     // Catch: Throwable -> L9
        super.e(r2);     // Catch: Throwable -> L9
        Handler r3 = L();     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.post(new ih(this));     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.inmobi.ads.controllers.a, com.inmobi.media.y
    @WorkerThread
    public void f() {
        if (g0() == false) goto L13;
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.c("k6", "Closing the ad as closeAll is called");
    L8:
        Handler r1 = L();
        if (r1 == null) goto L14;
        r1.post(new eh(this));
        return;
    L14:
        return;
    }

    @Override // com.inmobi.media.wb
    public synchronized void f(@NotNull ub r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "renderView");     // Catch: Throwable -> L9
        super.f(r2);     // Catch: Throwable -> L9
        Handler r3 = L();     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.post(new fh(this));     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void h(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r3) {
        short r0 = b(A());
        if (r3 != null) goto L8;
        l5 r4 = this.j;
        if (r4 == null) goto L14;
        r4.b("InMobiInterstitial", "Listener was garbage collected.Unable to give callback");
        return;
    L14:
        return;
    L8:
        if (r0 == 0) goto L10;
        a(true, r0);
        return;
    L10:
        r3.e();
    }

    @UiThread
    public final void i(@Nullable com.inmobi.ads.controllers.a.AbstractC0556a r6) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L32;
        if (r6 != null) goto L13;
        l5 r7 = this.j;
        if (r7 == null) goto L9;
        r7.b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
    L9:
        short r8 = 2151;
    L10:
        a(true, r8);
        return;
    L13:
        if (I0() == true) goto L19;
        p7.a((byte) 2, "InMobiInterstitial", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        l5 r0 = this.j;
        if (r0 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.b("k6", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
    L18:
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        p7.a((byte) 1, "k6", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        r8 = 2152;
        goto L10
    L19:
        g(r6);
        d((byte) 6);
        if (Intrinsics.c("html", M()) == true) goto L26;
        if (Intrinsics.c("htmlUrl", M()) == true) goto L26;
        D().a(hashCode(), new g6(this, r6));
        return;
    L26:
        if (b0() == false) goto L31;
        b(r6, 2153);
        i r9 = r();
        if (r9 == null) goto L40;
        r9.b();
        return;
    L40:
        return;
    L31:
        h(r6);
        return;
    L32:
        a(true, 2150);
        p7.a((byte) 2, "InMobiInterstitial", "Please ensure that you call show() on the UI thread");
        l5 r1 = this.j;
        if (r1 == null) goto L41;
        r1.b("InMobiInterstitial", "Please ensure that you call show() on the UI thread");
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void i0() {
        if (F0() == false) goto L6;
        super.i0();
        return;
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void l(@Nullable ub r9) {
        super.l(r9);
        if (g0() == false) goto L30;
        int r10 = this.g.indexOf(r9);
        if (r10 >= I()) goto L11;
        l5 r0 = this.j;
        if (r0 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.c("k6", "Ignoring loaded ad with index " + r10 + " as current rendering index is " + I());
        return;
    L36:
        return;
    L11:
        J().add(Integer.valueOf(r10));
        boolean r1 = false;
        if (r10 <= 0) goto L20;
        int r5 = 0;
    L14:
        int r6 = r5 + 1;
        if (this.g.get(r5) != null) goto L21;
        if (r6 >= r10) goto L20;
        r5 = r6;
    L21:
        if (r1 == true) goto L23;
        return;
    L23:
        if (V() != 2) goto L38;
        l5 r2 = this.j;
        if (r2 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r2.c("k6", Intrinsics.o("Providing success based on index ", Integer.valueOf(r10)));
    L28:
        c((byte) 1);
        h(r10);
    L32:
        L0();
        return;
    L38:
        return;
    L20:
        r1 = true;
        goto L21
    L30:
        if (V() != 2) goto L39;
        c((byte) 1);
        goto L32
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void n0() {
        if (t0() == false) goto L9;
        l5 r0 = this.j;
        if (r0 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.c("k6", "renderAd without internet check");
    L8:
        J0();
        return;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r1.c("k6", "renderAd");
    L13:
        a(new a(this), new b(this));
    }

    @Override // com.inmobi.ads.controllers.a
    public void o0() {
        super.o0();
        this.M = 0;
    }

    @Override // com.inmobi.ads.controllers.a
    public void u0() {
        com.inmobi.ads.controllers.a.AbstractC0556a r0 = y();
        if (r0 != null) goto L5;
        Unit r1 = null;
    L10:
        if (r1 != null) goto L16;
        b(2188);
        l5 r2 = this.j;
        if (r2 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r2.b("k6", "listener is null");
        return;
    L17:
        return;
    L16:
        return;
    L5:
        l5 r3 = this.j;
        if (r3 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r3.c("k6", "callback - onFetchSuccess");
    L9:
        e(r0);
        r1 = Unit.a;
        goto L10
    }

    @Override // com.inmobi.ads.controllers.a
    @UiThread
    public void v0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r0.e("k6", "AdUnit " + this + " state - READY");
    L6:
        d((byte) 4);
        y0();
        D0();
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        boolean r3 = true;
        if (r1 != null) goto L10;
    L12:
        r3 = false;
    L13:
        if (r3 == false) goto L20;
        l5 r4 = this.j;
        if (r4 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        r4.c("k6", "signaling Success");
    L18:
        f(r1);
        return;
    L20:
        return;
    L10:
        if (r1.a() != true) goto L12;
        goto L12
    }

    @Override // com.inmobi.ads.controllers.a
    @NotNull
    public String x() {
        return "int";
    }
}
