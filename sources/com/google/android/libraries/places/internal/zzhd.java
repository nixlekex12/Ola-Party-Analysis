package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhd extends zzhk {
    private String zza;
    private zzjq zzb;
    private Place zzc;
    private AutocompletePrediction zzd;
    private Status zze;
    private int zzf;

    zzhd() {
    }

    @Override // com.google.android.libraries.places.internal.zzhk
    public final zzhk zza(Place r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhk
    public final zzhk zzb(AutocompletePrediction r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhk
    public final zzhk zzc(List r1) {
        this.zzb = zzjq.zzj(r1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhk
    public final zzhk zzd(String r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhk
    public final zzhk zze(Status r1) {
        this.zze = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhk
    public final zzhl zzf() {
        int r1 = this.zzf;
        if (r1 == 0) goto L7;
        return new zzhf(r1, this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
    L7:
        throw new IllegalStateException("Missing required properties: type");
    }

    public final zzhk zzg(int r1) {
        this.zzf = r1;
        return this;
    }
}
