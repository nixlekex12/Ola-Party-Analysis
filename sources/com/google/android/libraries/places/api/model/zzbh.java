package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbh implements Parcelable.Creator {
    zzbh() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r6) {
        LocalDate r0 = (LocalDate) r6.readParcelable(TimeOfWeek.class.getClassLoader());
        DayOfWeek r2 = (DayOfWeek) r6.readParcelable(TimeOfWeek.class.getClassLoader());
        LocalTime r3 = (LocalTime) r6.readParcelable(TimeOfWeek.class.getClassLoader());
        boolean r4 = true;
        if (r6.readInt() == 1) goto L7;
        r4 = false;
    L7:
        return new zzbi(r0, r2, r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbi[r1];
    }
}
