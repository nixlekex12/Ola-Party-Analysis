package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3250Dg implements Parcelable.Creator<CommentFrame> {
    public C3250Dg() {
    }

    private final CommentFrame A00(Parcel r2) {
        return new CommentFrame(r2);
    }

    private final CommentFrame[] A01(int r2) {
        return new CommentFrame[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ CommentFrame createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ CommentFrame[] newArray(int r2) {
        return A01(r2);
    }
}
