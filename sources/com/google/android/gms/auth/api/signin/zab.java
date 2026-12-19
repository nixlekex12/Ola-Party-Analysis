package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zab implements Parcelable.Creator {
    public zab() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r21) {
        int r1 = SafeParcelReader.validateObjectHeader(r21);
        String r8 = null;
        String r9 = null;
        String r10 = null;
        String r11 = null;
        Uri r12 = null;
        String r13 = null;
        String r16 = null;
        ArrayList r17 = null;
        String r18 = null;
        String r19 = null;
        long r14 = 0;
        int r7 = 0;
    L4:
        if (r21.dataPosition() >= r1) goto L20;
        int r2 = SafeParcelReader.readHeader(r21);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L19;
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
        r19 = SafeParcelReader.createString(r21, r2);
        goto L4
    L9:
        r18 = SafeParcelReader.createString(r21, r2);
        goto L4
    L10:
        r17 = SafeParcelReader.createTypedList(r21, r2, Scope.CREATOR);
        goto L4
    L11:
        r16 = SafeParcelReader.createString(r21, r2);
        goto L4
    L12:
        r14 = SafeParcelReader.readLong(r21, r2);
        goto L4
    L13:
        r13 = SafeParcelReader.createString(r21, r2);
        goto L4
    L14:
        r12 = (Uri) SafeParcelReader.createParcelable(r21, r2, Uri.CREATOR);
        goto L4
    L15:
        r11 = SafeParcelReader.createString(r21, r2);
        goto L4
    L16:
        r10 = SafeParcelReader.createString(r21, r2);
        goto L4
    L17:
        r9 = SafeParcelReader.createString(r21, r2);
        goto L4
    L18:
        r8 = SafeParcelReader.createString(r21, r2);
        goto L4
    L19:
        r7 = SafeParcelReader.readInt(r21, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r21, r2);
        goto L4
    L20:
        SafeParcelReader.ensureAtEnd(r21, r1);
        return new GoogleSignInAccount(r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new GoogleSignInAccount[r1];
    }
}
