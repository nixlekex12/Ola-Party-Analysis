package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.libraries.places.internal.zzjq;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AutocompletePrediction implements Parcelable {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public AutocompletePrediction build() {
            AutocompletePrediction r0 = zze();
            setPlaceTypes(zzjq.zzj(r0.getPlaceTypes()));
            List r1 = r0.zzd();
            if (r1 == null) goto L5;
            zza(zzjq.zzj(r1));
        L5:
            List r2 = r0.zze();
            if (r2 == null) goto L8;
            zzc(zzjq.zzj(r2));
        L8:
            List r3 = r0.zzf();
            if (r3 == null) goto L12;
            zzd(zzjq.zzj(r3));
        L12:
            return zze();
        }

        @RecentlyNullable
        public abstract Integer getDistanceMeters();

        @RecentlyNonNull
        public abstract String getFullText();

        @RecentlyNonNull
        public abstract List<Place.Type> getPlaceTypes();

        @RecentlyNonNull
        public abstract String getPrimaryText();

        @RecentlyNonNull
        public abstract String getSecondaryText();

        @RecentlyNonNull
        public abstract Builder setDistanceMeters(@Nullable Integer r1);

        @RecentlyNonNull
        public abstract Builder setFullText(@RecentlyNonNull String r1);

        @RecentlyNonNull
        public abstract Builder setPlaceTypes(@RecentlyNonNull List<Place.Type> r1);

        @RecentlyNonNull
        public abstract Builder setPrimaryText(@RecentlyNonNull String r1);

        @RecentlyNonNull
        public abstract Builder setSecondaryText(@RecentlyNonNull String r1);

        @RecentlyNonNull
        public abstract Builder zza(@Nullable List r1);

        @RecentlyNonNull
        public abstract Builder zzc(@Nullable List r1);

        @RecentlyNonNull
        public abstract Builder zzd(@Nullable List r1);

        abstract AutocompletePrediction zze();
    }

    public AutocompletePrediction() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String r1) {
        zzd r0 = new zzd();
        r0.zzb(r1);
        r0.setPlaceTypes(new ArrayList());
        r0.setFullText("");
        r0.setPrimaryText("");
        r0.setSecondaryText("");
        return r0;
    }

    private static final SpannableString zzg(String r4, @Nullable List r5, @Nullable CharacterStyle r6) {
        SpannableString r0 = new SpannableString(r4);
        if (r4.length() == 0) goto L11;
        if (r6 == null) goto L11;
        if (r5 == null) goto L11;
        Iterator r7 = r5.iterator();
    L9:
        if (r7.hasNext() == false) goto L11;
        zzbk r8 = (zzbk) r7.next();
        r0.setSpan(CharacterStyle.wrap(r6), r8.zzb(), r8.zzb() + r8.zza(), 0);
    L11:
        return r0;
    }

    @RecentlyNullable
    public abstract Integer getDistanceMeters();

    @RecentlyNonNull
    public SpannableString getFullText(@Nullable CharacterStyle r3) {
        return zzg(zza(), zzd(), r3);
    }

    @RecentlyNonNull
    public abstract String getPlaceId();

    @RecentlyNonNull
    public abstract List<Place.Type> getPlaceTypes();

    @RecentlyNonNull
    public SpannableString getPrimaryText(@Nullable CharacterStyle r3) {
        return zzg(zzb(), zze(), r3);
    }

    @RecentlyNonNull
    public SpannableString getSecondaryText(@Nullable CharacterStyle r3) {
        return zzg(zzc(), zzf(), r3);
    }

    abstract String zza();

    abstract String zzb();

    abstract String zzc();

    @Nullable
    abstract List zzd();

    @Nullable
    abstract List zze();

    @Nullable
    abstract List zzf();
}
