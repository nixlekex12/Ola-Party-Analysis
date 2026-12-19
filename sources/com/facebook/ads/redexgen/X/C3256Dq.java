package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3256Dq {
    public final int A00;
    public final long A01;
    public final long A02;

    public C3256Dq(int r1, long r2, long r4) {
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r4;
    }

    public /* synthetic */ C3256Dq(int r1, long r2, long r4, C3255Dp r6) {
        this(r1, r2, r4);
    }

    public static C3256Dq A00(Parcel r5) {
        return new C3256Dq(r5.readInt(), r5.readLong(), r5.readLong());
    }

    public final void A01(Parcel r3) {
        r3.writeInt(this.A00);
        r3.writeLong(this.A02);
        r3.writeLong(this.A01);
    }
}
