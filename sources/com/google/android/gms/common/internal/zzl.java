package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl implements Parcelable.Creator {
    public zzl() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        Bundle r1 = null;
        Feature[] r2 = null;
        ConnectionTelemetryConfiguration r3 = null;
        int r4 = 0;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r1 = SafeParcelReader.createBundle(r9, r5);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r2 = (Feature[]) SafeParcelReader.createTypedArray(r9, r5, Feature.CREATOR);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r4 = SafeParcelReader.readInt(r9, r5);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r3 = (ConnectionTelemetryConfiguration) SafeParcelReader.createParcelable(r9, r5, ConnectionTelemetryConfiguration.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new zzk(r1, r2, r4, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzk[r1];
    }
}
