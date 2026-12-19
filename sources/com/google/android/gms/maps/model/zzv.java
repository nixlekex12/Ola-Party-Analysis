package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv implements Parcelable.Creator<VisibleRegion> {
    public zzv() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ VisibleRegion createFromParcel(Parcel r10) {
        int r0 = SafeParcelReader.validateObjectHeader(r10);
        LatLng r3 = null;
        LatLng r4 = null;
        LatLng r5 = null;
        LatLng r6 = null;
        LatLngBounds r7 = null;
    L4:
        if (r10.dataPosition() >= r0) goto L21;
        int r1 = SafeParcelReader.readHeader(r10);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 2) goto L8;
        r3 = (LatLng) SafeParcelReader.createParcelable(r10, r1, LatLng.CREATOR);
        goto L4
    L8:
        if (r2 != 3) goto L10;
        r4 = (LatLng) SafeParcelReader.createParcelable(r10, r1, LatLng.CREATOR);
        goto L4
    L10:
        if (r2 != 4) goto L12;
        r5 = (LatLng) SafeParcelReader.createParcelable(r10, r1, LatLng.CREATOR);
        goto L4
    L12:
        if (r2 != 5) goto L14;
        r6 = (LatLng) SafeParcelReader.createParcelable(r10, r1, LatLng.CREATOR);
        goto L4
    L14:
        if (r2 != 6) goto L15;
        r7 = (LatLngBounds) SafeParcelReader.createParcelable(r10, r1, LatLngBounds.CREATOR);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r1);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r0);
        return new VisibleRegion(r3, r4, r5, r6, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ VisibleRegion[] newArray(int r1) {
        return new VisibleRegion[r1];
    }
}
