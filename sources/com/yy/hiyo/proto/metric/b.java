package com.yy.hiyo.proto.metric;

import com.joyy.hagorpc.z;
import com.yy.base.env.l;
import com.yy.base.env.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.utils.g;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    private final boolean k(String r8) {
        if (Intrinsics.c("ikxd_gameproxy_d", r8) == false) goto L6;
        return false;
    L6:
        if (g.e() == false) goto L9;
        return true;
    L9:
        com.yy.base.iboss.a r9 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "total_switch", null, 4, null));
        if (r9 == null) goto L15;
        Object r10 = r9.a();
        if ((r10 instanceof Boolean) == true) goto L14;
        return false;
    L14:
        return ((Boolean) r10).booleanValue();
    L15:
        return false;
    }

    public final boolean a(@NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "sname");
        if (k(r6) == true) goto L5;
        return false;
    L5:
        com.yy.base.iboss.a r8 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "can_batch", j0.k(new Pair[]{new Pair("sname", r6), new Pair("uri", Integer.valueOf(r7))})));
        if (r8 == null) goto L11;
        if ((r8.a() instanceof Boolean) == false) goto L11;
        Object r9 = r8.a();
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r9).booleanValue();
    L11:
        return g.e();
    }

    public final boolean b(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "sname");
        com.yy.base.iboss.a r7 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "can_replace", j0.k(new Pair[]{new Pair("sname", r5), new Pair("uri", Integer.valueOf(r6))})));
        if (r7 != null) goto L5;
        return false;
    L5:
        if ((r7.a() instanceof Boolean) == false) goto L9;
        Object r8 = r7.a();
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r8).booleanValue();
    L9:
        return false;
    }

    public final int c(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "sname");
        if (g.e() == false) goto L6;
        return 5;
    L6:
        com.yy.base.iboss.a r8 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "cache_num", null, 4, null));
        if (r8 != null) goto L9;
    L11:
        return 0;
    L9:
        if ((r8.a() instanceof Integer) == false) goto L11;
        Object r9 = r8.a();
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) r9).intValue();
    }

    public final int d(@NotNull String r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "sname");
        if (k(r7) == true) goto L5;
        return Integer.MAX_VALUE;
    L5:
        com.yy.base.iboss.a r9 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "force_clear_threshold", j0.k(new Pair[]{new Pair("sname", r7), new Pair("uri", Integer.valueOf(r8))})));
        if (r9 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        if ((r9.a() instanceof Integer) == false) goto L12;
        Object r10 = r9.a();
        Intrinsics.f(r10, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) r10).intValue();
    L12:
        return Integer.MAX_VALUE;
    }

    public final long e(@NotNull String r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "sname");
        if (k(r8) == true) goto L5;
        return 0;
    L5:
        com.yy.base.iboss.a r10 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "frequency_time", j0.k(new Pair[]{new Pair("sname", r8), new Pair("uri", Integer.valueOf(r9))})));
        if (r10 != null) goto L8;
    L10:
        long r11 = 0;
    L12:
        if (r11 > 0) goto L17;
        if (g.e() == false) goto L18;
        return 200;
    L18:
        return 0;
    L17:
        return r11;
    L8:
        if ((r10.a() instanceof Long) == false) goto L10;
        Object r12 = r10.a();
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.Long");
        r11 = ((Long) r12).longValue();
        goto L12
    }

    @NotNull
    public final List<z> f(@NotNull List<z> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        return r2;
    }

    public final boolean g(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "sname");
        boolean r2 = false;
        if (k(r5) == true) goto L5;
        return false;
    L5:
        com.yy.base.iboss.a r6 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "frequency_limit", j0.e(new Pair("sname", r5))));
        if (r6 != null) goto L8;
    L10:
        if (r2 == false) goto L13;
        return true;
    L13:
        return g.e();
    L8:
        if ((r6.a() instanceof Boolean) == false) goto L10;
        Object r7 = r6.a();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Boolean");
        r2 = ((Boolean) r7).booleanValue();
        goto L10
    }

    public final boolean h(@NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "sname");
        if (k(r6) == true) goto L5;
        return false;
    L5:
        com.yy.base.iboss.a r8 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "frequency_limit", j0.k(new Pair[]{new Pair("sname", r6), new Pair("uri", Integer.valueOf(r7))})));
        if (r8 != null) goto L8;
        return false;
    L8:
        if ((r8.a() instanceof Boolean) == false) goto L12;
        Object r9 = r8.a();
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r9).booleanValue();
    L12:
        return false;
    }

    public final boolean i() {
        com.yy.base.iboss.a r0 = StatReporter.j(new com.yy.base.iboss.b("notify_frequency_config", "stat_switch", null, 4, null));
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
    L11:
        return true;
    L10:
        if (g.e() == true) goto L11;
        return false;
    L5:
        if ((r0.a() instanceof Boolean) == false) goto L7;
        Object r2 = r0.a();
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Boolean");
        r1 = ((Boolean) r2).booleanValue();
        goto L8
    }

    public final void j(long r3, @NotNull String r5, int r6, @NotNull List<Integer> r7) {
        Intrinsics.checkNotNullParameter(r5, "sname");
        Intrinsics.checkNotNullParameter(r7, "uriList");
        if (i() == true) goto L5;
        return;
    L5:
        if (l.T == false) goto L7;
        return;
    L7:
        if (m.d == false) goto L9;
        return;
    L9:
        if (m.a == false) goto L11;
        return;
    L11:
        if (com.yy.base.g.f == true) goto L22;
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.y(Integer.valueOf(r6));
        r0.E(r5);
        r0.G(r7.toString());
        r0.F(String.valueOf(r3));
        r0.D(l.l());
        r0.B("notify_frequency_control");
        if (com.yy.base.g.f == false) goto L16;
        com.yy.base.logger.m.l("RPCNotifyMonitor", "stat frequency cache: " + r0, new Object[0]);
    L16:
        StatReporter.i(r0);
        return;
    }
}
