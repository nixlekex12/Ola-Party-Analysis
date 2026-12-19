package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgd extends zzcb implements zzdg {
    private static final zzgd zzb = null;
    private int zzd;
    private int zze;

    static {
        zzgd r0 = new zzgd();
        zzb = r0;
        zzcb.zzp(zzgd.class, r0);
    }

    private zzgd() {
    }

    static /* synthetic */ zzgd zzv() {
        return zzb;
    }

    public static zzgd zzw() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzga r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzgb(r7);
    L17:
        return new zzgd();
    L19:
        return zzcb.zzm(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzgc.zza});
    L21:
        return (byte) 1;
    }
}
