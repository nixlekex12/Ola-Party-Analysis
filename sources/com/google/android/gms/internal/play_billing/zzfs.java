package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfs extends zzcb implements zzdg {
    private static final zzfs zzb = null;
    private int zzd;
    private int zze;
    private String zzf;

    static {
        zzfs r0 = new zzfs();
        zzb = r0;
        zzcb.zzp(zzfs.class, r0);
    }

    private zzfs() {
        this.zzf = "";
    }

    static /* synthetic */ zzfs zzv() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzfq r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzfr(r8);
    L17:
        return new zzfs();
    L19:
        return zzcb.zzm(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzfo.zza, "zzf"});
    L21:
        return (byte) 1;
    }
}
