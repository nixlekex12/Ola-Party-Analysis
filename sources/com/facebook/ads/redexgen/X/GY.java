package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class GY implements Parcelable.Creator<DefaultTrackSelector$Parameters> {
    public GY() {
    }

    private final DefaultTrackSelector$Parameters A00(Parcel r2) {
        return new DefaultTrackSelector$Parameters(r2);
    }

    private final DefaultTrackSelector$Parameters[] A01(int r2) {
        return new DefaultTrackSelector$Parameters[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DefaultTrackSelector$Parameters createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DefaultTrackSelector$Parameters[] newArray(int r2) {
        return A01(r2);
    }
}
