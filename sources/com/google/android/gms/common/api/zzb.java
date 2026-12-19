package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb implements Parcelable.Creator {
    public zzb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        String r1 = null;
        PendingIntent r2 = null;
        ConnectionResult r3 = null;
        int r4 = 0;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r4 = SafeParcelReader.readInt(r9, r5);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r1 = SafeParcelReader.createString(r9, r5);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r2 = (PendingIntent) SafeParcelReader.createParcelable(r9, r5, PendingIntent.CREATOR);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r3 = (ConnectionResult) SafeParcelReader.createParcelable(r9, r5, ConnectionResult.CREATOR);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new Status(r4, r1, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new Status[r1];
    }
}
