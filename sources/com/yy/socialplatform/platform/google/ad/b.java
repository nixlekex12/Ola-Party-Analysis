package com.yy.socialplatform.platform.google.ad;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class b implements com.yy.socialplatformbase.callback.a {

    @NotNull
    private final String a;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
    }

    @Override // com.yy.socialplatformbase.callback.e
    public void onError(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.d("FTAdvGoogle.GoogleNativeAdManager", "onError: " + this.a + ", " + r3 + ", " + r4, new Object[0]);
    }
}
