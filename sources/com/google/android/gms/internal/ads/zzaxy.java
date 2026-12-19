package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzaxy implements zzfth {
    private final zzfrg zza;
    private final zzfrx zzb;
    private final zzayl zzc;
    private final zzaxx zzd;
    private final zzaxh zze;
    private final zzayn zzf;
    private final zzayf zzg;
    private final zzaxw zzh;

    zzaxy(@NonNull zzfrg r1, @NonNull zzfrx r2, @NonNull zzayl r3, @NonNull zzaxx r4, @Nullable zzaxh r5, @Nullable zzayn r6, @Nullable zzayf r7, @Nullable zzaxw r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    private final Map zze() {
        HashMap r0 = new HashMap();
        zzfrg r1 = this.zza;
        zzaus r2 = this.zzb.zzb();
        r0.put("v", r1.zzb());
        r0.put("gms", Boolean.valueOf(this.zza.zzc()));
        r0.put("int", r2.zzi());
        r0.put("up", Boolean.valueOf(this.zzd.zza()));
        r0.put("t", new Throwable());
        zzayf r3 = this.zzg;
        if (r3 == null) goto L5;
        r0.put("tcq", Long.valueOf(r3.zzc()));
        r0.put("tpq", Long.valueOf(this.zzg.zzg()));
        r0.put("tcv", Long.valueOf(this.zzg.zzd()));
        r0.put("tpv", Long.valueOf(this.zzg.zzh()));
        r0.put("tchv", Long.valueOf(this.zzg.zzb()));
        r0.put("tphv", Long.valueOf(this.zzg.zzf()));
        r0.put("tcc", Long.valueOf(this.zzg.zza()));
        r0.put("tpc", Long.valueOf(this.zzg.zze()));
    L5:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzfth
    public final Map zza() {
        zzayl r0 = this.zzc;
        Map r1 = zze();
        r1.put("lts", Long.valueOf(r0.zza()));
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfth
    public final Map zzb() {
        zzfrg r0 = this.zza;
        zzfrx r1 = this.zzb;
        Map r2 = zze();
        zzaus r3 = r1.zza();
        r2.put("gai", Boolean.valueOf(r0.zzd()));
        r2.put("did", r3.zzh());
        r2.put("dst", Integer.valueOf(r3.zzc().zza()));
        r2.put("doo", Boolean.valueOf(r3.zzaq()));
        zzaxh r4 = this.zze;
        if (r4 == null) goto L5;
        r2.put("nt", Long.valueOf(r4.zza()));
    L5:
        zzayn r5 = this.zzf;
        if (r5 == null) goto L8;
        r2.put("vs", Long.valueOf(r5.zzc()));
        r2.put("vf", Long.valueOf(this.zzf.zzb()));
    L8:
        return r2;
    }

    @Override // com.google.android.gms.internal.ads.zzfth
    public final Map zzc() {
        zzaxw r0 = this.zzh;
        Map r1 = zze();
        if (r0 == null) goto L5;
        r1.put("vst", r0.zza());
    L5:
        return r1;
    }

    final void zzd(View r2) {
        this.zzc.zzd(r2);
    }
}
