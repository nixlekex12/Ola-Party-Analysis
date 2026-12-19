package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm implements Parcelable.Creator {
    public zzm() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r19) {
        int r1 = SafeParcelReader.validateObjectHeader(r19);
        long r7 = 0;
        long r15 = 0;
        WorkSource r10 = null;
        String r11 = null;
        int[] r12 = null;
        String r14 = null;
        String r17 = null;
        boolean r9 = false;
        boolean r13 = false;
    L4:
        if (r19.dataPosition() >= r1) goto L17;
        int r2 = SafeParcelReader.readHeader(r19);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            default: goto L7;
        };
    L8:
        r17 = SafeParcelReader.createString(r19, r2);
        goto L4
    L9:
        r15 = SafeParcelReader.readLong(r19, r2);
        goto L4
    L10:
        r14 = SafeParcelReader.createString(r19, r2);
        goto L4
    L11:
        r13 = SafeParcelReader.readBoolean(r19, r2);
        goto L4
    L12:
        r12 = SafeParcelReader.createIntArray(r19, r2);
        goto L4
    L13:
        r11 = SafeParcelReader.createString(r19, r2);
        goto L4
    L14:
        r10 = (WorkSource) SafeParcelReader.createParcelable(r19, r2, WorkSource.CREATOR);
        goto L4
    L15:
        r9 = SafeParcelReader.readBoolean(r19, r2);
        goto L4
    L16:
        r7 = SafeParcelReader.readLong(r19, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r19, r2);
        goto L4
    L17:
        SafeParcelReader.ensureAtEnd(r19, r1);
        return new zzl(r7, r9, r10, r11, r12, r13, r14, r15, r17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzl[r1];
    }
}
