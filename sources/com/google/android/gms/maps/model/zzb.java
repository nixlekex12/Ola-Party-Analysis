package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator<Cap> {
    public zzb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Cap createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        IBinder r1 = null;
        Float r2 = null;
        int r3 = 0;
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 2) goto L8;
        r3 = SafeParcelReader.readInt(r8, r4);
        goto L4
    L8:
        if (r5 != 3) goto L10;
        r1 = SafeParcelReader.readIBinder(r8, r4);
        goto L4
    L10:
        if (r5 != 4) goto L11;
        r2 = SafeParcelReader.readFloatObject(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new Cap(r3, r1, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Cap[] newArray(int r1) {
        return new Cap[r1];
    }
}
