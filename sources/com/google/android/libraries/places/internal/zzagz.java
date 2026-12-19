package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzagz implements zzaht {
    private static final zzahf zza = null;
    private final zzahf zzb;

    static {
        zza = new zzagx();
    }

    public zzagz() {
        zzahf[] r1 = new zzahf[2];
        r1[0] = zzafv.zza();
        zzahf r2 = (zzahf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L5
    L6:
        r1[1] = r2;
        zzagy r0 = new zzagy(r1);
        byte[] r3 = zzagi.zzd;
        this.zzb = r0;
        return;
    L5:
        r2 = zza;
        goto L6
    }

    private static boolean zzb(zzahe r1) {
        if (r1.zzc() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzaht
    public final zzahs zza(Class r10) {
        zzahu.zzC(r10);
        zzahe r3 = this.zzb.zzb(r10);
        if (r3.zzb() == false) goto L11;
        if (zzafz.class.isAssignableFrom(r10) == false) goto L9;
        zzaij r11 = zzahu.zzA();
        zzafp r0 = zzafr.zzb();
    L8:
        return zzahl.zzi(r11, r0, r3.zza());
    L9:
        r11 = zzahu.zzy();
        r0 = zzafr.zza();
        goto L8
    L11:
        if (zzafz.class.isAssignableFrom(r10) == false) goto L17;
        boolean r1 = zzb(r3);
        zzahm r4 = zzahn.zzb();
        zzagv r5 = zzagv.zzd();
        zzaij r6 = zzahu.zzA();
        if (r1 == false) goto L15;
        zzafp r7 = zzafr.zzb();
    L16:
        zzahc r8 = zzahd.zzb();
    L23:
        return zzahk.zzi(r10, r3, r4, r5, r6, r7, r8);
    L15:
        r7 = null;
        goto L16
    L17:
        boolean r2 = zzb(r3);
        r4 = zzahn.zza();
        r5 = zzagv.zzc();
        if (r2 == false) goto L20;
        r6 = zzahu.zzy();
        r7 = zzafr.zza();
    L21:
        r8 = zzahd.zza();
        goto L23
    L20:
        r6 = zzahu.zzz();
        r7 = null;
        goto L21
    }
}
