package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc implements Parcelable.Creator {
    public zzc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        UvmEntries r1 = null;
        zzf r2 = null;
        AuthenticationExtensionsCredPropsOutputs r3 = null;
        zzh r4 = null;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r1 = (UvmEntries) SafeParcelReader.createParcelable(r9, r5, UvmEntries.CREATOR);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r2 = (zzf) SafeParcelReader.createParcelable(r9, r5, zzf.CREATOR);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r3 = (AuthenticationExtensionsCredPropsOutputs) SafeParcelReader.createParcelable(r9, r5, AuthenticationExtensionsCredPropsOutputs.CREATOR);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r4 = (zzh) SafeParcelReader.createParcelable(r9, r5, zzh.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new AuthenticationExtensionsClientOutputs(r1, r2, r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AuthenticationExtensionsClientOutputs[r1];
    }
}
