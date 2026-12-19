package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class BV implements Parcelable.Creator<DrmInitData> {
    public BV() {
    }

    private final DrmInitData A00(Parcel r2) {
        return new DrmInitData(r2);
    }

    private final DrmInitData[] A01(int r2) {
        return new DrmInitData[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData[] newArray(int r2) {
        return A01(r2);
    }
}
