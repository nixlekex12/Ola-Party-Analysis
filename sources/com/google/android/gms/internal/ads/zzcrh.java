package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrh implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcrh(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcra r0 = (zzcra) this.zza.zzb();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        if (((JSONObject) this.zzc.zzb()) != null) goto L5;
        Set r2 = Collections.emptySet();
    L6:
        zzhkx.zzb(r2);
        return r2;
    L5:
        r2 = Collections.singleton(new zzdha(r0, r1));
        goto L6
    }
}
