package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk implements Parcelable.Creator {
    public zzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r0 = SafeParcelReader.validateObjectHeader(r10);
        zzh r2 = null;
        IBinder r3 = null;
        IBinder r4 = null;
        int r5 = 1;
    L4:
        if (r10.dataPosition() >= r0) goto L18;
        int r6 = SafeParcelReader.readHeader(r10);
        int r7 = SafeParcelReader.getFieldId(r6);
        if (r7 != 1) goto L8;
        r5 = SafeParcelReader.readInt(r10, r6);
        goto L4
    L8:
        if (r7 != 2) goto L10;
        r2 = (zzh) SafeParcelReader.createParcelable(r10, r6, zzh.CREATOR);
        goto L4
    L10:
        if (r7 != 3) goto L12;
        r3 = SafeParcelReader.readIBinder(r10, r6);
        goto L4
    L12:
        if (r7 != 4) goto L13;
        r4 = SafeParcelReader.readIBinder(r10, r6);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r10, r6);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r10, r0);
        return new zzj(r5, r2, r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzj[r1];
    }
}
