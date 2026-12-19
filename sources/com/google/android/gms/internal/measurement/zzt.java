package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt extends zzai {
    private final zzr zza;

    public zzt(zzr r6) {
        super("internal.logger");
        this.zza = r6;
        this.zze.put("log", new zzs(this, false, true));
        this.zze.put("silent", new zzp(this, "silent"));
        ((zzai) this.zze.get("silent")).zzr("log", new zzs(this, true, true));
        this.zze.put("unmonitored", new zzq(this, "unmonitored"));
        ((zzai) this.zze.get("unmonitored")).zzr("log", new zzs(this, false, false));
    }

    static /* bridge */ /* synthetic */ zzr zzb(zzt r0) {
        return r0.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r1, List r2) {
        return zzap.zzf;
    }
}
