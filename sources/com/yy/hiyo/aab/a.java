package com.yy.hiyo.aab;

import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "format");
        Log.e("DFM-" + r2, r3);
        m.d("DFM-" + r2, r3, new Object[0]);
    }

    @JvmStatic
    public static final void b(@NotNull String r4, @NotNull String r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r5, "format");
        Intrinsics.checkNotNullParameter(r6, "args");
        d0 r2 = d0.a;     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Object[] r3 = Arrays.copyOf(r6, r6.length);     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        String r7 = String.format(r5, Arrays.copyOf(r3, r3.length));     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Log.e("DFM-" + r4, r7);     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
    L8:
        m.d("DFM-" + r4, r5, new Object[]{r6});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        return;
    L7:
        Log.e("DFM-" + r4, r5);     // Catch: Exception -> L5
        goto L8
    }

    @JvmStatic
    public static final void c(@NotNull String r4, @NotNull String r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r5, "format");
        Intrinsics.checkNotNullParameter(r6, "args");
        d0 r2 = d0.a;     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Object[] r3 = Arrays.copyOf(r6, r6.length);     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        String r7 = String.format(r5, Arrays.copyOf(r3, r3.length));     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Log.i("DFM-" + r4, r7);     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
    L8:
        m.l("DFM-" + r4, r5, new Object[]{r6});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        return;
    L7:
        Log.i("DFM-" + r4, r5);     // Catch: Exception -> L5
        goto L8
    }

    @JvmStatic
    public static final void d(@NotNull String r4, @NotNull String r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r5, "format");
        Intrinsics.checkNotNullParameter(r6, "args");
        d0 r2 = d0.a;     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Object[] r3 = Arrays.copyOf(r6, r6.length);     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        String r7 = String.format(r5, Arrays.copyOf(r3, r3.length));     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
        Log.w("DFM-" + r4, r7);     // Catch: Exception -> L5 MissingFormatArgumentException -> L7
    L8:
        m.w("DFM-" + r4, r5, new Object[]{r6});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        return;
    L7:
        Log.w("DFM-" + r4, r5);     // Catch: Exception -> L5
        goto L8
    }
}
