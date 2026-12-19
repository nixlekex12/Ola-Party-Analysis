package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zbd implements Parcelable.Creator {
    public zbd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r0 = SafeParcelReader.validateObjectHeader(r13);
        ArrayList r4 = null;
        String r5 = null;
        Account r8 = null;
        String r9 = null;
        String r10 = null;
        boolean r6 = false;
        boolean r7 = false;
        boolean r11 = false;
    L4:
        if (r13.dataPosition() >= r0) goto L16;
        int r1 = SafeParcelReader.readHeader(r13);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r11 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L9:
        r10 = SafeParcelReader.createString(r13, r1);
        goto L4
    L10:
        r9 = SafeParcelReader.createString(r13, r1);
        goto L4
    L11:
        r8 = (Account) SafeParcelReader.createParcelable(r13, r1, Account.CREATOR);
        goto L4
    L12:
        r7 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L13:
        r6 = SafeParcelReader.readBoolean(r13, r1);
        goto L4
    L14:
        r5 = SafeParcelReader.createString(r13, r1);
        goto L4
    L15:
        r4 = SafeParcelReader.createTypedList(r13, r1, Scope.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r13, r1);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r13, r0);
        return new AuthorizationRequest(r4, r5, r6, r7, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AuthorizationRequest[r1];
    }
}
