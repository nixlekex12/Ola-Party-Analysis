package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum DayOfWeek extends Enum<DayOfWeek> implements Parcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DayOfWeek> CREATOR = null;

    @RecentlyNonNull
    public static final DayOfWeek FRIDAY = null;

    @RecentlyNonNull
    public static final DayOfWeek MONDAY = null;

    @RecentlyNonNull
    public static final DayOfWeek SATURDAY = null;

    @RecentlyNonNull
    public static final DayOfWeek SUNDAY = null;

    @RecentlyNonNull
    public static final DayOfWeek THURSDAY = null;

    @RecentlyNonNull
    public static final DayOfWeek TUESDAY = null;

    @RecentlyNonNull
    public static final DayOfWeek WEDNESDAY = null;
    private static final /* synthetic */ DayOfWeek[] zza = null;

    static {
        DayOfWeek r0 = new DayOfWeek("SUNDAY", 0);
        SUNDAY = r0;
        DayOfWeek r1 = new DayOfWeek("MONDAY", 1);
        MONDAY = r1;
        DayOfWeek r3 = new DayOfWeek("TUESDAY", 2);
        TUESDAY = r3;
        DayOfWeek r5 = new DayOfWeek("WEDNESDAY", 3);
        WEDNESDAY = r5;
        DayOfWeek r7 = new DayOfWeek("THURSDAY", 4);
        THURSDAY = r7;
        DayOfWeek r9 = new DayOfWeek("FRIDAY", 5);
        FRIDAY = r9;
        DayOfWeek r11 = new DayOfWeek("SATURDAY", 6);
        SATURDAY = r11;
        zza = new DayOfWeek[]{r0, r1, r3, r5, r7, r9, r11};
        CREATOR = new zzbl();
    }

    private DayOfWeek(String r1, int r2) {
        super(r1, r2);
    }

    @RecentlyNonNull
    public static DayOfWeek valueOf(@RecentlyNonNull String r1) {
        return (DayOfWeek) Enum.valueOf(DayOfWeek.class, r1);
    }

    @RecentlyNonNull
    public static DayOfWeek[] values() {
        return (DayOfWeek[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
        r1.writeString(name());
    }
}
