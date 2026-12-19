package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class TimeOfWeek implements Parcelable {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public abstract TimeOfWeek build();

        @RecentlyNullable
        public abstract LocalDate getDate();

        @RecentlyNonNull
        public abstract DayOfWeek getDay();

        @RecentlyNonNull
        public abstract LocalTime getTime();

        public abstract boolean isTruncated();

        @RecentlyNonNull
        public abstract Builder setDate(@Nullable LocalDate r1);

        @RecentlyNonNull
        public abstract Builder setDay(@RecentlyNonNull DayOfWeek r1);

        @RecentlyNonNull
        public abstract Builder setTime(@RecentlyNonNull LocalTime r1);

        @RecentlyNonNull
        public abstract Builder setTruncated(boolean r1);
    }

    public TimeOfWeek() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull DayOfWeek r1, @RecentlyNonNull LocalTime r2) {
        zzab r0 = new zzab();
        r0.setDay(r1);
        r0.setTime(r2);
        r0.setTruncated(false);
        return r0;
    }

    @RecentlyNonNull
    public static TimeOfWeek newInstance(@RecentlyNonNull DayOfWeek r0, @RecentlyNonNull LocalTime r1) {
        Builder r2 = builder(r0, r1);
        r2.setTruncated(false);
        return r2.build();
    }

    @RecentlyNullable
    public abstract LocalDate getDate();

    @RecentlyNonNull
    public abstract DayOfWeek getDay();

    @RecentlyNonNull
    public abstract LocalTime getTime();

    public abstract boolean isTruncated();
}
