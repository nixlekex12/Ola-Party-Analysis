package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzlb implements zzlv {
    private static final zzlh zza = null;
    private final zzlh zzb;

    static {
        zza = new zzkz();
    }

    public zzlb() {
        zzlh[] r1 = new zzlh[2];
        r1[0] = zzjx.zza();
        zzlh r2 = (zzlh) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L5
    L6:
        r1[1] = r2;
        zzla r0 = new zzla(r1);
        zzkk.zzf(r0, "messageInfoFactory");
        this.zzb = r0;
        return;
    L5:
        r2 = zza;
        goto L6
    }

    private static boolean zzb(zzlg r1) {
        if (r1.zzc() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final zzlu zza(Class r10) {
        zzlw.zzG(r10);
        zzlg r3 = this.zzb.zzb(r10);
        if (r3.zzb() == false) goto L11;
        if (zzkc.class.isAssignableFrom(r10) == false) goto L9;
        zzml r11 = zzlw.zzB();
        zzjp r0 = zzjr.zzb();
    L8:
        return zzln.zzc(r11, r0, r3.zza());
    L9:
        r11 = zzlw.zzz();
        r0 = zzjr.zza();
        goto L8
    L11:
        if (zzkc.class.isAssignableFrom(r10) == false) goto L17;
        boolean r1 = zzb(r3);
        zzlo r4 = zzlp.zzb();
        zzkx r5 = zzkx.zzd();
        zzml r6 = zzlw.zzB();
        if (r1 == false) goto L15;
        zzjp r7 = zzjr.zzb();
    L16:
        zzle r8 = zzlf.zzb();
    L23:
        return zzlm.zzl(r10, r3, r4, r5, r6, r7, r8);
    L15:
        r7 = null;
        goto L16
    L17:
        boolean r2 = zzb(r3);
        r4 = zzlp.zza();
        r5 = zzkx.zzc();
        if (r2 == false) goto L20;
        r6 = zzlw.zzz();
        r7 = zzjr.zza();
    L21:
        r8 = zzlf.zza();
        goto L23
    L20:
        r6 = zzlw.zzA();
        r7 = null;
        goto L21
    }
}
