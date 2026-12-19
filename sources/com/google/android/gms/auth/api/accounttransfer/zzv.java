package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv implements Parcelable.Creator {
    public zzv() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r0 = SafeParcelReader.validateObjectHeader(r11);
        HashSet r2 = new HashSet();
        int r3 = 0;
        zzw r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
    L4:
        if (r11.dataPosition() >= r0) goto L23;
        int r1 = SafeParcelReader.readHeader(r11);
        int r8 = SafeParcelReader.getFieldId(r1);
        int r9 = 1;
        if (r8 == 1) goto L20;
        r9 = 2;
        if (r8 == 2) goto L19;
        r9 = 3;
        if (r8 == 3) goto L18;
        r9 = 4;
        if (r8 == 4) goto L17;
        r9 = 5;
        if (r8 != 5) goto L15;
        r7 = SafeParcelReader.createString(r11, r1);
    L21:
        r2.add(Integer.valueOf(r9));
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r11, r1);
        goto L4
    L17:
        r6 = SafeParcelReader.createString(r11, r1);
        goto L21
    L18:
        r5 = SafeParcelReader.createString(r11, r1);
        goto L21
    L19:
        r4 = (zzw) SafeParcelReader.createParcelable(r11, r1, zzw.CREATOR);
        goto L21
    L20:
        r3 = SafeParcelReader.readInt(r11, r1);
        goto L21
    L23:
        if (r11.dataPosition() != r0) goto L27;
        return new zzu(r2, r3, r4, r5, r6, r7);
    L27:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r0, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzu[r1];
    }
}
