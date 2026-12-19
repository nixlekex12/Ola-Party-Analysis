package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzam extends zzh {
    public static final Parcelable.Creator<zzam> CREATOR = null;

    static {
        CREATOR = new zzal();
    }

    zzam(ParcelUuid r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(zza(), r3);
    }
}
