package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceScheduleCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3258Ds implements Parcelable.Creator<SpliceScheduleCommand> {
    public C3258Ds() {
    }

    private final SpliceScheduleCommand A00(Parcel r3) {
        return new SpliceScheduleCommand(r3, null);
    }

    private final SpliceScheduleCommand[] A01(int r2) {
        return new SpliceScheduleCommand[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceScheduleCommand createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceScheduleCommand[] newArray(int r2) {
        return A01(r2);
    }
}
