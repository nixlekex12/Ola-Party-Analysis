package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgq extends zzkc implements zzlk {
    private static final zzgq zza = null;
    private int zze;
    private String zzf;
    private zzkj zzg;

    static {
        zzgq r0 = new zzgq();
        zza = r0;
        zzkc.zzbM(zzgq.class, r0);
    }

    private zzgq() {
        this.zzf = "";
        this.zzg = zzkc.zzbG();
    }

    static /* synthetic */ zzgq zza() {
        return zza;
    }

    public final String zzb() {
        return this.zzf;
    }

    public final List zzc() {
        return this.zzg;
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
        return new zzgp(r8);
    L17:
        return new zzgq();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", zzgx.class});
    L21:
        return (byte) 1;
    }
}
