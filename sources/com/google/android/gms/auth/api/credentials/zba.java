package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zba implements Parcelable.Creator {
    public zba() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r0 = SafeParcelReader.validateObjectHeader(r12);
        String r3 = null;
        String r4 = null;
        Uri r5 = null;
        ArrayList r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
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
            case 7: goto L7;
            case 8: goto L7;
            case 9: goto L9;
            case 10: goto L8;
            default: goto L7;
        };
    L8:
        r10 = SafeParcelReader.createString(r12, r1);
        goto L4
    L9:
        r9 = SafeParcelReader.createString(r12, r1);
        goto L4
    L10:
        r8 = SafeParcelReader.createString(r12, r1);
        goto L4
    L11:
        r7 = SafeParcelReader.createString(r12, r1);
        goto L4
    L12:
        r6 = SafeParcelReader.createTypedList(r12, r1, IdToken.CREATOR);
        goto L4
    L13:
        r5 = (Uri) SafeParcelReader.createParcelable(r12, r1, Uri.CREATOR);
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
        return new Credential(r3, r4, r5, r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new Credential[r1];
    }
}
