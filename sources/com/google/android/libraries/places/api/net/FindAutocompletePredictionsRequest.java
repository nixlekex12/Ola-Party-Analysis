package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.internal.zzgl;
import com.google.android.libraries.places.internal.zzjq;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class FindAutocompletePredictionsRequest implements zzgl {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public FindAutocompletePredictionsRequest build() {
            setCountries(zzjq.zzj(getCountries()));
            setTypesFilter(zzjq.zzj(getTypesFilter()));
            return zza();
        }

        @RecentlyNullable
        public abstract CancellationToken getCancellationToken();

        @RecentlyNonNull
        public abstract List<String> getCountries();

        @RecentlyNullable
        public abstract LocationBias getLocationBias();

        @RecentlyNullable
        public abstract LocationRestriction getLocationRestriction();

        @RecentlyNullable
        public abstract LatLng getOrigin();

        @RecentlyNullable
        public abstract String getQuery();

        @RecentlyNullable
        public abstract AutocompleteSessionToken getSessionToken();

        @RecentlyNullable
        @Deprecated
        public abstract TypeFilter getTypeFilter();

        @RecentlyNonNull
        public abstract List<String> getTypesFilter();

        @RecentlyNonNull
        public abstract Builder setCancellationToken(@Nullable CancellationToken r1);

        @RecentlyNonNull
        public abstract Builder setCountries(@RecentlyNonNull List<String> r1);

        @RecentlyNonNull
        public Builder setCountries(@RecentlyNonNull String... r1) {
            return setCountries(zzjq.zzk(r1));
        }

        @RecentlyNonNull
        @Deprecated
        public Builder setCountry(@Nullable String r1) {
            if (r1 != null) goto L4;
            zzjq r2 = zzjq.zzl();
        L5:
            setCountries(r2);
            return this;
        L4:
            r2 = zzjq.zzm(r1);
            goto L5
        }

        @RecentlyNonNull
        public abstract Builder setLocationBias(@Nullable LocationBias r1);

        @RecentlyNonNull
        public abstract Builder setLocationRestriction(@Nullable LocationRestriction r1);

        @RecentlyNonNull
        public abstract Builder setOrigin(@Nullable LatLng r1);

        @RecentlyNonNull
        public abstract Builder setQuery(@Nullable String r1);

        @RecentlyNonNull
        public abstract Builder setSessionToken(@Nullable AutocompleteSessionToken r1);

        @RecentlyNonNull
        @Deprecated
        public abstract Builder setTypeFilter(@Nullable TypeFilter r1);

        @RecentlyNonNull
        public abstract Builder setTypesFilter(@RecentlyNonNull List<String> r1);

        abstract FindAutocompletePredictionsRequest zza();
    }

    public FindAutocompletePredictionsRequest() {
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzi r0 = new zzi();
        r0.setCountries(new ArrayList());
        r0.setTypesFilter(new ArrayList());
        return r0;
    }

    @RecentlyNonNull
    public static FindAutocompletePredictionsRequest newInstance(@Nullable String r1) {
        Builder r0 = builder();
        r0.setQuery(r1);
        return r0.build();
    }

    @Override // com.google.android.libraries.places.internal.zzgl
    @RecentlyNullable
    public abstract CancellationToken getCancellationToken();

    @RecentlyNonNull
    public abstract List<String> getCountries();

    @RecentlyNullable
    @Deprecated
    public String getCountry() {
        if (getCountries().size() > 1) goto L11;
        Iterator<T> r0 = getCountries().iterator();
        if (r0.hasNext() == false) goto L7;
        Object r1 = r0.next();
    L9:
        return (String) r1;
    L7:
        r1 = null;
        goto L9
    L11:
        throw new UnsupportedOperationException("Multiple countries found in this request - use getCountries() instead of getCountry().");
    }

    @RecentlyNullable
    public abstract LocationBias getLocationBias();

    @RecentlyNullable
    public abstract LocationRestriction getLocationRestriction();

    @RecentlyNullable
    public abstract LatLng getOrigin();

    @RecentlyNullable
    public abstract String getQuery();

    @RecentlyNullable
    public abstract AutocompleteSessionToken getSessionToken();

    @RecentlyNullable
    @Deprecated
    public abstract TypeFilter getTypeFilter();

    @RecentlyNonNull
    public abstract List<String> getTypesFilter();
}
