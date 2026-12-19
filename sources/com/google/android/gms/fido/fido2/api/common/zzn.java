package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn implements Parcelable.Creator {
    public zzn() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        int r0 = SafeParcelReader.validateObjectHeader(r8);
        PublicKeyCredentialCreationOptions r1 = null;
        Uri r2 = null;
        byte[] r3 = null;
    L4:
        if (r8.dataPosition() >= r0) goto L15;
        int r4 = SafeParcelReader.readHeader(r8);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 2) goto L8;
        r1 = (PublicKeyCredentialCreationOptions) SafeParcelReader.createParcelable(r8, r4, PublicKeyCredentialCreationOptions.CREATOR);
        goto L4
    L8:
        if (r5 != 3) goto L10;
        r2 = (Uri) SafeParcelReader.createParcelable(r8, r4, Uri.CREATOR);
        goto L4
    L10:
        if (r5 != 4) goto L11;
        r3 = SafeParcelReader.createByteArray(r8, r4);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r4);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r0);
        return new BrowserPublicKeyCredentialCreationOptions(r1, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new BrowserPublicKeyCredentialCreationOptions[r1];
    }
}
