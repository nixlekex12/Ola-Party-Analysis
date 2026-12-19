package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbc implements Parcelable.Creator {
    public zbc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r14) {
        int r0 = SafeParcelReader.validateObjectHeader(r14);
        String[] r6 = null;
        CredentialPickerConfig r7 = null;
        CredentialPickerConfig r8 = null;
        String r10 = null;
        String r11 = null;
        int r4 = 0;
        boolean r5 = false;
        boolean r9 = false;
        boolean r12 = false;
    L4:
        if (r14.dataPosition() >= r0) goto L18;
        int r1 = SafeParcelReader.readHeader(r14);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 1000) goto L7;
        r4 = SafeParcelReader.readInt(r14, r1);
        goto L4
    L7:
        switch(r2) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            default: goto L8;
        };
    L9:
        r12 = SafeParcelReader.readBoolean(r14, r1);
        goto L4
    L10:
        r11 = SafeParcelReader.createString(r14, r1);
        goto L4
    L11:
        r10 = SafeParcelReader.createString(r14, r1);
        goto L4
    L12:
        r9 = SafeParcelReader.readBoolean(r14, r1);
        goto L4
    L13:
        r8 = (CredentialPickerConfig) SafeParcelReader.createParcelable(r14, r1, CredentialPickerConfig.CREATOR);
        goto L4
    L14:
        r7 = (CredentialPickerConfig) SafeParcelReader.createParcelable(r14, r1, CredentialPickerConfig.CREATOR);
        goto L4
    L15:
        r6 = SafeParcelReader.createStringArray(r14, r1);
        goto L4
    L16:
        r5 = SafeParcelReader.readBoolean(r14, r1);
        goto L4
    L8:
        SafeParcelReader.skipUnknownField(r14, r1);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r14, r0);
        return new CredentialRequest(r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new CredentialRequest[r1];
    }
}
