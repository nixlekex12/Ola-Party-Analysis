package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzep {
    private static final String zzd = null;
    private static final String zze = null;
    private static final String zzf = null;
    public final int zza;
    public final int zzb;
    public final int zzc;

    static {
        zzd = Integer.toString(0, 36);
        zze = Integer.toString(1, 36);
        zzf = Integer.toString(2, 36);
    }

    public zzep(int r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final Bundle zza() {
        Bundle r0 = new Bundle();
        r0.putInt(zzd, this.zza);
        r0.putInt(zze, this.zzb);
        r0.putInt(zzf, this.zzc);
        return r0;
    }
}
