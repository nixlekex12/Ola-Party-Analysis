package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzfo implements zzgi {
    private static final zzfu zza = null;
    private final zzfu zzb;

    static {
        zza = new zzfm();
    }

    public zzfo() {
        zzfu[] r1 = new zzfu[2];
        r1[0] = zzer.zza();
        zzfu r2 = (zzfu) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L5
    L6:
        r1[1] = r2;
        zzfn r0 = new zzfn(r1);
        zzez.zzf(r0, "messageInfoFactory");
        this.zzb = r0;
        return;
    L5:
        r2 = zza;
        goto L6
    }

    private static boolean zzb(zzft r1) {
        if (r1.zzc() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final zzgh zza(Class r10) {
        zzgj.zzg(r10);
        zzft r3 = this.zzb.zzb(r10);
        if (r3.zzb() == false) goto L11;
        if (zzeu.class.isAssignableFrom(r10) == false) goto L9;
        zzgy r11 = zzgj.zzc();
        zzel r0 = zzen.zzb();
    L8:
        return zzga.zzb(r11, r0, r3.zza());
    L9:
        r11 = zzgj.zza();
        r0 = zzen.zza();
        goto L8
    L11:
        if (zzeu.class.isAssignableFrom(r10) == false) goto L17;
        boolean r1 = zzb(r3);
        zzgb r4 = zzgc.zzb();
        zzfk r5 = zzfk.zzd();
        zzgy r6 = zzgj.zzc();
        if (r1 == false) goto L15;
        zzel r7 = zzen.zzb();
    L16:
        zzfr r8 = zzfs.zzb();
    L23:
        return zzfz.zzj(r10, r3, r4, r5, r6, r7, r8);
    L15:
        r7 = null;
        goto L16
    L17:
        boolean r2 = zzb(r3);
        r4 = zzgc.zza();
        r5 = zzfk.zzc();
        if (r2 == false) goto L20;
        r6 = zzgj.zza();
        r7 = zzen.zza();
    L21:
        r8 = zzfs.zza();
        goto L23
    L20:
        r6 = zzgj.zzb();
        r7 = null;
        goto L21
    }
}
