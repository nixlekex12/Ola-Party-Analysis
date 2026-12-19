package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzph extends zzafz implements zzahi {
    private static final zzph zzb = null;
    private int zzd;
    private int zze;
    private zzpj zzf;
    private zzpl zzg;
    private zzaej zzh;
    private zzpn zzi;
    private byte zzj;

    static {
        zzph r0 = new zzph();
        zzb = r0;
        zzafz.zzI(zzph.class, r0);
    }

    private zzph() {
        this.zzj = 2;
        this.zze = 1;
    }

    static /* synthetic */ zzph zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L23;
        byte r10 = 1;
        if (r9 == 2) goto L21;
        if (r9 == 3) goto L19;
        zzpe r3 = null;
        if (r9 == 4) goto L17;
        if (r9 == 5) goto L15;
        if (r7 != null) goto L12;
        r10 = 0;
    L12:
        this.zzj = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzpf(r3);
    L19:
        return new zzph();
    L21:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005ဉ\u0004", new Object[]{"zzd", "zze", zzpg.zza, "zzf", "zzg", "zzh", "zzi"});
    L23:
        return Byte.valueOf(this.zzj);
    }
}
