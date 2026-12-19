package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AdExpiredOnPlayError extends VungleError {
    public AdExpiredOnPlayError() {
        super(307, Sdk$SDKError.Reason.AD_EXPIRED_ON_PLAY, "Ad expired upon playback request", null, null, null, 56, null);
    }
}
