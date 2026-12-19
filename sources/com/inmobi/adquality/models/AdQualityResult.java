package com.inmobi.adquality.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class AdQualityResult {

    @NotNull
    private final String beaconUrl;

    @Nullable
    private String extras;

    @NotNull
    private String imageLocation;

    @Nullable
    private String sdkModelResult;

    public AdQualityResult(@NotNull String r2, @Nullable String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "imageLocation");
        Intrinsics.checkNotNullParameter(r4, "beaconUrl");
        this.imageLocation = r2;
        this.sdkModelResult = r3;
        this.beaconUrl = r4;
        this.extras = r5;
    }

    public /* synthetic */ AdQualityResult(String r1, String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ AdQualityResult copy$default(AdQualityResult r0, String r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.imageLocation;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.sdkModelResult;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.beaconUrl;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.extras;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.imageLocation;
    }

    @Nullable
    public final String component2() {
        return this.sdkModelResult;
    }

    @NotNull
    public final String component3() {
        return this.beaconUrl;
    }

    @Nullable
    public final String component4() {
        return this.extras;
    }

    @NotNull
    public final AdQualityResult copy(@NotNull String r2, @Nullable String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "imageLocation");
        Intrinsics.checkNotNullParameter(r4, "beaconUrl");
        return new AdQualityResult(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdQualityResult) == true) goto L8;
        return false;
    L8:
        AdQualityResult r6 = (AdQualityResult) r5;
        if (Intrinsics.c(this.imageLocation, r6.imageLocation) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.sdkModelResult, r6.sdkModelResult) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.beaconUrl, r6.beaconUrl) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.extras, r6.extras) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getBeaconUrl() {
        return this.beaconUrl;
    }

    @Nullable
    public final String getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getImageLocation() {
        return this.imageLocation;
    }

    @Nullable
    public final String getSdkModelResult() {
        return this.sdkModelResult;
    }

    public int hashCode() {
        int r0 = this.imageLocation.hashCode() * 31;
        String r1 = this.sdkModelResult;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((r0 + r3) * 31) + this.beaconUrl.hashCode()) * 31;
        String r5 = this.extras;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final void setExtras(@Nullable String r1) {
        this.extras = r1;
    }

    public final void setImageLocation(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.imageLocation = r2;
    }

    public final void setSdkModelResult(@Nullable String r1) {
        this.sdkModelResult = r1;
    }

    @NotNull
    public String toString() {
        return "AdQualityResult(imageLocation=" + this.imageLocation + ", sdkModelResult=" + this.sdkModelResult + ", beaconUrl=" + this.beaconUrl + ", extras=" + this.extras + ')';
    }
}
