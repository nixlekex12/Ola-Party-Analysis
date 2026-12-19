package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3246Dc implements Parcelable.Creator<ApicFrame> {
    public C3246Dc() {
    }

    private final ApicFrame A00(Parcel r2) {
        return new ApicFrame(r2);
    }

    private final ApicFrame[] A01(int r2) {
        return new ApicFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ApicFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ApicFrame[] newArray(int r2) {
        return A01(r2);
    }
}
