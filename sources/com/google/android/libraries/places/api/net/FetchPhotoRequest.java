package com.google.android.libraries.places.api.net;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.internal.zzgl;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class FetchPhotoRequest implements zzgl {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public FetchPhotoRequest build() {
            PhotoMetadata r0 = zza();
            if (getMaxWidth() != null) goto L13;
            if (getMaxHeight() != null) goto L13;
            int r1 = r0.getWidth();
            if (r1 <= 0) goto L9;
            setMaxWidth(Integer.valueOf(r1));
        L9:
            int r2 = r0.getHeight();
            if (r2 <= 0) goto L13;
            setMaxHeight(Integer.valueOf(r2));
        L13:
            return zzc();
        }

        @RecentlyNullable
        public abstract CancellationToken getCancellationToken();

        @RecentlyNullable
        public abstract Integer getMaxHeight();

        @RecentlyNullable
        public abstract Integer getMaxWidth();

        @RecentlyNonNull
        public abstract Builder setCancellationToken(@Nullable CancellationToken r1);

        @RecentlyNonNull
        public abstract Builder setMaxHeight(@IntRange @Nullable Integer r1);

        @RecentlyNonNull
        public abstract Builder setMaxWidth(@IntRange @Nullable Integer r1);

        @Nullable
        abstract PhotoMetadata zza();

        abstract FetchPhotoRequest zzc();
    }

    public FetchPhotoRequest() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull PhotoMetadata r1) {
        zza r0 = new zza();
        r0.zzb(r1);
        return r0;
    }

    @RecentlyNonNull
    public static FetchPhotoRequest newInstance(@RecentlyNonNull PhotoMetadata r0) {
        return builder(r0).build();
    }

    @Override // com.google.android.libraries.places.internal.zzgl
    @RecentlyNullable
    public abstract CancellationToken getCancellationToken();

    @IntRange
    @RecentlyNullable
    public abstract Integer getMaxHeight();

    @IntRange
    @RecentlyNullable
    public abstract Integer getMaxWidth();

    @RecentlyNonNull
    public abstract PhotoMetadata getPhotoMetadata();
}
