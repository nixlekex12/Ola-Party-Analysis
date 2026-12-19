package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzak implements Parcelable.Creator {
    public zzak() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r15) {
        int r0 = SafeParcelReader.validateObjectHeader(r15);
        PublicKeyCredentialRpEntity r3 = null;
        PublicKeyCredentialUserEntity r4 = null;
        byte[] r5 = null;
        ArrayList r6 = null;
        Double r7 = null;
        ArrayList r8 = null;
        AuthenticatorSelectionCriteria r9 = null;
        Integer r10 = null;
        TokenBinding r11 = null;
        String r12 = null;
        AuthenticationExtensions r13 = null;
    L4:
        if (r15.dataPosition() >= r0) goto L19;
        int r1 = SafeParcelReader.readHeader(r15);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            case 11: goto L9;
            case 12: goto L8;
            default: goto L7;
        };
    L8:
        r13 = (AuthenticationExtensions) SafeParcelReader.createParcelable(r15, r1, AuthenticationExtensions.CREATOR);
        goto L4
    L9:
        r12 = SafeParcelReader.createString(r15, r1);
        goto L4
    L10:
        r11 = (TokenBinding) SafeParcelReader.createParcelable(r15, r1, TokenBinding.CREATOR);
        goto L4
    L11:
        r10 = SafeParcelReader.readIntegerObject(r15, r1);
        goto L4
    L12:
        r9 = (AuthenticatorSelectionCriteria) SafeParcelReader.createParcelable(r15, r1, AuthenticatorSelectionCriteria.CREATOR);
        goto L4
    L13:
        r8 = SafeParcelReader.createTypedList(r15, r1, PublicKeyCredentialDescriptor.CREATOR);
        goto L4
    L14:
        r7 = SafeParcelReader.readDoubleObject(r15, r1);
        goto L4
    L15:
        r6 = SafeParcelReader.createTypedList(r15, r1, PublicKeyCredentialParameters.CREATOR);
        goto L4
    L16:
        r5 = SafeParcelReader.createByteArray(r15, r1);
        goto L4
    L17:
        r4 = (PublicKeyCredentialUserEntity) SafeParcelReader.createParcelable(r15, r1, PublicKeyCredentialUserEntity.CREATOR);
        goto L4
    L18:
        r3 = (PublicKeyCredentialRpEntity) SafeParcelReader.createParcelable(r15, r1, PublicKeyCredentialRpEntity.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r15, r1);
        goto L4
    L19:
        SafeParcelReader.ensureAtEnd(r15, r0);
        return new PublicKeyCredentialCreationOptions(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new PublicKeyCredentialCreationOptions[r1];
    }
}
