package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.query.QueryInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg {

    @Nullable
    private final QueryInfo zza;
    private final String zzb;
    private final long zzc;
    private final int zzd;
    private final AtomicBoolean zze;

    public zzg(@Nullable QueryInfo r3, String r4, long r5, int r7) {
        this.zze = new AtomicBoolean(false);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r7;
    }

    public final int zza() {
        return this.zzd;
    }

    @Nullable
    public final QueryInfo zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final void zzd() {
        this.zze.set(true);
    }

    public final boolean zze() {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        if (this.zzc > r0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzf() {
        return this.zze.get();
    }
}
