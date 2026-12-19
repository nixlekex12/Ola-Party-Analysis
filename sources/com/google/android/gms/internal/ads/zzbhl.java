package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhl implements Parcelable.Creator {
    public zzbhl() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r1 = SafeParcelReader.validateObjectHeader(r17);
        com.google.android.gms.ads.internal.client.zzfk r10 = null;
        int r5 = 0;
        boolean r6 = false;
        int r7 = 0;
        boolean r8 = false;
        int r9 = 0;
        boolean r11 = false;
        int r12 = 0;
        int r13 = 0;
        boolean r14 = false;
        int r15 = 0;
    L4:
        if (r17.dataPosition() >= r1) goto L19;
        int r2 = SafeParcelReader.readHeader(r17);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L18;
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
        r15 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L9:
        r14 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L10:
        r13 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L11:
        r12 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L12:
        r11 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L13:
        r10 = (com.google.android.gms.ads.internal.client.zzfk) SafeParcelReader.createParcelable(r17, r2, com.google.android.gms.ads.internal.client.zzfk.CREATOR);
        goto L4
    L14:
        r9 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L15:
        r8 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L16:
        r7 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L17:
        r6 = SafeParcelReader.readBoolean(r17, r2);
        goto L4
    L18:
        r5 = SafeParcelReader.readInt(r17, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r2);
        goto L4
    L19:
        SafeParcelReader.ensureAtEnd(r17, r1);
        return new zzbhk(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbhk[r1];
    }
}
