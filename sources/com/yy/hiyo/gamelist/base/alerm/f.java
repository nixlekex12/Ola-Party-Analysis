package com.yy.hiyo.gamelist.base.alerm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.q1;
import com.yy.base.utils.u0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public static /* synthetic */ void a(Context r0, long r1, int r3, String r4) {
        j(r0, r1, r3, r4);
    }

    public static /* synthetic */ void b(String r0, Context r1, int r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void c(Context r0, long r1, int r3, String r4) {
        l(r0, r1, r3, r4);
    }

    private static final void e(String r3, Context r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "$action");
        Intrinsics.checkNotNullParameter(r4, "$context");
        m.l("AlarmManagerUtils", "cancelAlarm " + r3, new Object[0]);
        PendingIntent r6 = PendingIntent.getBroadcast(r4, r5, a.f(r3), u0.a.a(268435456));
        AlarmManager r7 = q1.c(r4);
        Intrinsics.checkNotNullExpressionValue(r7, "getAlarmManager(context)");
        r7.cancel(r6);
    }

    private final Intent f(String r4) {
        Intent r0 = new Intent(r4);
        r0.setComponent(new ComponentName("com.live.party", "com.yy.hiyo.module.alarm.AlarmBroadcastReceiver"));
        return r0;
    }

    private final void g(Context r6, long r7, int r9, String r10) {
        AlarmManager r1 = q1.c(r6);     // Catch: Throwable -> L8
        Intrinsics.checkNotNullExpressionValue(r1, "getAlarmManager(mContext)");     // Catch: Throwable -> L8
        if (Build.VERSION.SDK_INT < 23) goto L6;
        a.a(r1, 0, System.currentTimeMillis() + r7, PendingIntent.getBroadcast(r6, r9, f(r10), u0.a.a(134217728)));     // Catch: Throwable -> L8
    L11:
        return;
    L6:
        r1.setExact(0, System.currentTimeMillis() + r7, PendingIntent.getBroadcast(r6, r9, f(r10), u0.a.a(134217728)));     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        m.c("AlarmManagerUtils", "startAlarmEvenLowMode error", th, new Object[0]);
    }

    private final void h(Context r6, long r7, int r9, String r10) {
        AlarmManager r1 = q1.c(r6);     // Catch: Throwable -> L8
        Intrinsics.checkNotNullExpressionValue(r1, "getAlarmManager(mContext)");     // Catch: Throwable -> L8
        if (Build.VERSION.SDK_INT < 23) goto L6;
        b.a(r1, 0, System.currentTimeMillis() + r7, PendingIntent.getBroadcast(r6, r9, f(r10), u0.a.a(134217728)));     // Catch: Throwable -> L8
    L11:
        return;
    L6:
        r1.setExact(0, System.currentTimeMillis() + r7, PendingIntent.getBroadcast(r6, r9, f(r10), u0.a.a(134217728)));     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        m.c("AlarmManagerUtils", "startAlarm error", th, new Object[0]);
    }

    private static final void j(Context r7, long r8, int r10, String r11) {
        Intrinsics.checkNotNullParameter(r7, "$mContext");
        Intrinsics.checkNotNullParameter(r11, "$action");
        a.h(r7, r8, r10, r11);
    }

    private static final void l(Context r7, long r8, int r10, String r11) {
        Intrinsics.checkNotNullParameter(r7, "$mContext");
        Intrinsics.checkNotNullParameter(r11, "$action");
        a.g(r7, r8, r10, r11);
    }

    public final void d(@NotNull final Context r2, @NotNull final String r3, final int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "action");
        u.q(new d(r3, r2, r4));
    }

    public final void i(@NotNull final Context r8, @NotNull final String r9, final long r10, final int r12) {
        Intrinsics.checkNotNullParameter(r8, "mContext");
        Intrinsics.checkNotNullParameter(r9, "action");
        u.q(new e(r8, r10, r12, r9));
    }

    public final void k(@NotNull final Context r8, @NotNull final String r9, final long r10, final int r12) {
        Intrinsics.checkNotNullParameter(r8, "mContext");
        Intrinsics.checkNotNullParameter(r9, "action");
        u.q(new c(r8, r10, r12, r9));
    }
}
