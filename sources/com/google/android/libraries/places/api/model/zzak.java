package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzak extends zzg {
    public static final Parcelable.Creator<zzak> CREATOR = null;

    static {
        CREATOR = new zzaj();
    }

    zzak(int r1, int r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(zzb());
        r1.writeInt(zza());
    }
}
