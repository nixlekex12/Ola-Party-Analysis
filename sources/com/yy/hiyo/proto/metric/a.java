package com.yy.hiyo.proto.metric;

import android.os.SystemClock;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2252a d = null;
    private int a;
    private long b;
    private int c;

    /* JADX INFO: renamed from: com.yy.hiyo.proto.metric.a$a, reason: collision with other inner class name */
    public static final class C2252a {
        private C2252a() {
        }

        public /* synthetic */ C2252a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C2252a(null);
    }

    public a() {
        this.c = 3;
    }

    private final void b(long r11, int r13) {
        if (r13 >= 15) goto L5;
        return;
    L5:
        long r0 = SystemClock.elapsedRealtime();
        int r2 = this.a;
        if (r2 != 0) goto L9;
        this.b = r0;
    L8:
        this.a = r2 + 1;
        return;
    L9:
        if (r2 <= r13) goto L8;
        long r4 = this.b;
        if ((r0 - r4) > 0) goto L13;
    L23:
        this.a = 1;
        this.b = r0;
        return;
    L13:
        if ((r0 - r4) >= 180000) goto L23;
        if (g.e() == true) goto L22;
        com.yy.base.metric.a r3 = com.yy.base.metric.a.p.e();
        r3.w("hagoperf");
        r3.E(String.valueOf(r11));
        r3.G(l.l());
        r3.F(l.n());
        if (l.o() == null) goto L19;
        r3.D(l.o().u());
        String r12 = l.o().j();
    L20:
        r3.C(r12);
        r3.B("heartsendmonitor");
        m.d("HeartBeatMonitor", "heart beat exception, sendTimes: " + this.a + " > " + r13 + ", stat: " + r3, new Object[0]);
        StatReporter.i(r3);
        goto L23
    L19:
        r12 = "";
        r3.D("");
        goto L20
    L22:
        throw new RuntimeException("find OnlineProto Send Frequency Exception!");
    }

    private final void c(boolean r4) {
        int r2 = 1;
        if (d1.g("heart_monitor_stat_retry", true) == true) goto L5;
        return;
    L5:
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        if (r4 == false) goto L8;
        int r5 = 1;
    L9:
        r0.y(r5);
        if (com.yy.base.g.t == true) goto L13;
        r2 = 0;
    L13:
        r0.A(r2);
        r0.B("heartsendretry");
        if (com.yy.base.g.f == false) goto L16;
        m.l("HeartBeatMonitor", "stat retry result: " + r0, new Object[0]);
    L16:
        StatReporter.i(r0);
        return;
    L8:
        r5 = 0;
        goto L9
    }

    public final int a() {
        return this.c;
    }

    public final void d(long r1, boolean r3) {
        StatReporter.h("HEART_BEAT_RESP", Long.valueOf(r1));
        if (r3 == false) goto L6;
        c(true);
        return;
    }

    public final void e(long r3) {
        b(r3, d1.l("heart_monitor_times_in_three_min", 25));
    }

    public final boolean f(int r1, @Nullable String r2, boolean r3) {
        if (r3 == false) goto L6;
        c(false);
        return false;
    L6:
        return d1.g("heart_monitor_open_retry", true);
    }
}
