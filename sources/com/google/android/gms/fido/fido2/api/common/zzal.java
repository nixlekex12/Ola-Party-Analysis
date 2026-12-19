package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzal implements Parcelable.Creator {
    public zzal() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r0 = SafeParcelReader.validateObjectHeader(r12);
        String r3 = null;
        String r4 = null;
        byte[] r5 = null;
        AuthenticatorAttestationResponse r6 = null;
        AuthenticatorAssertionResponse r7 = null;
        AuthenticatorErrorResponse r8 = null;
        AuthenticationExtensionsClientOutputs r9 = null;
        String r10 = null;
    L4:
        if (r12.dataPosition() >= r0) goto L16;
        int r1 = SafeParcelReader.readHeader(r12);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r10 = SafeParcelReader.createString(r12, r1);
        goto L4
    L9:
        r9 = (AuthenticationExtensionsClientOutputs) SafeParcelReader.createParcelable(r12, r1, AuthenticationExtensionsClientOutputs.CREATOR);
        goto L4
    L10:
        r8 = (AuthenticatorErrorResponse) SafeParcelReader.createParcelable(r12, r1, AuthenticatorErrorResponse.CREATOR);
        goto L4
    L11:
        r7 = (AuthenticatorAssertionResponse) SafeParcelReader.createParcelable(r12, r1, AuthenticatorAssertionResponse.CREATOR);
        goto L4
    L12:
        r6 = (AuthenticatorAttestationResponse) SafeParcelReader.createParcelable(r12, r1, AuthenticatorAttestationResponse.CREATOR);
        goto L4
    L13:
        r5 = SafeParcelReader.createByteArray(r12, r1);
        goto L4
    L14:
        r4 = SafeParcelReader.createString(r12, r1);
        goto L4
    L15:
        r3 = SafeParcelReader.createString(r12, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r12, r1);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r12, r0);
        return new PublicKeyCredential(r3, r4, r5, r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new PublicKeyCredential[r1];
    }
}
