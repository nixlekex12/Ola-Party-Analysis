package com.yy.hiyo.wallet.base.revenue.ad;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.ad3d.SeatStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class Seat3dExpandData extends e {

    @NotNull
    private final a ad;
    private final long seatId;

    @KvoFieldAnnotation(name = "key_ad_3d_revenue_seat_status")
    private int status;

    public Seat3dExpandData(long r2, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, "ad");
        this.seatId = r2;
        this.ad = r4;
        this.status = SeatStatus.SEAT_STATUS_NONE.getValue();
    }

    @NotNull
    public final a getAd() {
        return this.ad;
    }

    public final long getSeatId() {
        return this.seatId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int r2) {
        setValue("key_ad_3d_revenue_seat_status", Integer.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "status = " + this.status + ", seatId = " + this.seatId + ", ad = " + this.ad + ' ';
    }
}
