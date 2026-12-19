package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.matchpoint.ERainType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class PkLuckBagDefend extends PkLuckBag {
    private final int duration;

    @NotNull
    private final PkLuckBagVipUser vip;

    public PkLuckBagDefend(int r3, @NotNull PkLuckBagVipUser r4) {
        Intrinsics.checkNotNullParameter(r4, "vip");
        super(r3, ERainType.RAIN_LUCKY_BAG_DEFEND.getValue(), r4, null);
        this.duration = r3;
        this.vip = r4;
    }

    public static /* synthetic */ PkLuckBagDefend copy$default(PkLuckBagDefend r0, int r1, PkLuckBagVipUser r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.duration;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.vip;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.duration;
    }

    @NotNull
    public final PkLuckBagVipUser component2() {
        return this.vip;
    }

    @NotNull
    public final PkLuckBagDefend copy(int r2, @NotNull PkLuckBagVipUser r3) {
        Intrinsics.checkNotNullParameter(r3, "vip");
        return new PkLuckBagDefend(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkLuckBagDefend) == true) goto L8;
        return false;
    L8:
        PkLuckBagDefend r6 = (PkLuckBagDefend) r5;
        if (this.duration == r6.duration) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.vip, r6.vip) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.yy.hiyo.tools.revenue.point.PkLuckBag
    public int getDuration() {
        return this.duration;
    }

    @Override // com.yy.hiyo.tools.revenue.point.PkLuckBag
    @NotNull
    public PkLuckBagVipUser getVip() {
        return this.vip;
    }

    public int hashCode() {
        return (this.duration * 31) + this.vip.hashCode();
    }

    @NotNull
    public String toString() {
        return "PkLuckBagDefend(duration=" + this.duration + ", vip=" + this.vip + ')';
    }
}
