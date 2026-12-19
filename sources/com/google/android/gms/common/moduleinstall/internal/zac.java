package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zac implements Parcelable.Creator {
    public zac() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r9) {
        int r0 = SafeParcelReader.validateObjectHeader(r9);
        ArrayList r1 = null;
        String r2 = null;
        String r3 = null;
        boolean r4 = false;
    L4:
        if (r9.dataPosition() >= r0) goto L18;
        int r5 = SafeParcelReader.readHeader(r9);
        int r6 = SafeParcelReader.getFieldId(r5);
        if (r6 != 1) goto L8;
        r1 = SafeParcelReader.createTypedList(r9, r5, Feature.CREATOR);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r4 = SafeParcelReader.readBoolean(r9, r5);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r2 = SafeParcelReader.createString(r9, r5);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r3 = SafeParcelReader.createString(r9, r5);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r9, r5);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r9, r0);
        return new ApiFeatureRequest(r1, r4, r2, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new ApiFeatureRequest[r1];
    }
}
