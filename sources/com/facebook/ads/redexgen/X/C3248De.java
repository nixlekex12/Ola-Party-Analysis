package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.De, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3248De implements Parcelable.Creator<ChapterFrame> {
    public C3248De() {
    }

    private final ChapterFrame A00(Parcel r2) {
        return new ChapterFrame(r2);
    }

    private final ChapterFrame[] A01(int r2) {
        return new ChapterFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterFrame[] newArray(int r2) {
        return A01(r2);
    }
}
