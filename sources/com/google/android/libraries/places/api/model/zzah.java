package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzah implements Parcelable.Creator {
    zzah() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        String r1 = r12.readString();
        if (r12.readInt() != 0) goto L5;
        Integer r0 = Integer.valueOf(r12.readInt());
    L7:
        return new zzai(r1, r0, r12.readArrayList(AutocompletePrediction.class.getClassLoader()), r12.readString(), r12.readString(), r12.readString(), r12.readArrayList(AutocompletePrediction.class.getClassLoader()), r12.readArrayList(AutocompletePrediction.class.getClassLoader()), r12.readArrayList(AutocompletePrediction.class.getClassLoader()));
    L5:
        r0 = null;
        goto L7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzai[r1];
    }
}
