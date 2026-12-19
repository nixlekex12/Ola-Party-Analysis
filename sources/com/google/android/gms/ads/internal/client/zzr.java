package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr implements Parcelable.Creator {
    public zzr() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r21) {
        int r1 = SafeParcelReader.validateObjectHeader(r21);
        String r5 = null;
        zzq[] r11 = null;
        int r6 = 0;
        int r7 = 0;
        boolean r8 = false;
        int r9 = 0;
        int r10 = 0;
        boolean r12 = false;
        boolean r13 = false;
        boolean r14 = false;
        boolean r15 = false;
        boolean r16 = false;
        boolean r17 = false;
        boolean r18 = false;
        boolean r19 = false;
    L4:
        if (r21.dataPosition() >= r1) goto L23;
        int r2 = SafeParcelReader.readHeader(r21);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L22;
            case 3: goto L21;
            case 4: goto L20;
            case 5: goto L19;
            case 6: goto L18;
            case 7: goto L17;
            case 8: goto L16;
            case 9: goto L15;
            case 10: goto L14;
            case 11: goto L13;
            case 12: goto L12;
            case 13: goto L11;
            case 14: goto L10;
            case 15: goto L9;
            case 16: goto L8;
            default: goto L7;
        };
    L8:
        r19 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L9:
        r18 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L10:
        r17 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L11:
        r16 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L12:
        r15 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L13:
        r14 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L14:
        r13 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L15:
        r12 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L16:
        r11 = (zzq[]) SafeParcelReader.createTypedArray(r21, r2, zzq.CREATOR);
        goto L4
    L17:
        r10 = SafeParcelReader.readInt(r21, r2);
        goto L4
    L18:
        r9 = SafeParcelReader.readInt(r21, r2);
        goto L4
    L19:
        r8 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L20:
        r7 = SafeParcelReader.readInt(r21, r2);
        goto L4
    L21:
        r6 = SafeParcelReader.readInt(r21, r2);
        goto L4
    L22:
        r5 = SafeParcelReader.createString(r21, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r21, r2);
        goto L4
    L23:
        SafeParcelReader.ensureAtEnd(r21, r1);
        return new zzq(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzq[r1];
    }
}
