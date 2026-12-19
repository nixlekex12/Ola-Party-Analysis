package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzva {
    private final zzaea zza;
    private final Map zzb;
    private final Set zzc;
    private final Map zzd;
    private zzha zze;
    private final zzalt zzf;

    public zzva(zzaea r1, zzalt r2) {
        this.zza = r1;
        this.zzf = r2;
        this.zzb = new HashMap();
        this.zzc = new HashSet();
        this.zzd = new HashMap();
    }

    public final void zza(zzha r2) {
        if (r2 == this.zze) goto L6;
        this.zze = r2;
        this.zzb.clear();
        this.zzd.clear();
        return;
    }
}
