package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InvalidWaterfallPlacementError extends VungleError {
    public InvalidWaterfallPlacementError(@Nullable String r11) {
        super(222, Sdk$SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID, r11 + " header bidding status does not match with loadAd parameters", r11, null, null, 48, null);
    }
}
