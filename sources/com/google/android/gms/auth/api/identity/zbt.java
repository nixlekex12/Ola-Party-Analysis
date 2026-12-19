package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;

/* JADX INFO: loaded from: classes2.dex */
public final class zbt implements Parcelable.Creator {
    public zbt() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r0 = SafeParcelReader.validateObjectHeader(r13);
        String r3 = null;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        Uri r7 = null;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        PublicKeyCredential r11 = null;
    L4:
        if (r13.dataPosition() >= r0) goto L17;
        int r1 = SafeParcelReader.readHeader(r13);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            default: goto L7;
        };
    L8:
        r11 = (PublicKeyCredential) SafeParcelReader.createParcelable(r13, r1, PublicKeyCredential.CREATOR);
        goto L4
    L9:
        r10 = SafeParcelReader.createString(r13, r1);
        goto L4
    L10:
        r9 = SafeParcelReader.createString(r13, r1);
        goto L4
    L11:
        r8 = SafeParcelReader.createString(r13, r1);
        goto L4
    L12:
        r7 = (Uri) SafeParcelReader.createParcelable(r13, r1, Uri.CREATOR);
        goto L4
    L13:
        r6 = SafeParcelReader.createString(r13, r1);
        goto L4
    L14:
        r5 = SafeParcelReader.createString(r13, r1);
        goto L4
    L15:
        r4 = SafeParcelReader.createString(r13, r1);
        goto L4
    L16:
        r3 = SafeParcelReader.createString(r13, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r13, r1);
        goto L4
    L17:
        SafeParcelReader.ensureAtEnd(r13, r0);
        return new SignInCredential(r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new SignInCredential[r1];
    }
}
