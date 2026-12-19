package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.TimeSignalCommand;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Dv implements Parcelable.Creator<TimeSignalCommand> {
    public Dv() {
    }

    private final TimeSignalCommand A00(Parcel r7) {
        return new TimeSignalCommand(r7.readLong(), r7.readLong(), null);
    }

    private final TimeSignalCommand[] A01(int r2) {
        return new TimeSignalCommand[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TimeSignalCommand createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TimeSignalCommand[] newArray(int r2) {
        return A01(r2);
    }
}
