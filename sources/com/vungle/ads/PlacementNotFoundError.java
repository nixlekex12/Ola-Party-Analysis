package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class PlacementNotFoundError extends VungleError {
    public PlacementNotFoundError(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "placementId");
        super(201, Sdk$SDKError.Reason.INVALID_PLACEMENT_ID, "Placement '" + r11 + "' is invalid", r11, null, null, 48, null);
    }
}
