package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbcz implements Parcelable.Creator {
    public zzbcz() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r20) {
        int r1 = SafeParcelReader.validateObjectHeader(r20);
        long r8 = 0;
        long r15 = 0;
        String r7 = null;
        String r10 = null;
        String r11 = null;
        String r12 = null;
        Bundle r13 = null;
        String r17 = null;
        boolean r14 = false;
        int r18 = 0;
    L4:
        if (r20.dataPosition() >= r1) goto L18;
        int r2 = SafeParcelReader.readHeader(r20);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L13;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L8;
            default: goto L7;
        };
    L8:
        r18 = SafeParcelReader.readInt(r20, r2);
        goto L4
    L9:
        r17 = SafeParcelReader.createString(r20, r2);
        goto L4
    L10:
        r15 = SafeParcelReader.readLong(r20, r2);
        goto L4
    L11:
        r14 = SafeParcelReader.readBoolean(r20, r2);
        goto L4
    L12:
        r13 = SafeParcelReader.createBundle(r20, r2);
        goto L4
    L13:
        r12 = SafeParcelReader.createString(r20, r2);
        goto L4
    L14:
        r11 = SafeParcelReader.createString(r20, r2);
        goto L4
    L15:
        r10 = SafeParcelReader.createString(r20, r2);
        goto L4
    L16:
        r8 = SafeParcelReader.readLong(r20, r2);
        goto L4
    L17:
        r7 = SafeParcelReader.createString(r20, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r20, r2);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r20, r1);
        return new zzbcy(r7, r8, r10, r11, r12, r13, r14, r15, r17, r18);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbcy[r1];
    }
}
