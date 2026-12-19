package com.hiyo.kmm.feedback;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c implements i {
    public c() {
    }

    @Override // com.hiyo.kmm.feedback.i
    public void debug(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
    }

    @Override // com.hiyo.kmm.feedback.i
    public void error(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
    }

    @Override // com.hiyo.kmm.feedback.i
    public void info(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
    }

    @Override // com.hiyo.kmm.feedback.i
    public void warn(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
    }
}
