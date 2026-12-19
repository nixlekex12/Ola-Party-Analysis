package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.FloatRange;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzkc;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class PlaceLikelihood implements Parcelable {
    public PlaceLikelihood() {
    }

    @RecentlyNonNull
    public static PlaceLikelihood newInstance(@RecentlyNonNull Place r5, @FloatRange double r6) {
        Double r0 = Double.valueOf(0.0d);
        Double r1 = Double.valueOf(1.0d);
        zzkc r2 = zzkc.zzb(r0, r1);
        Double r3 = Double.valueOf(r6);
        zziy.zzh(r2.zzd(r3), "Likelihood must not be out-of-range: %s to %s, but was: %s.", r0, r1, r3);
        return new zzba(r5, r6);
    }

    @FloatRange
    public abstract double getLikelihood();

    @RecentlyNonNull
    public abstract Place getPlace();
}
