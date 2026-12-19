package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.internal.zziy;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class PhotoMetadata implements Parcelable {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public PhotoMetadata build() {
            PhotoMetadata r0 = zzb();
            int r1 = r0.getWidth();
            boolean r2 = false;
            if (r1 < 0) goto L5;
            boolean r4 = true;
        L6:
            zziy.zzl(r4, "Width must not be < 0, but was: %s.", r1);
            int r3 = r0.getHeight();
            if (r3 < 0) goto L9;
            r2 = true;
        L9:
            zziy.zzl(r2, "Height must not be < 0, but was: %s.", r3);
            zziy.zzk(!TextUtils.isEmpty(r0.zza()), "PhotoReference must not be null or empty.");
            return r0;
        L5:
            r4 = false;
            goto L6
        }

        @RecentlyNonNull
        public abstract String getAttributions();

        @IntRange
        public abstract int getHeight();

        @IntRange
        public abstract int getWidth();

        @RecentlyNonNull
        public abstract Builder setAttributions(@RecentlyNonNull String r1);

        @RecentlyNonNull
        public abstract Builder setHeight(@IntRange int r1);

        @RecentlyNonNull
        public abstract Builder setWidth(@IntRange int r1);

        abstract PhotoMetadata zzb();
    }

    public PhotoMetadata() {
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String r1) {
        zzq r0 = new zzq();
        r0.zza(r1);
        r0.setWidth(0);
        r0.setHeight(0);
        r0.setAttributions("");
        return r0;
    }

    @RecentlyNonNull
    public abstract String getAttributions();

    @IntRange
    public abstract int getHeight();

    @IntRange
    public abstract int getWidth();

    @RecentlyNonNull
    public abstract String zza();
}
