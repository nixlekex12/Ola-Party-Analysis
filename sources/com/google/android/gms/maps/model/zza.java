package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zza implements Parcelable.Creator<CameraPosition> {
    public zza() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CameraPosition createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        float r1 = 0.0f;
        LatLng r4 = null;
        float r2 = 0.0f;
        float r3 = 0.0f;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 2) goto L8;
        r4 = (LatLng) SafeParcelReader.createParcelable(r9, r5, LatLng.CREATOR);
        goto L4
    L8:
        if (r6 != 3) goto L10;
        r1 = SafeParcelReader.readFloat(r9, r5);
        goto L4
    L10:
        if (r6 != 4) goto L12;
        r2 = SafeParcelReader.readFloat(r9, r5);
        goto L4
    L12:
        if (r6 != 5) goto L13;
        r3 = SafeParcelReader.readFloat(r9, r5);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new CameraPosition(r4, r1, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CameraPosition[] newArray(int r1) {
        return new CameraPosition[r1];
    }
}
