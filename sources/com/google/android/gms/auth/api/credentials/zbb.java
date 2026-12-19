package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbb implements Parcelable.Creator {
    public zbb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r0 = SafeParcelReader.validateObjectHeader(r10);
        int r3 = 0;
        boolean r4 = false;
        boolean r5 = false;
        boolean r6 = false;
        int r7 = 0;
    L4:
        if (r10.dataPosition() >= r0) goto L21;
        int r1 = SafeParcelReader.readHeader(r10);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 1) goto L8;
        r4 = SafeParcelReader.readBoolean(r10, r1);
        goto L4
    L8:
        if (r2 != 2) goto L10;
        r5 = SafeParcelReader.readBoolean(r10, r1);
        goto L4
    L10:
        if (r2 != 3) goto L12;
        r6 = SafeParcelReader.readBoolean(r10, r1);
        goto L4
    L12:
        if (r2 != 4) goto L14;
        r7 = SafeParcelReader.readInt(r10, r1);
        goto L4
    L14:
        if (r2 != 1000) goto L15;
        r3 = SafeParcelReader.readInt(r10, r1);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r10, r1);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r10, r0);
        return new CredentialPickerConfig(r3, r4, r5, r6, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new CredentialPickerConfig[r1];
    }
}
