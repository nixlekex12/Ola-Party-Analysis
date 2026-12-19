package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzaq extends zzl {
    public static final Parcelable.Creator<zzaq> CREATOR = null;

    static {
        CREATOR = new zzap();
    }

    zzaq(int r1, int r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(getHours());
        r1.writeInt(getMinutes());
    }
}
