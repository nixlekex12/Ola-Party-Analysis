package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi implements Parcelable.Creator {
    public zzi() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        com.google.android.gms.location.zzw r1 = zzh.zzb;
        List r2 = zzh.zza;
        String r3 = null;
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r1 = (com.google.android.gms.location.zzw) SafeParcelReader.createParcelable(r8, r4, com.google.android.gms.location.zzw.CREATOR);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r2 = SafeParcelReader.createTypedList(r8, r4, ClientIdentity.CREATOR);
        goto L4
    L10:
        if (r5 != 3) goto L11;
        r3 = SafeParcelReader.createString(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new zzh(r1, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzh[r1];
    }
}
