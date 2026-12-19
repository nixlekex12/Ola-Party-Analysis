package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class FJ implements Parcelable.Creator<TrackGroup> {
    public FJ() {
    }

    private final TrackGroup A00(Parcel r2) {
        return new TrackGroup(r2);
    }

    private final TrackGroup[] A01(int r2) {
        return new TrackGroup[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TrackGroup createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TrackGroup[] newArray(int r2) {
        return A01(r2);
    }
}
