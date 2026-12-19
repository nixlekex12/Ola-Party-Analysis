package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf implements Parcelable.Creator<LatLng> {
    public zzf() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LatLng createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        double r1 = 0.0d;
        double r3 = 0.0d;
    L4:
        if (r9.dataPosition() >= r0) goto L12;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 2) goto L8;
        r1 = SafeParcelReader.readDouble(r9, r5);
        goto L4
    L8:
        if (r6 != 3) goto L9;
        r3 = SafeParcelReader.readDouble(r9, r5);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new LatLng(r1, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LatLng[] newArray(int r1) {
        return new LatLng[r1];
    }
}
