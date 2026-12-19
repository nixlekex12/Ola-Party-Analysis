package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzff extends zzcb implements zzdg {
    private static final zzff zzb = null;
    private int zzd;
    private int zze;
    private Object zzf;
    private int zzg;

    static {
        zzff r0 = new zzff();
        zzb = r0;
        zzcb.zzp(zzff.class, r0);
    }

    private zzff() {
    }

    public static zzfe zzv() {
        return (zzfe) zzb.zzg();
    }

    static /* synthetic */ zzff zzw() {
        return zzb;
    }

    static /* synthetic */ void zzx(zzff r0, zzfw r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zze = 2;
    }

    static /* synthetic */ void zzy(zzff r0, int r1) {
        r0.zzg = r1 - 1;
        r0.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzfd r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzfe(r10);
    L16:
        return new zzff();
    L18:
        return zzcb.zzm(zzb, "\u0001\u0002\u0001\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzfc.zza, zzfw.class});
    L20:
        return (byte) 1;
    }
}
