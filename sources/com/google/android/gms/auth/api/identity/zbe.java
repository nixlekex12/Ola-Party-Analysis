package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zbe implements Parcelable.Creator {
    public zbe() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r10) {
        int r0 = SafeParcelReader.validateObjectHeader(r10);
        String r3 = null;
        String r4 = null;
        String r5 = null;
        ArrayList<String> r6 = null;
        GoogleSignInAccount r7 = null;
        PendingIntent r8 = null;
    L4:
        if (r10.dataPosition() >= r0) goto L14;
        int r1 = SafeParcelReader.readHeader(r10);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r8 = (PendingIntent) SafeParcelReader.createParcelable(r10, r1, PendingIntent.CREATOR);
        goto L4
    L9:
        r7 = (GoogleSignInAccount) SafeParcelReader.createParcelable(r10, r1, GoogleSignInAccount.CREATOR);
        goto L4
    L10:
        r6 = SafeParcelReader.createStringList(r10, r1);
        goto L4
    L11:
        r5 = SafeParcelReader.createString(r10, r1);
        goto L4
    L12:
        r4 = SafeParcelReader.createString(r10, r1);
        goto L4
    L13:
        r3 = SafeParcelReader.createString(r10, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r10, r1);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r10, r0);
        return new AuthorizationResult(r3, r4, r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AuthorizationResult[r1];
    }
}
