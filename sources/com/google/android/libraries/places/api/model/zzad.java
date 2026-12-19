package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzad implements Parcelable.Creator {
    zzad() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r5) {
        String r1 = r5.readString();
        if (r5.readInt() != 0) goto L5;
        String r2 = r5.readString();
    L7:
        return new zzae(r1, r2, r5.readArrayList(AddressComponent.class.getClassLoader()));
    L5:
        r2 = null;
        goto L7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzae[r1];
    }
}
