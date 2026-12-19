package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd implements Parcelable.Creator {
    public zzd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r0 = SafeParcelReader.validateObjectHeader(r14);
        FidoAppIdExtension r3 = null;
        zzs r4 = null;
        UserVerificationMethodExtension r5 = null;
        zzz r6 = null;
        zzab r7 = null;
        zzad r8 = null;
        zzu r9 = null;
        zzag r10 = null;
        GoogleThirdPartyPaymentExtension r11 = null;
        zzai r12 = null;
    L4:
        if (r14.dataPosition() >= r0) goto L18;
        int r1 = SafeParcelReader.readHeader(r14);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L13;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L8;
            default: goto L7;
        };
    L8:
        r12 = (zzai) SafeParcelReader.createParcelable(r14, r1, zzai.CREATOR);
        goto L4
    L9:
        r11 = (GoogleThirdPartyPaymentExtension) SafeParcelReader.createParcelable(r14, r1, GoogleThirdPartyPaymentExtension.CREATOR);
        goto L4
    L10:
        r10 = (zzag) SafeParcelReader.createParcelable(r14, r1, zzag.CREATOR);
        goto L4
    L11:
        r9 = (zzu) SafeParcelReader.createParcelable(r14, r1, zzu.CREATOR);
        goto L4
    L12:
        r8 = (zzad) SafeParcelReader.createParcelable(r14, r1, zzad.CREATOR);
        goto L4
    L13:
        r7 = (zzab) SafeParcelReader.createParcelable(r14, r1, zzab.CREATOR);
        goto L4
    L14:
        r6 = (zzz) SafeParcelReader.createParcelable(r14, r1, zzz.CREATOR);
        goto L4
    L15:
        r5 = (UserVerificationMethodExtension) SafeParcelReader.createParcelable(r14, r1, UserVerificationMethodExtension.CREATOR);
        goto L4
    L16:
        r4 = (zzs) SafeParcelReader.createParcelable(r14, r1, zzs.CREATOR);
        goto L4
    L17:
        r3 = (FidoAppIdExtension) SafeParcelReader.createParcelable(r14, r1, FidoAppIdExtension.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r14, r1);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r14, r0);
        return new AuthenticationExtensions(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AuthenticationExtensions[r1];
    }
}
