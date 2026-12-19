package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzau extends zzp {
    public static final Parcelable.Creator<zzau> CREATOR = null;

    static {
        CREATOR = new zzat();
    }

    zzau(@Nullable TimeOfWeek r1, @Nullable TimeOfWeek r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(getOpen(), r3);
        r2.writeParcelable(getClose(), r3);
    }
}
