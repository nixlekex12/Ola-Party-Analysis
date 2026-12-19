package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zbe implements Parcelable.Creator {
    public zbe() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r0 = SafeParcelReader.validateObjectHeader(r13);
        CredentialPickerConfig r5 = null;
        String[] r8 = null;
        String r10 = null;
        String r11 = null;
        int r4 = 0;
        boolean r6 = false;
        boolean r7 = false;
        boolean r9 = false;
    L4:
        if (r13.dataPosition() >= r0) goto L17;
        int r1 = SafeParcelReader.readHeader(r13);
        int r2 = SafeParcelReader.getFieldId(r1);
        if (r2 != 1000) goto L7;
        r4 = SafeParcelReader.readInt(r13, r1);
        goto L4
    L7:
        switch(r2) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            default: goto L8;
        };
    L9:
        r11 = SafeParcelReader.createString(r13, r1);
        goto L4
    L10:
        r10 = SafeParcelReader.createString(r13, r1);
        goto L4
    L11:
        r9 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L12:
        r8 = SafeParcelReader.createStringArray(r13, r1);
        goto L4
    L13:
        r7 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L14:
        r6 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L15:
        r5 = (CredentialPickerConfig) SafeParcelReader.createParcelable(r13, r1, CredentialPickerConfig.CREATOR);
        goto L4
    L8:
        SafeParcelReader.skipUnknownField(r13, r1);
        goto L4
    L17:
        SafeParcelReader.ensureAtEnd(r13, r0);
        return new HintRequest(r4, r5, r6, r7, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new HintRequest[r1];
    }
}
