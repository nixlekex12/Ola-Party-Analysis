package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbi implements Parcelable.Creator {
    public zzbi() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r0 = SafeParcelReader.validateObjectHeader(r12);
        zzbf r5 = null;
        IBinder r6 = null;
        IBinder r7 = null;
        PendingIntent r8 = null;
        IBinder r9 = null;
        String r10 = null;
        int r4 = 0;
    L4:
        if (r12.dataPosition() >= r0) goto L15;
        int r1 = SafeParcelReader.readHeader(r12);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L7;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r10 = SafeParcelReader.createString(r12, r1);
        goto L4
    L9:
        r9 = SafeParcelReader.readIBinder(r12, r1);
        goto L4
    L10:
        r7 = SafeParcelReader.readIBinder(r12, r1);
        goto L4
    L11:
        r8 = (PendingIntent) SafeParcelReader.createParcelable(r12, r1, PendingIntent.CREATOR);
        goto L4
    L12:
        r6 = SafeParcelReader.readIBinder(r12, r1);
        goto L4
    L13:
        r5 = (zzbf) SafeParcelReader.createParcelable(r12, r1, zzbf.CREATOR);
        goto L4
    L14:
        r4 = SafeParcelReader.readInt(r12, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r12, r1);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r12, r0);
        return new zzbh(r4, r5, r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbh[r1];
    }
}
