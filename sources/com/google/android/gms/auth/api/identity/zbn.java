package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbn implements Parcelable.Creator {
    public zbn() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        byte[] r1 = null;
        String r2 = null;
        boolean r3 = false;
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 1) goto L8;
        r3 = SafeParcelReader.readBoolean(r8, r4);
        goto L4
    L8:
        if (r5 != 2) goto L10;
        r1 = SafeParcelReader.createByteArray(r8, r4);
        goto L4
    L10:
        if (r5 != 3) goto L11;
        r2 = SafeParcelReader.createString(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new BeginSignInRequest.PasskeysRequestOptions(r3, r1, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new BeginSignInRequest.PasskeysRequestOptions[r1];
    }
}
