package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbm implements Parcelable.Creator {
    public zzbm() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        int r1 = 0;
        long r3 = Long.MAX_VALUE;
        boolean r2 = false;
    L4:
        if (r9.dataPosition() >= r0) goto L15;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r3 = SafeParcelReader.readLong(r9, r5);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r1 = SafeParcelReader.readInt(r9, r5);
        goto L4
    L10:
        if (r6 != 3) goto L11;
        r2 = SafeParcelReader.readBoolean(r9, r5);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new LastLocationRequest(r3, r1, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new LastLocationRequest[r1];
    }
}
