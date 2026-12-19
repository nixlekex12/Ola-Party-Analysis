package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr implements Parcelable.Creator {
    public zzr() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        ArrayList r1 = null;
        String r2 = null;
        ArrayList r3 = null;
        String r4 = null;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r1 = SafeParcelReader.createTypedList(r9, r5, ActivityTransition.CREATOR);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r2 = SafeParcelReader.createString(r9, r5);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r3 = SafeParcelReader.createTypedList(r9, r5, ClientIdentity.CREATOR);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r4 = SafeParcelReader.createString(r9, r5);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new ActivityTransitionRequest(r1, r2, r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new ActivityTransitionRequest[r1];
    }
}
