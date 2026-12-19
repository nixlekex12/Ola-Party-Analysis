package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue.Builder
public abstract class zzhi {
    public zzhi() {
    }

    public abstract zzhi zza(List r1);

    public abstract zzhi zzb(@Nullable String r1);

    public abstract zzhi zzc(@Nullable String r1);

    public abstract zzhi zzd(@Nullable LocationBias r1);

    public abstract zzhi zze(@Nullable LocationRestriction r1);

    public abstract zzhi zzf(AutocompleteActivityMode r1);

    public abstract zzhi zzg(zzhh r1);

    public abstract zzhi zzh(List r1);

    public abstract zzhi zzi(int r1);

    public abstract zzhi zzj(int r1);

    @Deprecated
    public abstract zzhi zzk(@Nullable TypeFilter r1);

    public abstract zzhi zzl(List r1);

    public abstract zzhj zzm();

    @Deprecated
    public final zzhi zzn(@Nullable String r1) {
        if (r1 != null) goto L4;
        zzjq r2 = zzjq.zzl();
    L6:
        return zza(r2);
    L4:
        r2 = zzjq.zzm(r1);
        goto L6
    }
}
