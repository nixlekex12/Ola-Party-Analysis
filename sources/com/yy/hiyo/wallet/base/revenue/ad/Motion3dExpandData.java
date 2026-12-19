package com.yy.hiyo.wallet.base.revenue.ad;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class Motion3dExpandData extends e {

    @NotNull
    private final a ad;

    @KvoFieldAnnotation(name = "key_ad_3d_revenue_motion_count")
    private long countDownSec;
    private long countTimeSecond;

    @NotNull
    private final Reward reward;

    public Motion3dExpandData(@NotNull a r2, @NotNull Reward r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "reward");
        this.ad = r2;
        this.reward = r3;
        this.countTimeSecond = r4;
    }

    @NotNull
    public final a getAd() {
        return this.ad;
    }

    public final long getCountDownSec() {
        return this.countDownSec;
    }

    public final long getCountTimeSecond() {
        return this.countTimeSecond;
    }

    @NotNull
    public final Reward getReward() {
        return this.reward;
    }

    public final void setCountDownSec(long r1) {
        setValue("key_ad_3d_revenue_motion_count", Long.valueOf(r1));
    }

    public final void setCountTimeSecond(long r1) {
        this.countTimeSecond = r1;
    }

    @NotNull
    public String toString() {
        return "countDown = " + this.countDownSec + ", ad = " + this.ad + " , countTime = " + this.countTimeSecond;
    }
}
