package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbi extends zzac {
    public static final Parcelable.Creator<zzbi> CREATOR = null;

    static {
        CREATOR = new zzbh();
    }

    zzbi(@Nullable LocalDate r1, DayOfWeek r2, LocalTime r3, boolean r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(getDate(), r3);
        r2.writeParcelable(getDay(), r3);
        r2.writeParcelable(getTime(), r3);
        r2.writeInt(isTruncated() ? 1 : 0);
    }
}
