package com.hiyo.gamebase.log;

import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static ILogger b;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "args");
        a r0 = a;
        r0.f(3, r2, r0.d(r3, Arrays.copyOf(r4, r4.length)));
    }

    @JvmStatic
    public static final void b(@NotNull String r3, @NotNull String r4, @Nullable Throwable r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r6, "args");
        if (r5 != null) goto L5;
        a r7 = a;
        r7.f(6, r3, r7.d(r4, Arrays.copyOf(r6, r6.length)));
        return;
    L5:
        a r1 = a;
        r1.g(6, r3, r1.d(r4, Arrays.copyOf(r6, r6.length)), r5);
    }

    @JvmStatic
    public static final void c(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "args");
        a r0 = a;
        r0.f(6, r2, r0.d(r3, Arrays.copyOf(r4, r4.length)));
    }

    private final String d(String r3, Object... r4) {
        if (r4 != null) goto L13;
    L11:
        return r3;
    L13:
        if (r4.length != 0) goto L6;
        boolean r0 = true;
    L8:
        if ((!r0) == false) goto L11;
        d0 r1 = d0.a;     // Catch: Throwable -> L12
        Object[] r5 = Arrays.copyOf(r4, r4.length);     // Catch: Throwable -> L12
        String r6 = String.format(r3, Arrays.copyOf(r5, r5.length));     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L12
        return r6;
    L6:
        r0 = false;
        goto L8
    }

    @JvmStatic
    public static final void e(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "args");
        a r0 = a;
        r0.f(4, r2, r0.d(r3, Arrays.copyOf(r4, r4.length)));
    }

    private final void f(int r3, String r4, String r5) {
        ILogger r0 = b;
        if (r0 != null) goto L5;
        Unit r1 = null;
    L6:
        if (r1 != null) goto L9;
        h(r3, r4, r5, null);
        return;
    L9:
        return;
    L5:
        r0.onMessage(r3, r4, r5);
        r1 = Unit.a;
        goto L6
    }

    private final void g(int r2, String r3, String r4, Throwable r5) {
        ILogger r0 = b;
        if (r0 != null) goto L5;
        Unit r1 = null;
    L6:
        if (r1 != null) goto L9;
        h(r2, r3, r4, r5);
        return;
    L9:
        return;
    L5:
        r0.onMessage(r2, r3, r4, r5);
        r1 = Unit.a;
        goto L6
    }

    private final void h(int r2, String r3, String r4, Throwable r5) {
        if (r2 != 4) goto L5;
        Log.i(r3, r4);
        return;
    L5:
        if (r2 != 5) goto L7;
        Log.w(r3, r4);
        return;
    L7:
        if (r2 != 6) goto L15;
        Log.e(r3, r4, r5);
        return;
    }

    public final void i(@NotNull ILogger r2) {
        Intrinsics.checkNotNullParameter(r2, "logger");
        b = r2;
    }
}
