package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnb {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgmx(), zzgkm.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgmy(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzgmz(), zzgkd.class, zzgql.class);
        zzf = zzgon.zzb(new zzgna(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgkd zza(zzgql r3, zzgic r4) {
        if (r3.zzg().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey") == false) goto L13;
        zzgvi r0 = zzgvi.zze(r3.zze(), zzhay.zza());     // Catch: zzhcd -> L10
        if (r0.zza() != 0) goto L9;
        zzgkj r1 = zzgkm.zzc();     // Catch: zzhcd -> L10
        r1.zza(r0.zzf().zzd());     // Catch: zzhcd -> L10
        r1.zzb(zzf(r3.zzc()));     // Catch: zzhcd -> L10
        zzgkm r2 = r1.zzc();     // Catch: zzhcd -> L10
        zzgkb r5 = zzgkd.zza();     // Catch: zzhcd -> L10
        r5.zzc(r2);     // Catch: zzhcd -> L10
        r5.zzb(zzgzf.zzb(r0.zzf().zzB(), r4));     // Catch: zzhcd -> L10
        r5.zza(r3.zzf());     // Catch: zzhcd -> L10
        return r5.zzd();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzhcd -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgkm zzb(zzgqm r2) {
        if (r2.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey") == false) goto L15;
        zzgvl r0 = zzgvl.zzf(r2.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L11
        if (r0.zzc() != 0) goto L10;
        zzgkj r1 = zzgkm.zzc();
        r1.zza(r0.zza());
        r1.zzb(zzf(r2.zzc().zzg()));
        return r1.zzc();
    L10:
        throw new GeneralSecurityException("Only version 0 parameters are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
    L15:
        throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(r2.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgkd r3, zzgic r4) {
        zzgvh r0 = zzgvi.zzc();
        byte[] r5 = r3.zzd().zzd(r4);
        r0.zza(zzhac.zzv(r5, 0, r5.length));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((zzgvi) r0.zzbn()).zzaN(), zzgwg.zzb, zzg(r3.zzb().zzd()), r3.zze());
    }

    public static /* synthetic */ zzgqm zzd(zzgkm r3) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzgvk r1 = zzgvl.zzd();
        r1.zza(r3.zzb());
        r0.zzc(((zzgvl) r1.zzbn()).zzaN());
        r0.zza(zzg(r3.zzd()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzgkk zzf(zzgxn r3) throws GeneralSecurityException {
        zzgxn r0 = zzgxn.zza;
        int r1 = r3.ordinal();
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L16;
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L14:
        return zzgkk.zzc;
    L16:
        return zzgkk.zzb;
    L18:
        return zzgkk.zza;
    }

    private static zzgxn zzg(zzgkk r2) throws GeneralSecurityException {
        if (zzgkk.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzgkk.zzb.equals(r2) == false) goto L11;
        return zzgxn.zze;
    L11:
        if (zzgkk.zzc.equals(r2) == false) goto L15;
        return zzgxn.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r2)));
    }
}
