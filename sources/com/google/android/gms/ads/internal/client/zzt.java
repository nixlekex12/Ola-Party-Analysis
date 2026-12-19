package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt implements Parcelable.Creator {
    public zzt() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r0 = SafeParcelReader.validateObjectHeader(r12);
        long r9 = 0;
        String r8 = null;
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r12.dataPosition() >= r0) goto L18;
        int r1 = SafeParcelReader.readHeader(r12);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 1) goto L8;
        r6 = SafeParcelReader.readInt(r12, r1);
        goto L4
    L8:
        if (r2 != 2) goto L10;
        r7 = SafeParcelReader.readInt(r12, r1);
        goto L4
    L10:
        if (r2 != 3) goto L12;
        r8 = SafeParcelReader.createString(r12, r1);
        goto L4
    L12:
        if (r2 != 4) goto L13;
        r9 = SafeParcelReader.readLong(r12, r1);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r12, r1);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r12, r0);
        return new zzs(r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzs[r1];
    }
}
