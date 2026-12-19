package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zau implements Parcelable.Creator {
    public zau() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        int r1 = 0;
        Account r3 = null;
        GoogleSignInAccount r4 = null;
        int r2 = 0;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r1 = SafeParcelReader.readInt(r9, r5);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r3 = (Account) SafeParcelReader.createParcelable(r9, r5, Account.CREATOR);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r2 = SafeParcelReader.readInt(r9, r5);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r4 = (GoogleSignInAccount) SafeParcelReader.createParcelable(r9, r5, GoogleSignInAccount.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new zat(r1, r3, r2, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zat[r1];
    }
}
