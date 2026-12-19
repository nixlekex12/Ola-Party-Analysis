package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class FL implements Parcelable.Creator<TrackGroupArray> {
    public FL() {
    }

    private final TrackGroupArray A00(Parcel r2) {
        return new TrackGroupArray(r2);
    }

    private final TrackGroupArray[] A01(int r2) {
        return new TrackGroupArray[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TrackGroupArray createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TrackGroupArray[] newArray(int r2) {
        return A01(r2);
    }
}
