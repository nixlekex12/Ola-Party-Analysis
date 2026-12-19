package com.yy.appbase.image;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class g implements com.hiyo.hgimage.glide.j {
    public g() {
    }

    @Override // com.hiyo.hgimage.glide.j
    public void debug(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
    }

    @Override // com.hiyo.hgimage.glide.j
    public void error(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        com.yy.base.logger.m.c(r2, r3, r4, new Object[0]);
    }

    @Override // com.hiyo.hgimage.glide.j
    public void info(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        com.yy.base.logger.m.l(r2, r3, new Object[0]);
    }
}
