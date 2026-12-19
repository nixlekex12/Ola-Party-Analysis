package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzao implements Parcelable.Creator {
    public zzao() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r0 = SafeParcelReader.validateObjectHeader(r13);
        byte[] r3 = null;
        Double r4 = null;
        String r5 = null;
        ArrayList r6 = null;
        Integer r7 = null;
        TokenBinding r8 = null;
        String r9 = null;
        AuthenticationExtensions r10 = null;
        Long r11 = null;
    L4:
        if (r13.dataPosition() >= r0) goto L17;
        int r1 = SafeParcelReader.readHeader(r13);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            default: goto L7;
        };
    L8:
        r11 = SafeParcelReader.readLongObject(r13, r1);
        goto L4
    L9:
        r10 = (AuthenticationExtensions) SafeParcelReader.createParcelable(r13, r1, AuthenticationExtensions.CREATOR);
        goto L4
    L10:
        r9 = SafeParcelReader.createString(r13, r1);
        goto L4
    L11:
        r8 = (TokenBinding) SafeParcelReader.createParcelable(r13, r1, TokenBinding.CREATOR);
        goto L4
    L12:
        r7 = SafeParcelReader.readIntegerObject(r13, r1);
        goto L4
    L13:
        r6 = SafeParcelReader.createTypedList(r13, r1, PublicKeyCredentialDescriptor.CREATOR);
        goto L4
    L14:
        r5 = SafeParcelReader.createString(r13, r1);
        goto L4
    L15:
        r4 = SafeParcelReader.readDoubleObject(r13, r1);
        goto L4
    L16:
        r3 = SafeParcelReader.createByteArray(r13, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r13, r1);
        goto L4
    L17:
        SafeParcelReader.ensureAtEnd(r13, r0);
        return new PublicKeyCredentialRequestOptions(r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new PublicKeyCredentialRequestOptions[r1];
    }
}
