package tv.athena.live.player.statistics;

import android.text.TextUtils;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.player.statistics.threadpool.f;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class StatisticsReport {
    private static final String c = null;

    @NotNull
    private static final j d = null;
    public static final a e = null;
    private tv.athena.live.player.statistics.http.b a;
    private boolean b;

    @Metadata
    public static final class a {
        static final /* synthetic */ l[] a = null;

        static {
            a = new l[]{z.i(new PropertyReference1Impl(z.b(a.class), "instance", "getInstance()Ltv/athena/live/player/statistics/StatisticsReport;"))};
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final StatisticsReport a() {
            j r0 = StatisticsReport.a();
            l r1 = a[0];
            return (StatisticsReport) r0.getValue();
        }
    }

    @Metadata
    static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ StatisticsReport b;

        b(String r1, StatisticsReport r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.player.statistics.http.b r0 = StatisticsReport.b(this.b);
            if (r0 == null) goto L6;
            r0.g(this.a);
            return;
        }
    }

    static {
        e = new a(null);
        String r0 = StatisticsReport.class.getSimpleName();
        Intrinsics.d(r0, "StatisticsReport::class.java.simpleName");
        c = r0;
        d = k.a(LazyThreadSafetyMode.SYNCHRONIZED, StatisticsReport$Companion$instance$2.INSTANCE);
    }

    private StatisticsReport() {
        this.a = new tv.athena.live.player.statistics.http.b();
    }

    public /* synthetic */ StatisticsReport(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ j a() {
        return d;
    }

    public static final /* synthetic */ tv.athena.live.player.statistics.http.b b(StatisticsReport r0) {
        return r0.a;
    }

    public final void c(@Nullable Runnable r2) {
        if (r2 == null) goto L8;
        f r0 = f.j.a();
        if (r0 == null) goto L6;
        r0.c(r2);
    L6:
        tv.athena.live.utils.a.f(c, "doReport runnable--------------");
        return;
    }

    public final void d(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        tv.athena.live.utils.a.c(c, "context is empty");
        return;
    L6:
        if (r3 == null) goto L11;
        f r0 = f.j.a();
        if (r0 == null) goto L12;
        r0.c(new b(r3, this));
        return;
    L12:
        return;
    }

    public final void e(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        tv.athena.live.utils.a.c(c, "context is empty");
        return;
    L6:
        if (r2 == null) goto L11;
        tv.athena.live.player.statistics.http.b r0 = this.a;
        if (r0 == null) goto L12;
        r0.g(r2);
        return;
    L12:
        return;
    }

    public final boolean f() {
        return this.b;
    }
}
