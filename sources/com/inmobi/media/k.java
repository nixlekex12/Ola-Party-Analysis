package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k<T> {
    public k() {
    }

    public void onAdClicked(T r1, @NotNull Map<Object, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
    }

    public void onAdFetchSuccessful(T r1, @NotNull AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
    }

    public void onAdImpression(T r1) {
    }

    public void onAdLoadFailed(T r1, @NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        Intrinsics.checkNotNullExpressionValue(k.class.getSimpleName(), "AdEventListener::class.java.simpleName");
    }

    public void onAdLoadSucceeded(T r1, @NotNull AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
    }

    public void onImraidLog(T r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    public void onRequestPayloadCreated(@Nullable byte[] r1) {
    }

    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
    }
}
