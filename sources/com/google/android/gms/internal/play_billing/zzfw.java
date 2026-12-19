package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfw extends zzcb implements zzdg {
    private static final zzfw zzb = null;
    private int zzd;
    private int zze;

    static {
        zzfw r0 = new zzfw();
        zzb = r0;
        zzcb.zzp(zzfw.class, r0);
    }

    private zzfw() {
    }

    public static zzfu zzv() {
        return (zzfu) zzb.zzg();
    }

    static /* synthetic */ zzfw zzw() {
        return zzb;
    }

    static /* synthetic */ void zzx(zzfw r0, int r1) {
        r0.zze = r1 - 1;
        r0.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzft r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzfu(r7);
    L17:
        return new zzfw();
    L19:
        return zzcb.zzm(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzfv.zza});
    L21:
        return (byte) 1;
    }
}
