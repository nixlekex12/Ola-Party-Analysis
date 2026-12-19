package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgo extends zzkc implements zzlk {
    private static final zzgo zza = null;
    private zzkj zze;

    static {
        zzgo r0 = new zzgo();
        zza = r0;
        zzkc.zzbM(zzgo.class, r0);
    }

    private zzgo() {
        this.zze = zzkc.zzbG();
    }

    static /* synthetic */ zzgo zzb() {
        return zza;
    }

    public static zzgo zzc() {
        return zza;
    }

    public final int zza() {
        return this.zze.size();
    }

    public final List zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r2, Object r3, Object r4) {
        int r5 = r2 - 1;
        if (r5 == 0) goto L22;
        if (r5 == 2) goto L20;
        if (r5 == 3) goto L18;
        zzgm r6 = null;
        if (r5 == 4) goto L16;
        if (r5 == 5) goto L14;
        return null;
    L14:
        return zza;
    L16:
        return new zzgn(r6);
    L18:
        return new zzgo();
    L20:
        return zzkc.zzbL(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzgq.class});
    L22:
        return (byte) 1;
    }
}
