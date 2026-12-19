package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzjq;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class OpeningHours implements Parcelable {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public OpeningHours build() {
            OpeningHours r0 = zza();
            Iterator<String> r1 = r0.getWeekdayText().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            zziy.zzk(!TextUtils.isEmpty(r1.next()), "WeekdayText must not contain null or empty values.");
            goto L4
        L6:
            setPeriods(zzjq.zzj(r0.getPeriods()));
            setWeekdayText(zzjq.zzj(r0.getWeekdayText()));
            setSpecialDays(zzjq.zzj(r0.getSpecialDays()));
            return zza();
        }

        @RecentlyNullable
        public abstract HoursType getHoursType();

        @RecentlyNonNull
        public abstract List<Period> getPeriods();

        @RecentlyNonNull
        public abstract List<SpecialDay> getSpecialDays();

        @RecentlyNonNull
        public abstract List<String> getWeekdayText();

        @RecentlyNonNull
        public abstract Builder setHoursType(@Nullable HoursType r1);

        @RecentlyNonNull
        public abstract Builder setPeriods(@RecentlyNonNull List<Period> r1);

        @RecentlyNonNull
        public abstract Builder setSpecialDays(@RecentlyNonNull List<SpecialDay> r1);

        @RecentlyNonNull
        public abstract Builder setWeekdayText(@RecentlyNonNull List<String> r1);

        abstract OpeningHours zza();
    }

    public static final enum HoursType extends Enum<HoursType> implements Parcelable {

        @RecentlyNonNull
        public static final HoursType ACCESS = null;

        @RecentlyNonNull
        public static final HoursType BREAKFAST = null;

        @RecentlyNonNull
        public static final HoursType BRUNCH = null;

        @RecentlyNonNull
        public static final Parcelable.Creator<HoursType> CREATOR = null;

        @RecentlyNonNull
        public static final HoursType DELIVERY = null;

        @RecentlyNonNull
        public static final HoursType DINNER = null;

        @RecentlyNonNull
        public static final HoursType DRIVE_THROUGH = null;

        @RecentlyNonNull
        public static final HoursType HAPPY_HOUR = null;

        @RecentlyNonNull
        public static final HoursType KITCHEN = null;

        @RecentlyNonNull
        public static final HoursType LUNCH = null;

        @RecentlyNonNull
        public static final HoursType ONLINE_SERVICE_HOURS = null;

        @RecentlyNonNull
        public static final HoursType PICKUP = null;

        @RecentlyNonNull
        public static final HoursType SENIOR_HOURS = null;

        @RecentlyNonNull
        public static final HoursType TAKEOUT = null;
        private static final /* synthetic */ HoursType[] zza = null;

        static {
            HoursType r0 = new HoursType("ACCESS", 0);
            ACCESS = r0;
            HoursType r1 = new HoursType("BREAKFAST", 1);
            BREAKFAST = r1;
            HoursType r3 = new HoursType("BRUNCH", 2);
            BRUNCH = r3;
            HoursType r5 = new HoursType("DELIVERY", 3);
            DELIVERY = r5;
            HoursType r7 = new HoursType("DINNER", 4);
            DINNER = r7;
            HoursType r9 = new HoursType("DRIVE_THROUGH", 5);
            DRIVE_THROUGH = r9;
            HoursType r11 = new HoursType("HAPPY_HOUR", 6);
            HAPPY_HOUR = r11;
            HoursType r13 = new HoursType("KITCHEN", 7);
            KITCHEN = r13;
            HoursType r15 = new HoursType("LUNCH", 8);
            LUNCH = r15;
            HoursType r14 = new HoursType("ONLINE_SERVICE_HOURS", 9);
            ONLINE_SERVICE_HOURS = r14;
            HoursType r12 = new HoursType("PICKUP", 10);
            PICKUP = r12;
            HoursType r10 = new HoursType("SENIOR_HOURS", 11);
            SENIOR_HOURS = r10;
            HoursType r8 = new HoursType("TAKEOUT", 12);
            TAKEOUT = r8;
            zza = new HoursType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
            CREATOR = new zzbo();
        }

        private HoursType(String r1, int r2) {
            super(r1, r2);
        }

        @RecentlyNonNull
        public static HoursType valueOf(@RecentlyNonNull String r1) {
            return (HoursType) Enum.valueOf(HoursType.class, r1);
        }

        @RecentlyNonNull
        public static HoursType[] values() {
            return (HoursType[]) zza.clone();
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

    public OpeningHours() {
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzm r0 = new zzm();
        r0.setPeriods(new ArrayList());
        r0.setSpecialDays(new ArrayList());
        r0.setWeekdayText(new ArrayList());
        return r0;
    }

    @RecentlyNullable
    public abstract HoursType getHoursType();

    @RecentlyNonNull
    public abstract List<Period> getPeriods();

    @RecentlyNonNull
    public abstract List<SpecialDay> getSpecialDays();

    @RecentlyNonNull
    public abstract List<String> getWeekdayText();
}
