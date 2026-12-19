package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3245Da implements Parcelable.Creator<EventMessage> {
    public C3245Da() {
    }

    private final EventMessage A00(Parcel r2) {
        return new EventMessage(r2);
    }

    private final EventMessage[] A01(int r2) {
        return new EventMessage[r2];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ EventMessage createFromParcel(Parcel r2) {
        return A00(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ EventMessage[] newArray(int r2) {
        return A01(r2);
    }
}
