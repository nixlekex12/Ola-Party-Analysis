package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzgl;
import com.google.android.libraries.places.internal.zzjq;
import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class FetchPlaceRequest implements zzgl {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public FetchPlaceRequest build() {
            zza(zzjq.zzj(zzc().getPlaceFields()));
            return zzc();
        }

        @RecentlyNullable
        public abstract CancellationToken getCancellationToken();

        @RecentlyNullable
        public abstract AutocompleteSessionToken getSessionToken();

        @RecentlyNonNull
        public abstract Builder setCancellationToken(@Nullable CancellationToken r1);

        @RecentlyNonNull
        public abstract Builder setSessionToken(@Nullable AutocompleteSessionToken r1);

        abstract Builder zza(List r1);

        abstract FetchPlaceRequest zzc();
    }

    public FetchPlaceRequest() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String r1, @RecentlyNonNull List<Place.Field> r2) {
        zze r0 = new zze();
        r0.zzb(r1);
        r0.zza(r2);
        return r0;
    }

    @RecentlyNonNull
    public static FetchPlaceRequest newInstance(@RecentlyNonNull String r0, @RecentlyNonNull List<Place.Field> r1) {
        return builder(r0, r1).build();
    }

    @Override // com.google.android.libraries.places.internal.zzgl
    @RecentlyNullable
    public abstract CancellationToken getCancellationToken();

    @RecentlyNonNull
    public abstract List<Place.Field> getPlaceFields();

    @RecentlyNonNull
    public abstract String getPlaceId();

    @RecentlyNullable
    public abstract AutocompleteSessionToken getSessionToken();
}
