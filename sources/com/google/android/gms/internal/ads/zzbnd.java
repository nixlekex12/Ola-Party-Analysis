package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbnd implements Parcelable.Creator {
    public zzbnd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r1 = SafeParcelReader.validateObjectHeader(r17);
        String r8 = null;
        byte[] r10 = null;
        String[] r11 = null;
        String[] r12 = null;
        long r14 = 0;
        boolean r7 = false;
        int r9 = 0;
        boolean r13 = false;
    L4:
        if (r17.dataPosition() >= r1) goto L16;
        int r2 = SafeParcelReader.readHeader(r17);
        switch(SafeParcelReader.getFieldId(r2)) {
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
        r14 = SafeParcelReader.readLong(r17, r2);
        goto L4
    L9:
        r13 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L10:
        r12 = SafeParcelReader.createStringArray(r17, r2);
        goto L4
    L11:
        r11 = SafeParcelReader.createStringArray(r17, r2);
        goto L4
    L12:
        r10 = SafeParcelReader.createByteArray(r17, r2);
        goto L4
    L13:
        r9 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L14:
        r8 = SafeParcelReader.createString(r17, r2);
        goto L4
    L15:
        r7 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r2);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r17, r1);
        return new zzbnc(r7, r8, r9, r10, r11, r12, r13, r14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbnc[r1];
    }
}
