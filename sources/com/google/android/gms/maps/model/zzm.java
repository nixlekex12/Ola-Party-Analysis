package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm implements Parcelable.Creator<StreetViewPanoramaCamera> {
    public zzm() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaCamera createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        float r1 = 0.0f;
        float r2 = 0.0f;
        float r3 = 0.0f;
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 2) goto L8;
        r1 = SafeParcelReader.readFloat(r8, r4);
        goto L4
    L8:
        if (r5 != 3) goto L10;
        r2 = SafeParcelReader.readFloat(r8, r4);
        goto L4
    L10:
        if (r5 != 4) goto L11;
        r3 = SafeParcelReader.readFloat(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new StreetViewPanoramaCamera(r1, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaCamera[] newArray(int r1) {
        return new StreetViewPanoramaCamera[r1];
    }
}
