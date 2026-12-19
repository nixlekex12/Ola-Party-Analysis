package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbf implements Parcelable.Creator {
    public zbf() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r0 = SafeParcelReader.validateObjectHeader(r12);
        BeginSignInRequest.PasswordRequestOptions r4 = null;
        BeginSignInRequest.GoogleIdTokenRequestOptions r5 = null;
        String r6 = null;
        BeginSignInRequest.PasskeysRequestOptions r9 = null;
        BeginSignInRequest.PasskeyJsonRequestOptions r10 = null;
        boolean r7 = false;
        int r8 = 0;
    L4:
        if (r12.dataPosition() >= r0) goto L15;
        int r1 = SafeParcelReader.readHeader(r12);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L8;
            default: goto L7;
        };
    L8:
        r10 = (BeginSignInRequest.PasskeyJsonRequestOptions) SafeParcelReader.createParcelable(r12, r1, BeginSignInRequest.PasskeyJsonRequestOptions.CREATOR);
        goto L4
    L9:
        r9 = (BeginSignInRequest.PasskeysRequestOptions) SafeParcelReader.createParcelable(r12, r1, BeginSignInRequest.PasskeysRequestOptions.CREATOR);
        goto L4
    L10:
        r8 = SafeParcelReader.readInt(r12, r1);
        goto L4
    L11:
        r7 = SafeParcelReader.readBoolean(r12, r1);
        goto L4
    L12:
        r6 = SafeParcelReader.createString(r12, r1);
        goto L4
    L13:
        r5 = (BeginSignInRequest.GoogleIdTokenRequestOptions) SafeParcelReader.createParcelable(r12, r1, BeginSignInRequest.GoogleIdTokenRequestOptions.CREATOR);
        goto L4
    L14:
        r4 = (BeginSignInRequest.PasswordRequestOptions) SafeParcelReader.createParcelable(r12, r1, BeginSignInRequest.PasswordRequestOptions.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r12, r1);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r12, r0);
        return new BeginSignInRequest(r4, r5, r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new BeginSignInRequest[r1];
    }
}
