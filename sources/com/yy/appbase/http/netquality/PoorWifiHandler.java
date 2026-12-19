package com.yy.appbase.http.netquality;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.hiyo.netquality.api.GraceNetQualityService;
import com.hiyo.netquality.detect.NetworkType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.q1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PoorWifiHandler implements com.yy.base.okhttp.quality.a, t {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private ConnectivityManager.NetworkCallback cellularCallback;
    private volatile boolean isSwitchToCellular;

    @Nullable
    private Runnable wifiTesterRunnable;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public PoorWifiHandler() {
        z.i().p(com.yy.appbase.notify.a.X0, this);
        z.i().p(com.yy.appbase.notify.a.Y0, this);
    }

    public static /* synthetic */ void a(PoorWifiHandler r0) {
        notify$lambda$8(r0);
    }

    public static final /* synthetic */ boolean access$checkIsOver4g(PoorWifiHandler r0, Network r1) {
        return r0.checkIsOver4g(r1);
    }

    public static final /* synthetic */ void access$doReport(PoorWifiHandler r0, boolean r1) {
        r0.doReport(r1);
    }

    public static final /* synthetic */ void access$handleCellularUnavailable(PoorWifiHandler r0) {
        r0.handleCellularUnavailable();
    }

    public static final /* synthetic */ void access$onSwitchBackToDefSuccess(PoorWifiHandler r0, ConnectivityManager r1) {
        r0.onSwitchBackToDefSuccess(r1);
    }

    public static final /* synthetic */ void access$setWifiTesterRunnable$p(PoorWifiHandler r0, Runnable r1) {
        r0.wifiTesterRunnable = r1;
    }

    public static final /* synthetic */ void access$startTester(PoorWifiHandler r0, Network r1, int r2) {
        r0.startTester(r1, r2);
    }

    public static final /* synthetic */ void access$startWifiNetworkTester(PoorWifiHandler r0, int r1) {
        r0.startWifiNetworkTester(r1);
    }

    public static final /* synthetic */ void access$switchBackToDefault(PoorWifiHandler r0) {
        r0.switchBackToDefault();
    }

    public static /* synthetic */ void b(PoorWifiHandler r0, int r1) {
        startWifiNetworkTester$lambda$4(r0, r1);
    }

    private final boolean checkIsOver4g(Network r3) {
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L10
        NetworkInfo r4 = q1.h(g.b).getNetworkInfo(r3);     // Catch: Throwable -> L10
        Intrinsics.e(r4);     // Catch: Throwable -> L10
        int r5 = com.yy.base.utils.network.g.B(r4.getSubtype());     // Catch: Throwable -> L10
        if (r5 != 4) goto L7;
    L8:
        return true;
    L7:
        if (r5 == 6) goto L8;
        return false;
    L10:
        th = move-exception;
        Result.a r2 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return false;
    }

    private final void doReport(boolean r3) {
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.B("weak_wifi");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.y(r4);
        r0.A(0);
        StatReporter.i(r0);
        return;
    L5:
        r4 = 1;
        goto L6
    }

    private final void handleCellularUnavailable() {
        Runnable r0 = this.wifiTesterRunnable;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        switchBackToDefault();
    }

    private static final void notify$lambda$8(PoorWifiHandler r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.switchBackToDefault();
    }

    private final void onSwitchBackToDefSuccess(ConnectivityManager r2) {
        ConnectivityManager.NetworkCallback r0 = this.cellularCallback;
        if (r0 == null) goto L5;
        r2.unregisterNetworkCallback(r0);
        this.cellularCallback = null;
    L5:
        doReport(false);
    }

    private final void startTester(Network r11, final int r12) {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        m.l("PoorWifiHandler", "start wifi test,currentTime = " + r12, new Object[0]);     // Catch: Throwable -> L4
        com.hiyo.netquality.detect.a r1 = new com.hiyo.netquality.detect.a(GraceNetQualityService.a.b().getContext(), r.g(new String[]{UriProvider.n()}), null, 4, null);     // Catch: Throwable -> L4
        r1.d(new MobileNetworkDiagnose(r11));     // Catch: Throwable -> L4
        r1.c(new PoorWifiHandler$startTester$1$1(this, r12));     // Catch: Throwable -> L4
        r1.f();     // Catch: Throwable -> L4
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Result.a r13 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    private final void startWifiNetworkTester(final int r6) {
        if (this.wifiTesterRunnable == null) goto L5;
        return;
    L5:
        Runnable r0 = new b(this, r6);
        this.wifiTesterRunnable = r0;
        u.r(r0, ((long) (r6 * r6)) * 60000);
    }

    private static final void startWifiNetworkTester$lambda$4(final PoorWifiHandler r3, final int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isSwitchToCellular == true) goto L5;
        return;
    L5:
        final ConnectivityManager r0 = q1.h(g.b);
        NetworkRequest.Builder r1 = new NetworkRequest.Builder();
        r1.addCapability(12);
        r1.addTransportType(1);
        r0.requestNetwork(r1.build(), new PoorWifiHandler$startWifiNetworkTester$1$1(r3, r4, r0));
    }

    private final void statCellularPoorNetwork() {
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.B("weak_wifi");
        r0.y(0);
        r0.A(1);
        StatReporter.i(r0);
    }

    private final void switchBackToDefault() {
        if (this.isSwitchToCellular == true) goto L5;
        return;
    L5:
        this.isSwitchToCellular = false;
        if (com.yy.base.utils.network.g.Q(g.b) == false) goto L15;
        final ConnectivityManager r0 = q1.h(g.b);
        NetworkRequest.Builder r1 = new NetworkRequest.Builder();
        r1.addCapability(12);
        r1.addTransportType(1);
        ConnectivityManager.NetworkCallback r2 = new PoorWifiHandler$switchBackToDefault$callback$1(r0, this);
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L10
        r0.requestNetwork(r1.build(), r2);     // Catch: Throwable -> L10
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        Result.a r4 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    }

    private final void trySwitchNetworkToCellular() {
        this.isSwitchToCellular = true;
        final ConnectivityManager r0 = q1.h(g.b);
        NetworkRequest.Builder r1 = new NetworkRequest.Builder();
        r1.addCapability(12);
        r1.addTransportType(0);
        NetworkRequest r2 = r1.build();
        ConnectivityManager.NetworkCallback r3 = this.cellularCallback;
        if (r3 == null) goto L5;
        r0.unregisterNetworkCallback(r3);
    L5:
        ConnectivityManager.NetworkCallback r4 = new AnonymousClass2(this, r0);
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L8
        r0.requestNetwork(r2, r4);     // Catch: Throwable -> L8
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L8
    L10:
        this.cellularCallback = r4;
        return;
    L8:
        th = move-exception;
        Result.a r6 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L10
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = com.yy.appbase.notify.a.X0;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() == r0) goto L11;
        return;
    L11:
        if (this.isSwitchToCellular == true) goto L15;
        this.isSwitchToCellular = false;
        u.q(new a(this));
        return;
    L15:
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.base.okhttp.quality.a
    public void onNetTypeChange(@NotNull NetworkType r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "netType");
        if (r1 == NetworkType.NET_TYPE_POOR) goto L5;
        return;
    L5:
        if (this.isSwitchToCellular == false) goto L7;
        statCellularPoorNetwork();
    L7:
        int r3 = com.yy.base.utils.network.g.G(g.b);
        if (NetworkSettingService.INSTANCE.getPoorWifiImprove().getCurrentState() == true) goto L10;
        return;
    L10:
        if (r3 == 1) goto L12;
        return;
    L12:
        if (this.isSwitchToCellular == false) goto L14;
        return;
    L14:
        if (com.yy.base.utils.network.g.M(g.b) == false) goto L21;
        trySwitchNetworkToCellular();
        return;
    }
}
