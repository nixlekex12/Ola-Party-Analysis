package com.vungle.ads;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AssetFailedStatusCodeError extends VungleError {
    public AssetFailedStatusCodeError(@NotNull String r11, @Nullable Integer r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        super(117, Sdk$SDKError.Reason.ASSET_FAILED_STATUS_CODE, "Asset fail to download: " + r11 + ", Error code:" + r12, r13, null, null, 48, null);
    }

    public /* synthetic */ AssetFailedStatusCodeError(String r2, Integer r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        this(r2, r3, r4);
    }
}
