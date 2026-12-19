package com.yy.hiyo.channel.plugins.radio.lunmic.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AnchorScheduleUtils {

    @NotNull
    public static final AnchorScheduleUtils a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final j d = null;

    static {
        a = new AnchorScheduleUtils();
        b = k.b(AnchorScheduleUtils$hourTimeFormat$2.INSTANCE);
        c = k.b(AnchorScheduleUtils$dateFormat$2.INSTANCE);
        d = k.b(AnchorScheduleUtils$yearFormat$2.INSTANCE);
    }

    private AnchorScheduleUtils() {
    }

    private final SimpleDateFormat c() {
        return (SimpleDateFormat) c.getValue();
    }

    private final SimpleDateFormat g() {
        return (SimpleDateFormat) b.getValue();
    }

    private final SimpleDateFormat j() {
        return (SimpleDateFormat) d.getValue();
    }

    public final long a(long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r3);
        r0.set(11, 0);
        r0.set(12, 0);
        r0.set(13, 0);
        r0.set(14, 0);
        return r0.getTimeInMillis() / ((long) 1000);
    }

    public final long b(long r3) {
        return n(r3) / ((long) 1000);
    }

    @NotNull
    public final String d(long r5) {
        SimpleDateFormat r0 = c();
        monitor-enter(r0);
        String r6 = a.c().format(Long.valueOf(r5 * ((long) 1000)));     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r6, "dateFormat.format(ts * 1000)");     // Catch: Throwable -> L7
        monitor-exit(r0);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String e(long r5) {
        SimpleDateFormat r0 = g();
        monitor-enter(r0);
        String r6 = a.g().format(Long.valueOf(r5 * ((long) 1000)));     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r6, "hourTimeFormat.format(ts * 1000)");     // Catch: Throwable -> L7
        monitor-exit(r0);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String f(long r5) {
        SimpleDateFormat r0 = g();
        monitor-enter(r0);
        String r6 = a.g().format(Long.valueOf(r5 * ((long) 1000)));     // Catch: Throwable -> L10
        if (Intrinsics.c(r6, "00:00") == false) goto L7;
        r6 = "24:00";
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, CrashHianalyticsData.TIME);     // Catch: Throwable -> L10
        monitor-exit(r0);
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.radio.lunmic.data.e h(long r4, int r6) {
        long r5 = r4 + ((long) (r6 * 1800));
        return new com.yy.hiyo.channel.plugins.radio.lunmic.data.e(r5, ((long) 1800) + r5);
    }

    @NotNull
    public final String i(long r5) {
        SimpleDateFormat r0 = j();
        monitor-enter(r0);
        String r6 = a.j().format(Long.valueOf(r5 * ((long) 1000)));     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r6, "yearFormat.format(ts * 1000)");     // Catch: Throwable -> L7
        monitor-exit(r0);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean k(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.e r6, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.e r7) {
        Intrinsics.checkNotNullParameter(r6, "left");
        Intrinsics.checkNotNullParameter(r7, "right");
        if (r6.a() > r7.a()) goto L5;
    L11:
        return false;
    L5:
        if (r6.a() >= r7.b()) goto L11;
        if (r6.b() <= r7.a()) goto L11;
        if (r6.b() >= r7.b()) goto L11;
        return true;
    }

    public final boolean l(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.e r6, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.e r7) {
        Intrinsics.checkNotNullParameter(r6, "left");
        Intrinsics.checkNotNullParameter(r7, "right");
        if (r6.a() < r7.a()) goto L7;
        if (r6.a() >= r7.b()) goto L7;
    L10:
        return true;
    L7:
        if (r6.b() > r7.a()) goto L9;
    L11:
        return false;
    L9:
        if (r6.b() > r7.b()) goto L11;
        goto L10
    }

    public final long m(long r3) {
        return n(r3) / ((long) 1000);
    }

    public final long n(long r2) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r2);
        r0.add(5, 1);
        r0.set(11, 0);
        r0.set(12, 0);
        r0.set(13, 0);
        r0.set(14, 0);
        return r0.getTimeInMillis();
    }
}
