package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$SelectionOverride;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3313Gb implements Parcelable.Creator<DefaultTrackSelector$SelectionOverride> {
    public C3313Gb() {
    }

    private final DefaultTrackSelector$SelectionOverride A00(Parcel r2) {
        return new DefaultTrackSelector$SelectionOverride(r2);
    }

    private final DefaultTrackSelector$SelectionOverride[] A01(int r2) {
        return new DefaultTrackSelector$SelectionOverride[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DefaultTrackSelector$SelectionOverride createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DefaultTrackSelector$SelectionOverride[] newArray(int r2) {
        return A01(r2);
    }
}
