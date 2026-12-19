package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaw {

    @Nullable
    private String zza;

    @Nullable
    private Uri zzb;
    private final zzay zzc;
    private final zzbf zzd;
    private final List zze;
    private final zzgbc zzf;
    private final zzbi zzg;
    private final zzbq zzh;

    public zzaw() {
        this.zzc = new zzay();
        this.zzd = new zzbf(null);
        this.zze = Collections.emptyList();
        this.zzf = zzgbc.zzm();
        this.zzg = new zzbi();
        this.zzh = zzbq.zza;
    }

    public final zzaw zza(String r1) {
        this.zza = r1;
        return this;
    }

    public final zzaw zzb(@Nullable Uri r1) {
        this.zzb = r1;
        return this;
    }

    public final zzbu zzc() {
        Uri r2 = this.zzb;
        if (r2 == null) goto L5;
        zzbn r18 = new zzbn(r2, null, null, null, this.zze, null, this.zzf, null, -9223372036854775807L, null);
    L6:
        String r3 = this.zza;
        if (r3 != null) goto L10;
        r3 = "";
    L10:
        return new zzbu(r3, new zzbc(this.zzc, null), r18, new zzbk(this.zzg, null), zzca.zza, this.zzh, null);
    L5:
        r18 = null;
        goto L6
    }
}
