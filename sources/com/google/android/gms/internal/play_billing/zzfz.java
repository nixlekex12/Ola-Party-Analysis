package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfz extends zzcb implements zzdg {
    private static final zzfz zzb = null;
    private int zzd;
    private int zze;
    private Object zzf;
    private zzfm zzg;

    static {
        zzfz r0 = new zzfz();
        zzb = r0;
        zzcb.zzp(zzfz.class, r0);
    }

    private zzfz() {
    }

    static /* synthetic */ void zzA(zzfz r0, zzff r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zze = 3;
    }

    public static zzfy zzv() {
        return (zzfy) zzb.zzg();
    }

    static /* synthetic */ zzfz zzw() {
        return zzb;
    }

    static /* synthetic */ void zzx(zzfz r0, zzgd r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zze = 4;
    }

    static /* synthetic */ void zzy(zzfz r0, zzfm r1) {
        r0.zzg = r1;
        r0.zzd |= 1;
    }

    static /* synthetic */ void zzz(zzfz r0, zzfb r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zze = 2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzfx r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzfy(r10);
    L16:
        return new zzfz();
    L18:
        return zzcb.zzm(zzb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzfb.class, zzff.class, zzgd.class});
    L20:
        return (byte) 1;
    }
}
