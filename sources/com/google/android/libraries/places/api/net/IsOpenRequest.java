package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzgl;
import com.google.android.libraries.places.internal.zziy;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class IsOpenRequest implements zzgl {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public IsOpenRequest build() {
            IsOpenRequest r0 = zza();
            Place r1 = r0.getPlace();
            if (r1 != null) goto L5;
        L9:
            return r0;
        L5:
            if (r1.getId() == null) goto L7;
            boolean r2 = true;
        L8:
            zziy.zze(r2, "Place must have a valid place id.");
            goto L9
        L7:
            r2 = false;
            goto L8
        }

        @RecentlyNullable
        public abstract CancellationToken getCancellationToken();

        @RecentlyNonNull
        public abstract Place getPlace();

        @RecentlyNonNull
        public abstract String getPlaceId();

        public abstract long getUtcTimeMillis();

        @RecentlyNonNull
        public abstract Builder setCancellationToken(@Nullable CancellationToken r1);

        @RecentlyNonNull
        public abstract Builder setPlace(@RecentlyNonNull Place r1);

        @RecentlyNonNull
        public abstract Builder setPlaceId(@RecentlyNonNull String r1);

        @RecentlyNonNull
        public abstract Builder setUtcTimeMillis(long r1);

        abstract IsOpenRequest zza();
    }

    public IsOpenRequest() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull Place r3) {
        zzq r0 = new zzq();
        r0.setPlace(r3);
        r0.setUtcTimeMillis(System.currentTimeMillis());
        return r0;
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull Place r1, long r2) {
        zzq r0 = new zzq();
        r0.setPlace(r1);
        r0.setUtcTimeMillis(r2);
        return r0;
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String r3) {
        zzq r0 = new zzq();
        r0.setPlaceId(r3);
        r0.setUtcTimeMillis(System.currentTimeMillis());
        return r0;
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String r1, long r2) {
        zzq r0 = new zzq();
        r0.setPlaceId(r1);
        r0.setUtcTimeMillis(r2);
        return r0;
    }

    @RecentlyNonNull
    public static IsOpenRequest newInstance(@RecentlyNonNull Place r0) {
        return builder(r0).build();
    }

    @RecentlyNonNull
    public static IsOpenRequest newInstance(@RecentlyNonNull Place r0, long r1) {
        return builder(r0, r1).build();
    }

    @RecentlyNonNull
    public static IsOpenRequest newInstance(@RecentlyNonNull String r0) {
        return builder(r0).build();
    }

    @RecentlyNonNull
    public static IsOpenRequest newInstance(@RecentlyNonNull String r0, long r1) {
        return builder(r0, r1).build();
    }

    @Override // com.google.android.libraries.places.internal.zzgl
    @RecentlyNullable
    public abstract CancellationToken getCancellationToken();

    @RecentlyNullable
    public abstract Place getPlace();

    @RecentlyNullable
    public abstract String getPlaceId();

    public abstract long getUtcTimeMillis();
}
