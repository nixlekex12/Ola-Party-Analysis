package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbcw implements Parcelable.Creator {
    public zzbcw() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r0 = SafeParcelReader.validateObjectHeader(r13);
        long r9 = 0;
        ParcelFileDescriptor r6 = null;
        boolean r7 = false;
        boolean r8 = false;
        boolean r11 = false;
    L4:
        if (r13.dataPosition() >= r0) goto L21;
        int r1 = SafeParcelReader.readHeader(r13);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 2) goto L8;
        r6 = (ParcelFileDescriptor) SafeParcelReader.createParcelable(r13, r1, ParcelFileDescriptor.CREATOR);
        goto L4
    L8:
        if (r2 != 3) goto L10;
        r7 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L10:
        if (r2 != 4) goto L12;
        r8 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L12:
        if (r2 != 5) goto L14;
        r9 = SafeParcelReader.readLong(r13, r1);
        goto L4
    L14:
        if (r2 != 6) goto L15;
        r11 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r13, r1);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r13, r0);
        return new zzbcv(r6, r7, r8, r9, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbcv[r1];
    }
}
