package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzcx implements zzdq {
    private static final zzdd zza = null;
    private final zzdd zzb;

    static {
        zza = new zzcv();
    }

    public zzcx() {
        zzdd[] r1 = new zzdd[2];
        r1[0] = zzbw.zza();
        zzdd r2 = (zzdd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L5
    L6:
        r1[1] = r2;
        zzcw r0 = new zzcw(r1);
        byte[] r3 = zzcg.zzd;
        this.zzb = r0;
        return;
    L5:
        r2 = zza;
        goto L6
    }

    private static boolean zzb(zzdc r1) {
        if ((r1.zzc() - 1) == 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdq
    public final zzdp zza(Class r10) {
        zzdr.zzC(r10);
        zzdc r3 = this.zzb.zzb(r10);
        if (r3.zzb() == false) goto L11;
        if (zzcb.class.isAssignableFrom(r10) == false) goto L9;
        zzeg r11 = zzdr.zzz();
        zzbo r0 = zzbq.zzb();
    L8:
        return zzdj.zzc(r11, r0, r3.zza());
    L9:
        r11 = zzdr.zzy();
        r0 = zzbq.zza();
        goto L8
    L11:
        if (zzcb.class.isAssignableFrom(r10) == false) goto L17;
        boolean r1 = zzb(r3);
        zzdk r4 = zzdl.zzb();
        zzct r5 = zzct.zzd();
        zzeg r6 = zzdr.zzz();
        if (r1 == false) goto L15;
        zzbo r7 = zzbq.zzb();
    L16:
        zzda r8 = zzdb.zzb();
    L23:
        return zzdi.zzl(r10, r3, r4, r5, r6, r7, r8);
    L15:
        r7 = null;
        goto L16
    L17:
        boolean r2 = zzb(r3);
        r4 = zzdl.zza();
        r5 = zzct.zzc();
        r6 = zzdr.zzy();
        if (r2 == false) goto L20;
        r7 = zzbq.zza();
    L21:
        r8 = zzdb.zza();
        goto L23
    L20:
        r7 = null;
        goto L21
    }
}
