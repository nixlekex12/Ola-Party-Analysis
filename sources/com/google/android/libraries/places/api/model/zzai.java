package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzai extends zze {
    public static final Parcelable.Creator<zzai> CREATOR = null;

    static {
        CREATOR = new zzah();
    }

    zzai(String r1, @Nullable Integer r2, List r3, String r4, String r5, String r6, @Nullable List r7, @Nullable List r8, @Nullable List r9) {
        super(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(getPlaceId());
        if (getDistanceMeters() != null) goto L5;
        int r3 = 1;
    L6:
        r1.writeInt(r3);
        r1.writeList(getPlaceTypes());
        r1.writeString(zza());
        r1.writeString(zzb());
        r1.writeString(zzc());
        r1.writeList(zzd());
        r1.writeList(zze());
        r1.writeList(zzf());
        return;
    L5:
        r1.writeInt(0);
        r3 = getDistanceMeters().intValue();
        goto L6
    }
}
