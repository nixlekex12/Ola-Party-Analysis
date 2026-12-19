package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class UnknownExceptionCode extends VungleError {
    public UnknownExceptionCode(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "errorMessage");
        super(10048, Sdk$SDKError.Reason.UNKNOWN_ERROR, r11, null, null, null, 56, null);
    }
}
