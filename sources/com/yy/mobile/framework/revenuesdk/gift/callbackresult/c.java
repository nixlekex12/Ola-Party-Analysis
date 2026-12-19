package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {
    @NotNull
    public static final GetPropsPartsResult.PartStatus a(int r2) {
        GetPropsPartsResult.PartStatus r0 = GetPropsPartsResult.PartStatus.VISIBLE;
        if (r2 != r0.getValue()) goto L6;
        return r0;
    L6:
        return GetPropsPartsResult.PartStatus.UNKNOWN;
    }

    @NotNull
    public static final GetPropsPartsResult.PartType b(int r2) {
        GetPropsPartsResult.PartType r0 = GetPropsPartsResult.PartType.BACKGROUND;
        if (r2 == r0.getValue()) goto L10;
        GetPropsPartsResult.PartType r1 = GetPropsPartsResult.PartType.NEW_BACKGROUND;
        if (r2 != r1.getValue()) goto L9;
        return r1;
    L9:
        return GetPropsPartsResult.PartType.UNKNOWN;
    L10:
        return r0;
    }
}
