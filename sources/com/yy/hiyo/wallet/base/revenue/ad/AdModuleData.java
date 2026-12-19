package com.yy.hiyo.wallet.base.revenue.ad;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AdModuleData extends e {

    @KvoFieldAnnotation(name = "key_ad_3d_revenue_motion")
    @NotNull
    private List<Motion3dExpandData> motions;

    @KvoFieldAnnotation(name = "key_ad_3d_revenue_seat")
    @NotNull
    private List<Seat3dExpandData> seats;
    private long updateTimeMillis;

    public AdModuleData() {
        this.seats = new ArrayList();
        this.motions = new ArrayList();
    }

    public final void clear() {
        this.seats.clear();
        this.motions.clear();
        this.updateTimeMillis = 0;
    }

    @NotNull
    public final List<Motion3dExpandData> getMotions() {
        return this.motions;
    }

    @NotNull
    public final List<Seat3dExpandData> getSeats() {
        return this.seats;
    }

    public final long getUpdateTimeMillis() {
        return this.updateTimeMillis;
    }

    public final void setMotions(@NotNull List<Motion3dExpandData> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_ad_3d_revenue_motion", r2);
    }

    public final void setSeats(@NotNull List<Seat3dExpandData> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_ad_3d_revenue_seat", r2);
    }

    public final void setUpdateTimeMillis(long r1) {
        this.updateTimeMillis = r1;
    }

    @NotNull
    public String toString() {
        return "seats = " + this.seats + ", motions = " + this.motions + ' ';
    }
}
