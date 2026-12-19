package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class SpecialDay implements Parcelable {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public abstract SpecialDay build();

        @RecentlyNonNull
        public abstract LocalDate getDate();

        public abstract boolean isExceptional();

        @RecentlyNonNull
        public abstract Builder setDate(@RecentlyNonNull LocalDate r1);

        @RecentlyNonNull
        public abstract Builder setExceptional(boolean r1);
    }

    public SpecialDay() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull LocalDate r1) {
        zzz r0 = new zzz();
        r0.setDate(r1);
        r0.setExceptional(false);
        return r0;
    }

    @RecentlyNonNull
    public abstract LocalDate getDate();

    public abstract boolean isExceptional();
}
