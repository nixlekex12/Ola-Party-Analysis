package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbr implements Parcelable.Creator {
    zzbr() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
        String r2 = r1.readString();
        r2.getClass();
        return Place.BooleanPlaceAttributeValue.valueOf(r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new Place.BooleanPlaceAttributeValue[r1];
    }
}
