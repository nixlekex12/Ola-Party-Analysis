package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfm extends zzcb implements zzdg {
    private static final zzfm zzb = null;
    private int zzd;
    private String zze;
    private String zzf;

    static {
        zzfm r0 = new zzfm();
        zzb = r0;
        zzcb.zzp(zzfm.class, r0);
    }

    private zzfm() {
        this.zze = "";
        this.zzf = "";
    }

    public static zzfl zzv() {
        return (zzfl) zzb.zzg();
    }

    static /* synthetic */ zzfm zzw() {
        return zzb;
    }

    static /* synthetic */ void zzx(zzfm r1, String r2) {
        r2.getClass();
        r1.zzd |= 1;
        r1.zze = r2;
    }

    static /* synthetic */ void zzy(zzfm r1, String r2) {
        r2.getClass();
        r1.zzd |= 2;
        r1.zzf = r2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcb
    protected final Object zzu(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzfk r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzfl(r7);
    L17:
        return new zzfm();
    L19:
        return zzcb.zzm(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L21:
        return (byte) 1;
    }
}
