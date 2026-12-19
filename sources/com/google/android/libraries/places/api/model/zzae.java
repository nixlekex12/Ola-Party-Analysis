package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzae extends zzb {
    public static final Parcelable.Creator<zzae> CREATOR = null;

    static {
        CREATOR = new zzad();
    }

    zzae(String r1, @Nullable String r2, List r3) {
        super(r1, r2, r3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(getName());
        if (getShortName() != null) goto L5;
        r1.writeInt(1);
    L6:
        r1.writeList(getTypes());
        return;
    L5:
        r1.writeInt(0);
        r1.writeString(getShortName());
        goto L6
    }
}
