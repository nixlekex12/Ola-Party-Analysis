package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.BinaryFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3247Dd implements Parcelable.Creator<BinaryFrame> {
    public C3247Dd() {
    }

    private final BinaryFrame A00(Parcel r2) {
        return new BinaryFrame(r2);
    }

    private final BinaryFrame[] A01(int r2) {
        return new BinaryFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ BinaryFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ BinaryFrame[] newArray(int r2) {
        return A01(r2);
    }
}
