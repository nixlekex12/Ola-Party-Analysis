package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class PlacementAdTypeMismatchError extends VungleError {
    public PlacementAdTypeMismatchError(@Nullable String r11) {
        super(207, Sdk$SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH, r11 + " Ad type does not match with placement type.", r11, null, null, 48, null);
    }
}
