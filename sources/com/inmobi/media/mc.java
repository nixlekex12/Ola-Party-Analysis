package com.inmobi.media;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class mc implements lc {

    @NotNull
    public final rb a;

    public mc(@NotNull rb r2) {
        Intrinsics.checkNotNullParameter(r2, "remoteLogger");
        this.a = r2;
    }

    @Override // com.inmobi.media.lc
    public void a() {
        this.a.b();
    }

    @Override // com.inmobi.media.lc
    public void a(@NotNull i7 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "logLevel");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        this.a.a(r2, r3, r4);
    }
}
