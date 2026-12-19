package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzaw extends zzr {
    public static final Parcelable.Creator<zzaw> CREATOR = null;

    static {
        CREATOR = new zzav();
    }

    zzaw(String r1, int r2, int r3, String r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(getAttributions());
        r1.writeInt(getHeight());
        r1.writeInt(getWidth());
        r1.writeString(zza());
    }
}
