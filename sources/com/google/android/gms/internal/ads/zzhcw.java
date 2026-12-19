package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhcw implements zzhea {
    private static final zzhdc zza = null;
    private final zzhdc zzb;

    static {
        zza = new zzhcu();
    }

    public zzhcw() {
        zzhdc[] r1 = new zzhdc[2];
        r1[0] = zzhbh.zza();
        zzhdc r2 = (zzhdc) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L5
    L6:
        r1[1] = r2;
        zzhcv r0 = new zzhcv(r1);
        byte[] r3 = zzhcb.zzd;
        this.zzb = r0;
        return;
    L5:
        r2 = zza;
        goto L6
    }

    private static boolean zzb(zzhdb r1) {
        if ((r1.zzc() - 1) == 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhea
    public final zzhdz zza(Class r10) {
        zzheb.zzs(r10);
        zzhdb r3 = this.zzb.zzb(r10);
        if (r3.zzb() == false) goto L11;
        if (zzhbo.class.isAssignableFrom(r10) == false) goto L9;
        zzheq r11 = zzheb.zzn();
        zzhaz r0 = zzhbb.zzb();
    L8:
        return zzhdi.zzc(r11, r0, r3.zza());
    L9:
        r11 = zzheb.zzm();
        r0 = zzhbb.zza();
        goto L8
    L11:
        if (zzhbo.class.isAssignableFrom(r10) == false) goto L17;
        boolean r1 = zzb(r3);
        zzhdk r4 = zzhdl.zzb();
        zzhcs r5 = zzhcs.zze();
        zzheq r6 = zzheb.zzn();
        if (r1 == false) goto L15;
        zzhaz r7 = zzhbb.zzb();
    L16:
        zzhcz r8 = zzhda.zzb();
    L23:
        return zzhdh.zzm(r10, r3, r4, r5, r6, r7, r8);
    L15:
        r7 = null;
        goto L16
    L17:
        boolean r2 = zzb(r3);
        r4 = zzhdl.zza();
        r5 = zzhcs.zzd();
        r6 = zzheb.zzm();
        if (r2 == false) goto L20;
        r7 = zzhbb.zza();
    L21:
        r8 = zzhda.zza();
        goto L23
    L20:
        r7 = null;
        goto L21
    }
}
