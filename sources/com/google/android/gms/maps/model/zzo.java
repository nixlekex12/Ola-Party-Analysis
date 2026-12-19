package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo implements Parcelable.Creator<StreetViewPanoramaLocation> {
    public zzo() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaLocation createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        StreetViewPanoramaLink[] r1 = null;
        LatLng r2 = null;
        String r3 = null;
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 2) goto L8;
        r1 = (StreetViewPanoramaLink[]) SafeParcelReader.createTypedArray(r8, r4, StreetViewPanoramaLink.CREATOR);
        goto L4
    L8:
        if (r5 != 3) goto L10;
        r2 = (LatLng) SafeParcelReader.createParcelable(r8, r4, LatLng.CREATOR);
        goto L4
    L10:
        if (r5 != 4) goto L11;
        r3 = SafeParcelReader.createString(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new StreetViewPanoramaLocation(r1, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaLocation[] newArray(int r1) {
        return new StreetViewPanoramaLocation[r1];
    }
}
