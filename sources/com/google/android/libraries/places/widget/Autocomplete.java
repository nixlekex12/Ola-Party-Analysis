package com.google.android.libraries.places.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.internal.zzgt;
import com.google.android.libraries.places.internal.zzhh;
import com.google.android.libraries.places.internal.zzhi;
import com.google.android.libraries.places.internal.zzhj;
import com.google.android.libraries.places.internal.zzhm;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Autocomplete {

    public static class IntentBuilder {
        private final zzhi zza;

        public IntentBuilder(zzhj r1) {
            this.zza = r1.zzg();
        }

        public IntentBuilder(@RecentlyNonNull AutocompleteActivityMode r2, @RecentlyNonNull List<Place.Field> r3) {
            this.zza = zzhj.zzn(r2, r3, zzhh.zzb);
        }

        @RecentlyNonNull
        public Intent build(@RecentlyNonNull Context r6) {
            Intent r0 = new Intent(r6, AutocompleteActivity.class);     // Catch: Throwable -> L10 Error -> L12
            zzhi r1 = this.zza;     // Catch: Throwable -> L10 Error -> L12
            Resources.Theme r7 = r6.getTheme();     // Catch: Throwable -> L10 Error -> L12
            TypedValue r2 = new TypedValue();     // Catch: Throwable -> L10 Error -> L12
            if (r7.resolveAttribute(R.attr.colorPrimary, r2, true) == false) goto L5;
            r1.zzi(r2.data);     // Catch: Throwable -> L10 Error -> L12
        L5:
            TypedValue r3 = new TypedValue();     // Catch: Throwable -> L10 Error -> L12
            if (r7.resolveAttribute(R.attr.colorPrimaryDark, r3, true) == false) goto L8;
            r1.zzj(r3.data);     // Catch: Throwable -> L10 Error -> L12
        L8:
            r0.putExtra("places/AutocompleteOptions", this.zza.zzm());     // Catch: Throwable -> L10 Error -> L12
            return r0;
        L10:
            e = move-exception;
            zzgt.zzb(e);
            throw e;
        }

        @RecentlyNonNull
        public IntentBuilder setCountries(@RecentlyNonNull List<String> r2) {
            this.zza.zza(r2);
            return this;
        }

        @RecentlyNonNull
        @Deprecated
        public IntentBuilder setCountry(@Nullable String r2) {
            this.zza.zzn(r2);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setHint(@Nullable String r2) {
            this.zza.zzb(r2);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setInitialQuery(@Nullable String r2) {
            this.zza.zzc(r2);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setLocationBias(@Nullable LocationBias r2) {
            this.zza.zzd(r2);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setLocationRestriction(@Nullable LocationRestriction r2) {
            this.zza.zze(r2);
            return this;
        }

        @RecentlyNonNull
        @Deprecated
        public IntentBuilder setTypeFilter(@Nullable TypeFilter r2) {
            this.zza.zzk(r2);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setTypesFilter(@RecentlyNonNull List<String> r2) {
            this.zza.zzl(r2);
            return this;
        }

        public final IntentBuilder zza(zzhh r2) {
            this.zza.zzg(r2);
            return this;
        }
    }

    private Autocomplete() {
    }

    @RecentlyNonNull
    public static Place getPlaceFromIntent(@RecentlyNonNull Intent r0) {
        return zzhm.zzb(r0);
    }

    @RecentlyNonNull
    public static Status getStatusFromIntent(@RecentlyNonNull Intent r0) {
        return zzhm.zza(r0);
    }
}
