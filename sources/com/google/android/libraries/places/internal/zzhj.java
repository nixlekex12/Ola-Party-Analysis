package com.google.android.libraries.places.internal;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class zzhj implements Parcelable {
    public zzhj() {
    }

    public static zzhi zzn(AutocompleteActivityMode r2, List r3, zzhh r4) {
        zzgz r0 = new zzgz();
        r0.zza(new ArrayList());
        r0.zzl(new ArrayList());
        r0.zzf(r2);
        r0.zzh(r3);
        r0.zzg(r4);
        r0.zzi(0);
        r0.zzj(0);
        return r0;
    }

    public abstract int zza();

    public abstract int zzb();

    @Nullable
    public abstract LocationBias zzc();

    @Nullable
    public abstract LocationRestriction zzd();

    @Nullable
    @Deprecated
    public abstract TypeFilter zze();

    public abstract zzhh zzf();

    public abstract zzhi zzg();

    public abstract AutocompleteActivityMode zzh();

    public abstract zzjq zzi();

    public abstract zzjq zzj();

    public abstract zzjq zzk();

    @Nullable
    public abstract String zzl();

    @Nullable
    public abstract String zzm();
}
