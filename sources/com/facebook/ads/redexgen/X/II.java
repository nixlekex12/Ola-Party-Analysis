package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.ColorInfo;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class II implements Parcelable.Creator<ColorInfo> {
    public II() {
    }

    private final ColorInfo A00(Parcel r2) {
        return new ColorInfo(r2);
    }

    private final ColorInfo[] A01(int r2) {
        return new ColorInfo[0];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ColorInfo createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ColorInfo[] newArray(int r2) {
        return A01(r2);
    }
}
