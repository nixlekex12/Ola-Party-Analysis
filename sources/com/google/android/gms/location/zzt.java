package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt implements Parcelable.Creator {
    public zzt() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r1 = SafeParcelReader.validateObjectHeader(r17);
        WorkSource r15 = new WorkSource();
        long r8 = Long.MAX_VALUE;
        long r12 = Long.MAX_VALUE;
        int r10 = 0;
        int r11 = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
        boolean r14 = false;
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
        r15 = (WorkSource) SafeParcelReader.createParcelable(r17, r2, WorkSource.CREATOR);
        goto L4
    L9:
        r14 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L10:
        r12 = SafeParcelReader.readLong(r17, r2);
        goto L4
    L11:
        r11 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L12:
        r10 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L13:
        r8 = SafeParcelReader.readLong(r17, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r2);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r17, r1);
        return new CurrentLocationRequest(r8, r10, r11, r12, r14, r15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new CurrentLocationRequest[r1];
    }
}
