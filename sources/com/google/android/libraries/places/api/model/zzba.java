package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzba extends zzu {
    public static final Parcelable.Creator<zzba> CREATOR = null;

    static {
        CREATOR = new zzaz();
    }

    zzba(Place r1, double r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(getPlace(), r4);
        r3.writeDouble(getLikelihood());
    }
}
