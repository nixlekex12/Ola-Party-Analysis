package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class BW implements Parcelable.Creator<DrmInitData.SchemeData> {
    public BW() {
    }

    private final DrmInitData.SchemeData A00(Parcel r2) {
        return new DrmInitData.SchemeData(r2);
    }

    private final DrmInitData.SchemeData[] A01(int r2) {
        return new DrmInitData.SchemeData[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData.SchemeData createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData.SchemeData[] newArray(int r2) {
        return A01(r2);
    }
}
