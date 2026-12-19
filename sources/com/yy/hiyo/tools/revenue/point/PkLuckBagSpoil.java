package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class PkLuckBagSpoil extends PkLuckBag {
    private final int duration;
    private final int rainType;

    @NotNull
    private final PkLuckBagVipUser vip;

    public PkLuckBagSpoil(int r2, @NotNull PkLuckBagVipUser r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "vip");
        super(r2, r4, r3, null);
        this.duration = r2;
        this.vip = r3;
        this.rainType = r4;
    }

    public static /* synthetic */ PkLuckBagSpoil copy$default(PkLuckBagSpoil r0, int r1, PkLuckBagVipUser r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.duration;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.vip;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.rainType;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.duration;
    }

    @NotNull
    public final PkLuckBagVipUser component2() {
        return this.vip;
    }

    public final int component3() {
        return this.rainType;
    }

    @NotNull
    public final PkLuckBagSpoil copy(int r2, @NotNull PkLuckBagVipUser r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "vip");
        return new PkLuckBagSpoil(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkLuckBagSpoil) == true) goto L8;
        return false;
    L8:
        PkLuckBagSpoil r6 = (PkLuckBagSpoil) r5;
        if (this.duration == r6.duration) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.vip, r6.vip) == true) goto L15;
        return false;
    L15:
        if (this.rainType == r6.rainType) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // com.yy.hiyo.tools.revenue.point.PkLuckBag
    public int getDuration() {
        return this.duration;
    }

    @Override // com.yy.hiyo.tools.revenue.point.PkLuckBag
    public int getRainType() {
        return this.rainType;
    }

    @Override // com.yy.hiyo.tools.revenue.point.PkLuckBag
    @NotNull
    public PkLuckBagVipUser getVip() {
        return this.vip;
    }

    public int hashCode() {
        return (((this.duration * 31) + this.vip.hashCode()) * 31) + this.rainType;
    }

    @NotNull
    public String toString() {
        return "PkLuckBagSpoil(duration=" + this.duration + ", vip=" + this.vip + ", rainType=" + this.rainType + ')';
    }
}
