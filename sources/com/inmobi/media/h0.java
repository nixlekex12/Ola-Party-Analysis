package com.inmobi.media;

import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 {
    public static final void a(@NotNull String r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Log.i(r1, r2);
    }

    public static final void a(@NotNull String r1, @NotNull String r2, @Nullable Throwable r3) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Log.e(r1, r2, r3);
    }
}
