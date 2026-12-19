package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zze implements Parcelable.Creator<LatLngBounds> {
    public zze() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LatLngBounds createFromParcel(Parcel r7) {
        int r0 = SafeParcelReader.validateObjectHeader(r7);
        LatLng r1 = null;
        LatLng r2 = null;
    L4:
        if (r7.dataPosition() >= r0) goto L12;
        int r3 = SafeParcelReader.readHeader(r7);
        int r4 = SafeParcelReader.getFieldId(r3);
        if (r4 != 2) goto L8;
        r1 = (LatLng) SafeParcelReader.createParcelable(r7, r3, LatLng.CREATOR);
        goto L4
    L8:
        if (r4 != 3) goto L9;
        r2 = (LatLng) SafeParcelReader.createParcelable(r7, r3, LatLng.CREATOR);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r7, r3);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r7, r0);
        return new LatLngBounds(r1, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LatLngBounds[] newArray(int r1) {
        return new LatLngBounds[r1];
    }
}
