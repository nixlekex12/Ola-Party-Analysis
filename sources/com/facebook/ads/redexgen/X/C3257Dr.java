package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceNullCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3257Dr implements Parcelable.Creator<SpliceNullCommand> {
    public C3257Dr() {
    }

    private final SpliceNullCommand A00(Parcel r2) {
        return new SpliceNullCommand();
    }

    private final SpliceNullCommand[] A01(int r2) {
        return new SpliceNullCommand[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceNullCommand createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceNullCommand[] newArray(int r2) {
        return A01(r2);
    }
}
