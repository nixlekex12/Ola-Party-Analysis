package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzjq;
import com.google.auto.value.AutoValue;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AddressComponent implements Parcelable {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public AddressComponent build() {
            AddressComponent r0 = zzc();
            zziy.zzk(!r0.getName().isEmpty(), "Name must not be empty.");
            List<String> r1 = r0.getTypes();
            Iterator<String> r2 = r1.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            zziy.zzk(!TextUtils.isEmpty(r2.next()), "Types must not contain null or empty values.");
            goto L4
        L6:
            zzb(zzjq.zzj(r1));
            return zzc();
        }

        @RecentlyNullable
        public abstract String getShortName();

        @RecentlyNonNull
        public abstract Builder setShortName(@Nullable String r1);

        abstract Builder zzb(List r1);

        abstract AddressComponent zzc();
    }

    public AddressComponent() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String r1, @RecentlyNonNull List<String> r2) {
        zza r0 = new zza();
        r0.zza(r1);
        r0.zzb(r2);
        return r0;
    }

    @RecentlyNonNull
    public abstract String getName();

    @RecentlyNullable
    public abstract String getShortName();

    @RecentlyNonNull
    public abstract List<String> getTypes();
}
