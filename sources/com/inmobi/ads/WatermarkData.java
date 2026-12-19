package com.inmobi.ads;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class WatermarkData {
    private float alpha;

    @NotNull
    private final String watermarkBase64EncodedString;

    public WatermarkData(@NotNull String r2, float r3) {
        Intrinsics.checkNotNullParameter(r2, "watermarkBase64EncodedString");
        this.watermarkBase64EncodedString = r2;
        this.alpha = r3;
    }

    public /* synthetic */ WatermarkData(String r1, float r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 1.0f;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ WatermarkData copy$default(WatermarkData r0, String r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.watermarkBase64EncodedString;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.alpha;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.watermarkBase64EncodedString;
    }

    public final float component2() {
        return this.alpha;
    }

    @NotNull
    public final WatermarkData copy(@NotNull String r2, float r3) {
        Intrinsics.checkNotNullParameter(r2, "watermarkBase64EncodedString");
        return new WatermarkData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof WatermarkData) == true) goto L8;
        return false;
    L8:
        WatermarkData r6 = (WatermarkData) r5;
        if (Intrinsics.c(this.watermarkBase64EncodedString, r6.watermarkBase64EncodedString) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(Float.valueOf(this.alpha), Float.valueOf(r6.alpha)) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    @NotNull
    public final String getWatermarkBase64EncodedString() {
        return this.watermarkBase64EncodedString;
    }

    public int hashCode() {
        return (this.watermarkBase64EncodedString.hashCode() * 31) + Float.floatToIntBits(this.alpha);
    }

    public final void setAlpha(float r1) {
        this.alpha = r1;
    }

    @NotNull
    public String toString() {
        return "WatermarkData(watermarkBase64EncodedString=" + this.watermarkBase64EncodedString + ", alpha=" + this.alpha + ')';
    }
}
