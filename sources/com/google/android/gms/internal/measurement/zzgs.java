package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgs extends zzkc implements zzlk {
    private static final zzgs zza = null;
    private int zze;
    private zzkj zzf;
    private zzgo zzg;

    static {
        zzgs r0 = new zzgs();
        zza = r0;
        zzkc.zzbM(zzgs.class, r0);
    }

    private zzgs() {
        this.zzf = zzkc.zzbG();
    }

    static /* synthetic */ zzgs zzb() {
        return zza;
    }

    public final zzgo zza() {
        zzgo r0 = this.zzg;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgo.zzc();
    }

    public final List zzc() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzgm r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zza;
    L15:
        return new zzgr(r8);
    L17:
        return new zzgs();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", zzgx.class, "zzg"});
    L21:
        return (byte) 1;
    }
}
