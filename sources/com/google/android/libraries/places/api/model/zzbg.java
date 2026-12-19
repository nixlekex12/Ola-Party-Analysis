package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbg extends zzaa {
    public static final Parcelable.Creator<zzbg> CREATOR = null;

    static {
        CREATOR = new zzbf();
    }

    zzbg(LocalDate r1, boolean r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(getDate(), r3);
        r2.writeInt(isExceptional() ? 1 : 0);
    }
}
