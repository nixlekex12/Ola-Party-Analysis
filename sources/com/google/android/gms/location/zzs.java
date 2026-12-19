package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzs implements Parcelable.Creator {
    public zzs() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r7) {
        int r0 = SafeParcelReader.validateObjectHeader(r7);
        ArrayList r1 = null;
        Bundle r2 = null;
    L4:
        if (r7.dataPosition() >= r0) goto L12;
        int r3 = SafeParcelReader.readHeader(r7);
        int r4 = SafeParcelReader.getFieldId(r3);
        if (r4 != 1) goto L8;
        r1 = SafeParcelReader.createTypedList(r7, r3, ActivityTransitionEvent.CREATOR);
        goto L4
    L8:
        if (r4 != 2) goto L9;
        r2 = SafeParcelReader.createBundle(r7, r3);
        goto L4
    L9:
        SafeParcelReader.skipUnknownField(r7, r3);
        goto L4
    L12:
        SafeParcelReader.ensureAtEnd(r7, r0);
        return new ActivityTransitionResult(r1, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new ActivityTransitionResult[r1];
    }
}
