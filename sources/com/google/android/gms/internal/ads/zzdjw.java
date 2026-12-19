package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzdjw implements zzcus {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzhlg zzd;
    private final zzdme zze;

    zzdjw(Map r1, Map r2, Map r3, zzhlg r4, zzdme r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    @Nullable
    public final zzehl zza(int r3, String r4) {
        zzehl r0 = (zzehl) this.zza.get(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (r3 == 1) goto L17;
        if (r3 == 4) goto L10;
        return null;
    L10:
        zzejz r5 = (zzejz) this.zzc.get(r4);
        if (r5 != null) goto L15;
        zzehl r6 = (zzehl) this.zzb.get(r4);
        if (r6 != null) goto L23;
        return null;
    L23:
        return new zzehm(r6, new zzcuv());
    L15:
        return new zzehm(r5, new zzcuu());
    L17:
        if (this.zze.zze() == null) goto L21;
        r6 = ((zzcus) this.zzd.zzb()).zza(r3, r4);
        if (r6 != null) goto L23;
    L21:
        return null;
    }
}
