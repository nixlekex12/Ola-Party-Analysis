package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class j {

    @NotNull
    private final Handler handler;

    public j() {
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final long calculateTime(long r3) {
        return SystemClock.uptimeMillis() + r3;
    }

    public final void cancel(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.handler.removeCallbacksAndMessages(r2);
    }

    public final void cancelAll() {
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void schedule(@NotNull Runnable r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        this.handler.postAtTime(r2, calculateTime(r3));
    }

    public final void schedule(@NotNull Runnable r2, @NotNull String r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        this.handler.postAtTime(r2, r3, calculateTime(r4));
    }
}
