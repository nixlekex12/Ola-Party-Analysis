package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrr extends zzafz implements zzahi {
    private static final zzrr zzb = null;
    private int zzd;
    private zzagg zze;
    private zzagg zzf;
    private zzagg zzg;
    private zzagg zzh;
    private zzagg zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;

    static {
        zzrr r0 = new zzrr();
        zzb = r0;
        zzafz.zzI(zzrr.class, r0);
    }

    private zzrr() {
        this.zze = zzafz.zzA();
        this.zzf = zzafz.zzA();
        this.zzg = zzafz.zzA();
        this.zzh = zzafz.zzA();
        this.zzi = zzafz.zzA();
    }

    static /* synthetic */ zzrr zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzri r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzro(r10);
    L16:
        return new zzrr();
    L18:
        return zzafz.zzF(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0005\u0000\u0001\u0014\u0002\u0014\u0003\u0014\u0004\u0014\u0005\u0014\u0006င\u0000\u0007ဌ\u0001\bဌ\u0002\tဌ\u0003\nင\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzrq.zza, "zzl", zzrp.zza, "zzm", zzrn.zza, "zzn"});
    L20:
        return (byte) 1;
    }
}
