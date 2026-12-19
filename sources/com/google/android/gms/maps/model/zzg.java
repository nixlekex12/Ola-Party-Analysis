package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg implements Parcelable.Creator<MapStyleOptions> {
    public zzg() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MapStyleOptions createFromParcel(Parcel r6) {
        int r0 = SafeParcelReader.validateObjectHeader(r6);
        String r1 = null;
    L4:
        if (r6.dataPosition() >= r0) goto L9;
        int r2 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r2) != 2) goto L7;
        r1 = SafeParcelReader.createString(r6, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r2);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r0);
        return new MapStyleOptions(r1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MapStyleOptions[] newArray(int r1) {
        return new MapStyleOptions[r1];
    }
}
