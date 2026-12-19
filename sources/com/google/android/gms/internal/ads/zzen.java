package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzen {
    private static final String zzc = null;
    private static final String zzd = null;
    public final String zza;
    public final int zzb;

    static {
        zzc = Integer.toString(0, 36);
        zzd = Integer.toString(1, 36);
    }

    public zzen(String r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final Bundle zza() {
        Bundle r0 = new Bundle();
        r0.putString(zzc, this.zza);
        r0.putInt(zzd, this.zzb);
        return r0;
    }
}
