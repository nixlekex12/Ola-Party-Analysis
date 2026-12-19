package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvh extends zzafz implements zzahi {
    private static final zzvh zzb = null;
    private int zzd;
    private String zze;
    private int zzf;
    private long zzg;

    static {
        zzvh r0 = new zzvh();
        zzb = r0;
        zzafz.zzI(zzvh.class, r0);
    }

    private zzvh() {
        this.zze = "";
    }

    static /* synthetic */ zzvh zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzve r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzvf(r9);
    L16:
        return new zzvh();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", zzvg.zza, "zzg"});
    L20:
        return (byte) 1;
    }
}
