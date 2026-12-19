package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class DT implements Parcelable.Creator<Metadata> {
    public DT() {
    }

    private final Metadata A00(Parcel r2) {
        return new Metadata(r2);
    }

    private final Metadata[] A01(int r2) {
        return new Metadata[0];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Metadata createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Metadata[] newArray(int r2) {
        return A01(r2);
    }
}
