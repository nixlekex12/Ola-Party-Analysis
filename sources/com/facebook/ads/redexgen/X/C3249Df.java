package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterTocFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3249Df implements Parcelable.Creator<ChapterTocFrame> {
    public C3249Df() {
    }

    private final ChapterTocFrame A00(Parcel r2) {
        return new ChapterTocFrame(r2);
    }

    private final ChapterTocFrame[] A01(int r2) {
        return new ChapterTocFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterTocFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterTocFrame[] newArray(int r2) {
        return A01(r2);
    }
}
