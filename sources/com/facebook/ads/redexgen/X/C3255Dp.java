package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceInsertCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3255Dp implements Parcelable.Creator<SpliceInsertCommand> {
    public C3255Dp() {
    }

    private final SpliceInsertCommand A00(Parcel r3) {
        return new SpliceInsertCommand(r3, null);
    }

    private final SpliceInsertCommand[] A01(int r2) {
        return new SpliceInsertCommand[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceInsertCommand createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceInsertCommand[] newArray(int r2) {
        return A01(r2);
    }
}
