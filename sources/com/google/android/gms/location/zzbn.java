package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbn implements Parcelable.Creator {
    public zzbn() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r1 = SafeParcelReader.validateObjectHeader(r17);
        long r12 = 0;
        zzbv[] r14 = null;
        int r9 = 1000;
        int r10 = 1;
        int r11 = 1;
        boolean r15 = false;
    L4:
        if (r17.dataPosition() >= r1) goto L14;
        int r2 = SafeParcelReader.readHeader(r17);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r15 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L9:
        r14 = (zzbv[]) SafeParcelReader.createTypedArray(r17, r2, zzbv.CREATOR);
        goto L4
    L10:
        r9 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L11:
        r12 = SafeParcelReader.readLong(r17, r2);
        goto L4
    L12:
        r11 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L13:
        r10 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r2);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r17, r1);
        return new LocationAvailability(r9, r10, r11, r12, r14, r15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new LocationAvailability[r1];
    }
}
