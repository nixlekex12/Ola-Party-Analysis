package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AdRetryActiveError extends VungleError {
    public AdRetryActiveError() {
        super(10014, Sdk$SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER, "Ads: Server Retry Error active", null, null, null, 56, null);
    }
}
