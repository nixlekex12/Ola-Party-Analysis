package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfb extends zzcb implements zzdg {
    private static final zzfb zzb = null;
    private int zzd;
    private int zze;
    private Object zzf;
    private int zzg;
    private zzfj zzh;
    private zzfs zzi;

    static {
        zzfb r0 = new zzfb();
        zzb = r0;
        zzcb.zzp(zzfb.class, r0);
    }

    private zzfb() {
    }

    static /* synthetic */ void zzA(zzfb r0, int r1) {
        r0.zzg = r1 - 1;
        r0.zzd |= 1;
    }

    public static zzfa zzv() {
        return (zzfa) zzb.zzg();
    }

    static /* synthetic */ zzfb zzw() {
        return zzb;
    }

    public static zzfb zzx(byte[] r1, zzbn r2) throws zzci {
        return (zzfb) zzcb.zzj(zzb, r1, r2);
    }

    static /* synthetic */ void zzy(zzfb r0, zzfj r1) {
        r1.getClass();
        r0.zzh = r1;
        r0.zzd |= 2;
    }

    static /* synthetic */ void zzz(zzfb r0, zzfw r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zze = 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzez r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzfa(r10);
    L16:
        return new zzfb();
    L18:
        return zzcb.zzm(zzb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzfc.zza, "zzh", "zzi", zzfw.class});
    L20:
        return (byte) 1;
    }
}
