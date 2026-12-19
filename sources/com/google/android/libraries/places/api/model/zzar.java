package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzar implements Parcelable.Creator {
    zzar() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r6) {
        return new zzas((OpeningHours.HoursType) r6.readParcelable(OpeningHours.class.getClassLoader()), r6.readArrayList(OpeningHours.class.getClassLoader()), r6.readArrayList(OpeningHours.class.getClassLoader()), r6.readArrayList(OpeningHours.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzas[r1];
    }
}
