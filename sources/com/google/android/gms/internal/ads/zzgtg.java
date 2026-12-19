package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgtg {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgoh zzc = null;
    private static final zzgoh zzd = null;
    private static final zzgpu zze = null;
    private static final zzgpq zzf = null;
    private static final zzgor zzg = null;
    private static final zzgon zzh = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.HmacKey");
        zzb = r2;
        zzgof r3 = zzgoh.zza();
        r3.zza(zzgxn.zzd, zzgse.zzd);
        r3.zza(zzgxn.zzb, zzgse.zza);
        r3.zza(zzgxn.zzc, zzgse.zzc);
        r3.zza(zzgxn.zze, zzgse.zzb);
        zzc = r3.zzb();
        zzgof r4 = zzgoh.zza();
        r4.zza(zzgvt.zzb, zzgsd.zza);
        r4.zza(zzgvt.zzf, zzgsd.zzb);
        r4.zza(zzgvt.zzd, zzgsd.zzc);
        r4.zza(zzgvt.zzc, zzgsd.zzd);
        r4.zza(zzgvt.zze, zzgsd.zze);
        zzd = r4.zzb();
        zze = zzgpu.zzb(new zzgtc(), zzgsg.class, zzgqm.class);
        zzf = zzgpq.zzb(new zzgtd(), r2, zzgqm.class);
        zzg = zzgor.zzb(new zzgte(), zzgrv.class, zzgql.class);
        zzh = zzgon.zzb(new zzgtf(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgql zza(zzgrv r3, zzgic r4) {
        zzgvv r0 = zzgvw.zzc();
        r0.zzb(zzf(r3.zzb()));
        byte[] r5 = r3.zzd().zzd(r4);
        r0.zza(zzhac.zzv(r5, 0, r5.length));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.HmacKey", ((zzgvw) r0.zzbn()).zzaN(), zzgwg.zzb, (zzgxn) zzc.zzb(r3.zzb().zzg()), r3.zze());
    }

    public static /* synthetic */ zzgqm zzb(zzgsg r3) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.HmacKey");
        zzgvy r1 = zzgvz.zzd();
        r1.zzb(zzf(r3));
        r1.zza(r3.zzc());
        r0.zzc(((zzgvz) r1.zzbn()).zzaN());
        r0.zza((zzgxn) zzc.zzb(r3.zzg()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static /* synthetic */ zzgrv zzc(zzgql r4, zzgic r5) {
        if (r4.zzg().equals("type.googleapis.com/google.crypto.tink.HmacKey") == false) goto L13;
        zzgvw r0 = zzgvw.zzf(r4.zze(), zzhay.zza());     // Catch: Throwable -> L10
        if (r0.zza() != 0) goto L9;
        zzgsc r1 = zzgsg.zze();     // Catch: Throwable -> L10
        r1.zzb(r0.zzh().zzd());     // Catch: Throwable -> L10
        r1.zzc(r0.zzg().zza());     // Catch: Throwable -> L10
        r1.zza((zzgsd) zzd.zzc(r0.zzg().zzc()));     // Catch: Throwable -> L10
        r1.zzd((zzgse) zzc.zzc(r4.zzc()));     // Catch: Throwable -> L10
        zzgsg r2 = r1.zze();     // Catch: Throwable -> L10
        zzgrt r3 = zzgrv.zza();     // Catch: Throwable -> L10
        r3.zzc(r2);     // Catch: Throwable -> L10
        r3.zzb(zzgzf.zzb(r0.zzh().zzB(), r5));     // Catch: Throwable -> L10
        r3.zza(r4.zzf());     // Catch: Throwable -> L10
        return r3.zzd();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L10
    L11:
        throw new GeneralSecurityException("Parsing HmacKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgsg zzd(zzgqm r3) {
        if (r3.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.HmacKey") == false) goto L15;
        zzgvz r0 = zzgvz.zzg(r3.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L11
        if (r0.zzc() != 0) goto L10;
        zzgsc r1 = zzgsg.zze();
        r1.zzb(r0.zza());
        r1.zzc(r0.zzh().zza());
        r1.zza((zzgsd) zzd.zzc(r0.zzh().zzc()));
        r1.zzd((zzgse) zzc.zzc(r3.zzc().zzg()));
        return r1.zze();
    L10:
        throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + r0.zzc());
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
    L15:
        throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(r3.zzc().zzi())));
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zze);
        r1.zzh(zzf);
        r1.zzg(zzg);
        r1.zzf(zzh);
    }

    private static zzgwc zzf(zzgsg r2) throws GeneralSecurityException {
        zzgwb r0 = zzgwc.zzd();
        r0.zzb(r2.zzb());
        r0.zza((zzgvt) zzd.zzb(r2.zzf()));
        return (zzgwc) r0.zzbn();
    }
}
