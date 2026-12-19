package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.InternalFrame;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Dk implements Parcelable.Creator<InternalFrame> {
    public Dk() {
    }

    private final InternalFrame A00(Parcel r2) {
        return new InternalFrame(r2);
    }

    private final InternalFrame[] A01(int r2) {
        return new InternalFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ InternalFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ InternalFrame[] newArray(int r2) {
        return A01(r2);
    }
}
