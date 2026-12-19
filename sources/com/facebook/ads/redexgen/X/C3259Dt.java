package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3259Dt {
    public final int A00;
    public final long A01;

    public C3259Dt(int r1, long r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public /* synthetic */ C3259Dt(int r1, long r2, C3258Ds r4) {
        this(r1, r2);
    }

    public static C3259Dt A00(Parcel r4) {
        return new C3259Dt(r4.readInt(), r4.readLong());
    }

    public static /* synthetic */ C3259Dt A01(Parcel r0) {
        return A00(r0);
    }

    private void A02(Parcel r3) {
        r3.writeInt(this.A00);
        r3.writeLong(this.A01);
    }

    public static /* synthetic */ void A03(C3259Dt r0, Parcel r1) {
        r0.A02(r1);
    }
}
