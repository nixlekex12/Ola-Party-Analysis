package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzas extends zzn {
    public static final Parcelable.Creator<zzas> CREATOR = null;

    static {
        CREATOR = new zzar();
    }

    zzas(@Nullable OpeningHours.HoursType r1, List r2, List r3, List r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(getHoursType(), r3);
        r2.writeList(getPeriods());
        r2.writeList(getSpecialDays());
        r2.writeList(getWeekdayText());
    }
}
