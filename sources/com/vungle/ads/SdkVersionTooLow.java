package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class SdkVersionTooLow extends VungleError {
    public SdkVersionTooLow() {
        super(10035, Sdk$SDKError.Reason.API_REQUEST_ERROR, "Config: SDK is supported only for API versions 21 and above", null, null, null, 56, null);
    }
}
