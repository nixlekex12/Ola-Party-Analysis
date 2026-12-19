package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.PrivFrame;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Dl implements Parcelable.Creator<PrivFrame> {
    public Dl() {
    }

    private final PrivFrame A00(Parcel r2) {
        return new PrivFrame(r2);
    }

    private final PrivFrame[] A01(int r2) {
        return new PrivFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivFrame[] newArray(int r2) {
        return A01(r2);
    }
}
