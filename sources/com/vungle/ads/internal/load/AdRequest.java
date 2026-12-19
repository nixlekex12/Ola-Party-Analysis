package com.vungle.ads.internal.load;

import com.vungle.ads.b1;
import com.vungle.ads.internal.model.BidPayload;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AdRequest implements Serializable {

    @Nullable
    private final BidPayload adMarkup;

    @NotNull
    private final com.vungle.ads.internal.model.i placement;

    @Nullable
    private final b1 requestAdSize;

    public AdRequest(@NotNull com.vungle.ads.internal.model.i r2, @Nullable BidPayload r3, @Nullable b1 r4) {
        Intrinsics.checkNotNullParameter(r2, "placement");
        this.placement = r2;
        this.adMarkup = r3;
        this.requestAdSize = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (Intrinsics.c(AdRequest.class, r5.getClass()) == false) goto L23;
        AdRequest r6 = (AdRequest) r5;
        if (Intrinsics.c(this.placement.getReferenceId(), r6.placement.getReferenceId()) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.requestAdSize, r6.requestAdSize) == true) goto L16;
        return false;
    L16:
        BidPayload r2 = this.adMarkup;
        BidPayload r7 = r6.adMarkup;
        if (r2 != null) goto L24;
        if (r7 == null) goto L25;
        return false;
    L25:
        return true;
    L24:
        return Intrinsics.c(r2, r7);
    }

    @Nullable
    public final BidPayload getAdMarkup() {
        return this.adMarkup;
    }

    @NotNull
    public final com.vungle.ads.internal.model.i getPlacement() {
        return this.placement;
    }

    @Nullable
    public final b1 getRequestAdSize() {
        return this.requestAdSize;
    }

    public int hashCode() {
        int r0 = this.placement.getReferenceId().hashCode() * 31;
        b1 r1 = this.requestAdSize;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        BidPayload r5 = this.adMarkup;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return r4 + r2;
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "AdRequest{placementId='" + this.placement.getReferenceId() + "', adMarkup=" + this.adMarkup + ", requestAdSize=" + this.requestAdSize + '}';
    }
}
