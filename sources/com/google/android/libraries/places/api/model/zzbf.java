package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbf implements Parcelable.Creator {
    zzbf() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r4) {
        LocalDate r0 = (LocalDate) r4.readParcelable(SpecialDay.class.getClassLoader());
        boolean r2 = true;
        if (r4.readInt() == 1) goto L7;
        r2 = false;
    L7:
        return new zzbg(r0, r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbg[r1];
    }
}
