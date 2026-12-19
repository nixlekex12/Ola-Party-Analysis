package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbc implements Parcelable.Creator {
    public zbc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        String r1 = "";
        GoogleSignInAccount r3 = null;
        String r2 = "";
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 4) goto L8;
        r1 = SafeParcelReader.createString(r8, r4);
        goto L4
    L8:
        if (r5 != 7) goto L10;
        r3 = (GoogleSignInAccount) SafeParcelReader.createParcelable(r8, r4, GoogleSignInAccount.CREATOR);
        goto L4
    L10:
        if (r5 != 8) goto L11;
        r2 = SafeParcelReader.createString(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new SignInAccount(r1, r3, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new SignInAccount[r1];
    }
}
