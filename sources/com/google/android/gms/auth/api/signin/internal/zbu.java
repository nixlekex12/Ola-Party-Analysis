package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbu implements Parcelable.Creator {
    public zbu() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r7) {
        int r0 = SafeParcelReader.validateObjectHeader(r7);
        String r1 = null;
        GoogleSignInOptions r2 = null;
    L4:
        if (r7.dataPosition() >= r0) goto L12;
        int r3 = SafeParcelReader.readHeader(r7);
        int r4 = SafeParcelReader.getFieldId(r3);
        if (r4 != 2) goto L8;
        r1 = SafeParcelReader.createString(r7, r3);
        goto L4
    L8:
        if (r4 != 5) goto L9;
        r2 = (GoogleSignInOptions) SafeParcelReader.createParcelable(r7, r3, GoogleSignInOptions.CREATOR);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r7, r3);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r7, r0);
        return new SignInConfiguration(r1, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new SignInConfiguration[r1];
    }
}
