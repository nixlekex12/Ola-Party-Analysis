package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.UrlLinkFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3253Dn implements Parcelable.Creator<UrlLinkFrame> {
    public C3253Dn() {
    }

    private final UrlLinkFrame A00(Parcel r2) {
        return new UrlLinkFrame(r2);
    }

    private final UrlLinkFrame[] A01(int r2) {
        return new UrlLinkFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UrlLinkFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UrlLinkFrame[] newArray(int r2) {
        return A01(r2);
    }
}
