package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgmm {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgmi(), zzgja.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgmj(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzgmk(), zzgiq.class, zzgql.class);
        zzf = zzgon.zzb(new zzgml(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgiq zza(zzgql r3, zzgic r4) {
        if (r3.zzg().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey") == false) goto L21;
        zzgue r0 = zzgue.zze(r3.zze(), zzhay.zza());     // Catch: zzhcd -> L18
        if (r0.zza() != 0) goto L17;
        if (r0.zzf().zza() != 0) goto L15;
        if (r0.zzg().zza() != 0) goto L13;
        zzgiw r1 = zzgja.zzf();     // Catch: zzhcd -> L18
        r1.zza(r0.zzf().zzg().zzd());     // Catch: zzhcd -> L18
        r1.zzc(r0.zzg().zzh().zzd());     // Catch: zzhcd -> L18
        r1.zzd(r0.zzf().zzf().zza());     // Catch: zzhcd -> L18
        r1.zze(r0.zzg().zzg().zza());     // Catch: zzhcd -> L18
        r1.zzb(zzf(r0.zzg().zzg().zzc()));     // Catch: zzhcd -> L18
        r1.zzf(zzg(r3.zzc()));     // Catch: zzhcd -> L18
        zzgja r2 = r1.zzg();     // Catch: zzhcd -> L18
        zzgio r5 = zzgiq.zza();     // Catch: zzhcd -> L18
        r5.zzd(r2);     // Catch: zzhcd -> L18
        r5.zza(zzgzf.zzb(r0.zzf().zzg().zzB(), r4));     // Catch: zzhcd -> L18
        r5.zzb(zzgzf.zzb(r0.zzg().zzh().zzB(), r4));     // Catch: zzhcd -> L18
        r5.zzc(r3.zzf());     // Catch: zzhcd -> L18
        return r5.zze();
    L13:
        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");     // Catch: zzhcd -> L18
    L15:
        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");     // Catch: zzhcd -> L18
    L17:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzhcd -> L18
    L19:
        throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
    L21:
        throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgja zzb(zzgqm r3) {
        if (r3.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey") == false) goto L15;
        zzguh r0 = zzguh.zzd(r3.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L11
        if (r0.zzf().zzc() != 0) goto L10;
        zzgiw r1 = zzgja.zzf();
        r1.zza(r0.zze().zza());
        r1.zzc(r0.zzf().zza());
        r1.zzd(r0.zze().zzf().zza());
        r1.zze(r0.zzf().zzh().zza());
        r1.zzb(zzf(r0.zzf().zzh().zzc()));
        r1.zzf(zzg(r3.zzc().zzg()));
        return r1.zzg();
    L10:
        throw new GeneralSecurityException("Only version 0 keys are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
    L15:
        throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(r3.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgiq r5, zzgic r6) {
        zzgud r0 = zzgue.zzc();
        zzguj r1 = zzguk.zzc();
        zzgup r2 = zzguq.zzc();
        r2.zza(r5.zzb().zzd());
        r1.zzb((zzguq) r2.zzbn());
        byte[] r3 = r5.zzd().zzd(r6);
        r1.zza(zzhac.zzv(r3, 0, r3.length));
        r0.zza((zzguk) r1.zzbn());
        zzgvv r4 = zzgvw.zzc();
        r4.zzb(zzh(r5.zzb()));
        byte[] r7 = r5.zze().zzd(r6);
        r4.zza(zzhac.zzv(r7, 0, r7.length));
        r0.zzb((zzgvw) r4.zzbn());
        return zzgql.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((zzgue) r0.zzbn()).zzaN(), zzgwg.zzb, zzi(r5.zzb().zzh()), r5.zzf());
    }

    public static /* synthetic */ zzgqm zzd(zzgja r5) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzgug r1 = zzguh.zza();
        zzgum r2 = zzgun.zzc();
        zzgup r3 = zzguq.zzc();
        r3.zza(r5.zzd());
        r2.zzb((zzguq) r3.zzbn());
        r2.zza(r5.zzb());
        r1.zza((zzgun) r2.zzbn());
        zzgvy r4 = zzgvz.zzd();
        r4.zzb(zzh(r5));
        r4.zza(r5.zzc());
        r1.zzb((zzgvz) r4.zzbn());
        r0.zzc(((zzguh) r1.zzbn()).zzaN());
        r0.zza(zzi(r5.zzh()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzgix zzf(zzgvt r3) throws GeneralSecurityException {
        zzgvt r0 = zzgvt.zza;
        zzgxn r1 = zzgxn.zza;
        int r2 = r3.ordinal();
        if (r2 == 1) goto L23;
        if (r2 == 2) goto L21;
        if (r2 == 3) goto L19;
        if (r2 == 4) goto L17;
        if (r2 != 5) goto L15;
        return zzgix.zzb;
    L15:
        throw new GeneralSecurityException("Unable to parse HashType: " + r3.zza());
    L17:
        return zzgix.zze;
    L19:
        return zzgix.zzc;
    L21:
        return zzgix.zzd;
    L23:
        return zzgix.zza;
    }

    private static zzgiy zzg(zzgxn r3) throws GeneralSecurityException {
        zzgvt r0 = zzgvt.zza;
        zzgxn r1 = zzgxn.zza;
        int r2 = r3.ordinal();
        if (r2 == 1) goto L18;
        if (r2 == 2) goto L16;
        if (r2 == 3) goto L14;
        if (r2 == 4) goto L16;
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L14:
        return zzgiy.zzc;
    L16:
        return zzgiy.zzb;
    L18:
        return zzgiy.zza;
    }

    private static zzgwc zzh(zzgja r2) throws GeneralSecurityException {
        zzgwb r0 = zzgwc.zzd();
        r0.zzb(r2.zze());
        zzgix r3 = r2.zzg();
        if (zzgix.zza.equals(r3) == false) goto L6;
        zzgvt r4 = zzgvt.zzb;
    L17:
        r0.zza(r4);
        return (zzgwc) r0.zzbn();
    L6:
        if (zzgix.zzb.equals(r3) == false) goto L9;
        r4 = zzgvt.zzf;
        goto L17
    L9:
        if (zzgix.zzc.equals(r3) == false) goto L12;
        r4 = zzgvt.zzd;
        goto L17
    L12:
        if (zzgix.zzd.equals(r3) == false) goto L15;
        r4 = zzgvt.zzc;
        goto L17
    L15:
        if (zzgix.zze.equals(r3) == false) goto L20;
        r4 = zzgvt.zze;
        goto L17
    L20:
        throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(r3)));
    }

    private static zzgxn zzi(zzgiy r2) throws GeneralSecurityException {
        if (zzgiy.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzgiy.zzb.equals(r2) == false) goto L11;
        return zzgxn.zze;
    L11:
        if (zzgiy.zzc.equals(r2) == false) goto L15;
        return zzgxn.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r2)));
    }
}
