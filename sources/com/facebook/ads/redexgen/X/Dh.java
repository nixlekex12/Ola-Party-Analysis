package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.GeobFrame;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Dh implements Parcelable.Creator<GeobFrame> {
    public Dh() {
    }

    private final GeobFrame A00(Parcel r2) {
        return new GeobFrame(r2);
    }

    private final GeobFrame[] A01(int r2) {
        return new GeobFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GeobFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GeobFrame[] newArray(int r2) {
        return A01(r2);
    }
}
