package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzag extends zzc {
    public static final Parcelable.Creator<zzag> CREATOR = null;

    static {
        CREATOR = new zzaf();
    }

    zzag(List r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeList(asList());
    }
}
