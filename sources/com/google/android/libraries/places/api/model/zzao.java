package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzao extends zzj {
    public static final Parcelable.Creator<zzao> CREATOR = null;

    static {
        CREATOR = new zzan();
    }

    zzao(int r1, int r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(getYear());
        r1.writeInt(getMonth());
        r1.writeInt(getDay());
    }
}
