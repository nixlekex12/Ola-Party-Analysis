package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzapy {
    public final int zza;
    public final long zzb;

    private zzapy(int r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzapy zza(zzadv r3, zzfu r4) throws IOException {
        zzadi r5 = (zzadi) r3;
        r5.zzm(r4.zzM(), 0, 8, false);
        r4.zzK(0);
        return new zzapy(r4.zzg(), r4.zzs());
    }
}
