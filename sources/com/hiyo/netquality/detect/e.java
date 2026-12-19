package com.hiyo.netquality.detect;

import com.hiyo.grace.a0;
import com.hiyo.grace.i0;
import com.hiyo.grace.n0;
import com.hiyo.grace.v0;
import com.hiyo.netquality.common.NetQualityTask;
import com.hiyo.netquality.config.NetworkQualityMonitorConfig;
import com.hiyo.netquality.monitor.i;
import com.hiyo.netquality.monitor.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class e implements n0.a {

    @NotNull
    private final com.hiyo.netquality.api.c a;

    @NotNull
    private final com.hiyo.netquality.detect.recorder.a b;
    private long c;

    @NotNull
    private final AtomicBoolean d;

    @Nullable
    private i e;

    @Nullable
    private j f;
    private int g;
    private int h;

    public e(@NotNull com.hiyo.netquality.api.c r3) {
        Intrinsics.checkNotNullParameter(r3, "contextGetter");
        this.a = r3;
        this.b = new com.hiyo.netquality.detect.recorder.a(20);
        this.c = System.currentTimeMillis();
        this.d = new AtomicBoolean(false);
        this.g = -1;
        this.h = -1;
    }

    public static /* synthetic */ void a(e r0) {
        f(r0);
    }

    private final HashMap<String, String> c() {
        return j0.j(new Pair[]{o.a("tcpRtt", String.valueOf(this.h)), o.a("httpRtt", String.valueOf(this.g))});
    }

    private final NetworkQualityMonitorConfig d() {
        return this.a.t().getMonitorConfig();
    }

    private final void e() {
        if (d().isMonitorEnable() == true) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - this.c) > d().getCheckInterval()) goto L8;
        return;
    L8:
        if (this.d.compareAndSet(false, true) == false) goto L12;
        this.c = System.currentTimeMillis();
        NetQualityTask.a.execute(new d(this));
        return;
    }

    private static final void f(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
        r1.d.set(false);
    }

    private final void i() {
        int r0 = this.b.b(1);
        int r1 = this.b.b(0);
        if (r0 > 0) goto L6;
        if (r1 > 0) goto L6;
        return;
    L6:
        if (r0 == this.h) goto L8;
    L10:
        this.h = r0;
        this.g = r1;
        l();
        this.a.d("NetQuality", "currentRttValue tcp:" + this.h + " http:" + this.g);
        if (v0.a.c(this.a.appContext()) == false) goto L23;
        int r2 = this.g;
        if (r2 <= 0) goto L22;
        if (r2 <= 0) goto L22;
        if (this.h < d().getAvgTcpRttValue()) goto L19;
    L21:
        NetworkType r3 = NetworkType.NET_TYPE_POOR;
    L24:
        j(r3, c());
        return;
    L19:
        if (this.g >= d().getAvgHttpRttValue()) goto L21;
        r3 = NetworkType.NET_TYPE_GOOD;
    L22:
        r3 = NetworkType.NET_TYPE_UNKNOWN;
        goto L24
    L23:
        r3 = NetworkType.NET_TYPE_OFFLINE;
        goto L24
    L8:
        if (r1 != this.g) goto L10;
    }

    private final void j(NetworkType r2, Map<String, ? extends Object> r3) {
        j r0 = this.f;
        if (r0 == null) goto L6;
        r0.onChange(r2, r3);
        return;
    }

    private final void l() {
        i r0 = this.e;
        if (r0 == null) goto L6;
        r0.a(this.h, this.g);
        return;
    }

    @Override // com.hiyo.grace.n0.a
    public void b(@NotNull a0 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
        e();
    }

    @NotNull
    public final i0 g() {
        return this.b;
    }

    @Override // com.hiyo.grace.n0.a
    public void m(@NotNull a0 r1, @NotNull String r2, @NotNull String r3, @NotNull Throwable r4, long r5) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "host");
        Intrinsics.checkNotNullParameter(r4, "e");
        e();
    }

    public final void n(@Nullable j r1) {
        this.f = r1;
    }

    public final void o(@Nullable i r1) {
        this.e = r1;
    }
}
