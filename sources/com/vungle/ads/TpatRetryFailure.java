package com.vungle.ads;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class TpatRetryFailure extends VungleError {
    public TpatRetryFailure(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        super(137, Sdk$SDKError.Reason.TPAT_RETRY_FAILED, "Pinging Tpat did not succeed during all allowed reries. Failed url is " + r11, null, null, null, 56, null);
    }
}
