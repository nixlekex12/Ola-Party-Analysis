package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3252Dm implements Parcelable.Creator<TextInformationFrame> {
    public C3252Dm() {
    }

    private final TextInformationFrame A00(Parcel r2) {
        return new TextInformationFrame(r2);
    }

    private final TextInformationFrame[] A01(int r2) {
        return new TextInformationFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TextInformationFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TextInformationFrame[] newArray(int r2) {
        return A01(r2);
    }
}
