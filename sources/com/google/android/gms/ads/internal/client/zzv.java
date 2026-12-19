package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv implements Parcelable.Creator {
    public zzv() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r15) {
        int r0 = SafeParcelReader.validateObjectHeader(r15);
        String r5 = null;
        zze r8 = null;
        Bundle r9 = null;
        String r10 = null;
        String r11 = null;
        String r12 = null;
        String r13 = null;
        long r6 = 0;
    L4:
        if (r15.dataPosition() >= r0) goto L16;
        int r1 = SafeParcelReader.readHeader(r15);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r13 = SafeParcelReader.createString(r15, r1);
        goto L4
    L9:
        r12 = SafeParcelReader.createString(r15, r1);
        goto L4
    L10:
        r11 = SafeParcelReader.createString(r15, r1);
        goto L4
    L11:
        r10 = SafeParcelReader.createString(r15, r1);
        goto L4
    L12:
        r9 = SafeParcelReader.createBundle(r15, r1);
        goto L4
    L13:
        r8 = (zze) SafeParcelReader.createParcelable(r15, r1, zze.CREATOR);
        goto L4
    L14:
        r6 = SafeParcelReader.readLong(r15, r1);
        goto L4
    L15:
        r5 = SafeParcelReader.createString(r15, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r15, r1);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r15, r0);
        return new zzu(r5, r6, r8, r9, r10, r11, r12, r13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzu[r1];
    }
}
