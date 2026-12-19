package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp implements Parcelable.Creator {
    public zzp() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r0 = SafeParcelReader.validateObjectHeader(r10);
        HashSet r2 = new HashSet();
        int r3 = 0;
        ArrayList r4 = null;
        zzs r6 = null;
        int r5 = 0;
    L4:
        if (r10.dataPosition() >= r0) goto L20;
        int r1 = SafeParcelReader.readHeader(r10);
        int r7 = SafeParcelReader.getFieldId(r1);
        int r8 = 1;
        if (r7 == 1) goto L17;
        r8 = 2;
        if (r7 == 2) goto L16;
        r8 = 3;
        if (r7 == 3) goto L15;
        r8 = 4;
        if (r7 != 4) goto L13;
        r6 = (zzs) SafeParcelReader.createParcelable(r10, r1, zzs.CREATOR);
    L18:
        r2.add(Integer.valueOf(r8));
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r10, r1);
        goto L4
    L15:
        r5 = SafeParcelReader.readInt(r10, r1);
        goto L18
    L16:
        r4 = SafeParcelReader.createTypedList(r10, r1, zzu.CREATOR);
        goto L18
    L17:
        r3 = SafeParcelReader.readInt(r10, r1);
        goto L18
    L20:
        if (r10.dataPosition() != r0) goto L24;
        return new zzo(r2, r3, r4, r5, r6);
    L24:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r0, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzo[r1];
    }
}
