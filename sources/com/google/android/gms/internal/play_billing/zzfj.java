package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfj extends zzcb implements zzdg {
    private static final zzfj zzb = null;
    private int zzd;
    private int zze;
    private String zzf;
    private int zzg;
    private String zzh;

    static {
        zzfj r0 = new zzfj();
        zzb = r0;
        zzcb.zzp(zzfj.class, r0);
    }

    private zzfj() {
        this.zzf = "";
        this.zzh = "";
    }

    public static zzfh zzv() {
        return (zzfh) zzb.zzg();
    }

    static /* synthetic */ zzfj zzw() {
        return zzb;
    }

    static /* synthetic */ void zzx(zzfj r1, int r2) {
        r1.zzd |= 1;
        r1.zze = r2;
    }

    static /* synthetic */ void zzy(zzfj r1, String r2) {
        r2.getClass();
        r1.zzd |= 2;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzz(zzfj r0, int r1) {
        r0.zzg = r1 - 1;
        r0.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzfg r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzfh(r10);
    L16:
        return new zzfj();
    L18:
        return zzcb.zzm(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", zzfi.zza, "zzh"});
    L20:
        return (byte) 1;
    }
}
