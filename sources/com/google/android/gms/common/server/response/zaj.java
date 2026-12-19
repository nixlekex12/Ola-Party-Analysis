package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zaj implements Parcelable.Creator {
    public zaj() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r0 = SafeParcelReader.validateObjectHeader(r14);
        String r9 = null;
        String r11 = null;
        com.google.android.gms.common.server.converter.zaa r12 = null;
        int r4 = 0;
        int r5 = 0;
        boolean r6 = false;
        int r7 = 0;
        boolean r8 = false;
        int r10 = 0;
    L4:
        if (r14.dataPosition() >= r0) goto L17;
        int r1 = SafeParcelReader.readHeader(r14);
        switch(SafeParcelReader.getFieldId(r1)) {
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
        r12 = (com.google.android.gms.common.server.converter.zaa) SafeParcelReader.createParcelable(r14, r1, com.google.android.gms.common.server.converter.zaa.CREATOR);
        goto L4
    L9:
        r11 = SafeParcelReader.createString(r14, r1);
        goto L4
    L10:
        r10 = SafeParcelReader.readInt(r14, r1);
        goto L4
    L11:
        r9 = SafeParcelReader.createString(r14, r1);
        goto L4
    L12:
        r8 = SafeParcelReader.readBoolean(r14, r1);
        goto L4
    L13:
        r7 = SafeParcelReader.readInt(r14, r1);
        goto L4
    L14:
        r6 = SafeParcelReader.readBoolean(r14, r1);
        goto L4
    L15:
        r5 = SafeParcelReader.readInt(r14, r1);
        goto L4
    L16:
        r4 = SafeParcelReader.readInt(r14, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r14, r1);
        goto L4
    L17:
        SafeParcelReader.ensureAtEnd(r14, r0);
        return new FastJsonResponse.Field(r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new FastJsonResponse.Field[r1];
    }
}
