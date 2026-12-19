package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class PrivacyUrlError extends VungleError {
    public PrivacyUrlError(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "privacyUrl");
        super(136, Sdk$SDKError.Reason.PRIVACY_URL_ERROR, "Failed to open privacy url: " + r11, null, null, null, 56, null);
    }
}
