package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.PrivateCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Do, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3254Do implements Parcelable.Creator<PrivateCommand> {
    public C3254Do() {
    }

    private final PrivateCommand A00(Parcel r3) {
        return new PrivateCommand(r3, null);
    }

    private final PrivateCommand[] A01(int r2) {
        return new PrivateCommand[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivateCommand createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivateCommand[] newArray(int r2) {
        return A01(r2);
    }
}
