package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj implements Parcelable.Creator {
    public zzj() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r0 = SafeParcelReader.validateObjectHeader(r10);
        byte[] r3 = null;
        byte[] r4 = null;
        byte[] r5 = null;
        byte[] r6 = null;
        byte[] r7 = null;
    L4:
        if (r10.dataPosition() >= r0) goto L21;
        int r1 = SafeParcelReader.readHeader(r10);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 2) goto L8;
        r3 = SafeParcelReader.createByteArray(r10, r1);
        goto L4
    L8:
        if (r2 != 3) goto L10;
        r4 = SafeParcelReader.createByteArray(r10, r1);
        goto L4
    L10:
        if (r2 != 4) goto L12;
        r5 = SafeParcelReader.createByteArray(r10, r1);
        goto L4
    L12:
        if (r2 != 5) goto L14;
        r6 = SafeParcelReader.createByteArray(r10, r1);
        goto L4
    L14:
        if (r2 != 6) goto L15;
        r7 = SafeParcelReader.createByteArray(r10, r1);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r1);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r0);
        return new AuthenticatorAssertionResponse(r3, r4, r5, r6, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AuthenticatorAssertionResponse[r1];
    }
}
