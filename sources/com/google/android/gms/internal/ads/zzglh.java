package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
final class zzglh {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgld(), zzglc.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgle(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzglf(), zzgla.class, zzgql.class);
        zzf = zzgon.zzb(new zzglg(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgla zza(zzgql r2, zzgic r3) {
        if (r2.zzg().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey") == false) goto L14;
        zzgxc r4 = zzgxc.zze(r2.zze(), zzhay.zza());     // Catch: zzhcd -> L10
        if (r4.zza() != 0) goto L9;
        return zzgla.zza(zzglc.zzc(r4.zzf().zzf(), zzf(r2.zzc())), r2.zzf());
    L9:
        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + String.valueOf(r4));     // Catch: zzhcd -> L10
    L10:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
    L14:
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzglc zzb(zzgqm r2) {
        if (r2.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey") == false) goto L11;
        return zzglc.zzc(zzgxf.zze(r2.zzc().zzh(), zzhay.zza()).zzf(), zzf(r2.zzc().zzg()));
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
    L11:
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(r2.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgla r3, zzgic r4) {
        zzgxb r5 = zzgxc.zzc();
        zzgxe r0 = zzgxf.zza();
        r0.zza(r3.zzb().zzd());
        r5.zza((zzgxf) r0.zzbn());
        return zzgql.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzgxc) r5.zzbn()).zzaN(), zzgwg.zze, zzg(r3.zzb().zzb()), r3.zzd());
    }

    public static /* synthetic */ zzgqm zzd(zzglc r3) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zzgxe r1 = zzgxf.zza();
        r1.zza(r3.zzd());
        r0.zzc(((zzgxf) r1.zzbn()).zzaN());
        r0.zza(zzg(r3.zzb()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzglb zzf(zzgxn r3) throws GeneralSecurityException {
        zzgxn r0 = zzgxn.zza;
        int r1 = r3.ordinal();
        if (r1 == 1) goto L11;
        if (r1 != 3) goto L9;
        return zzglb.zzb;
    L9:
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L11:
        return zzglb.zza;
    }

    private static zzgxn zzg(zzglb r2) throws GeneralSecurityException {
        if (zzglb.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzglb.zzb.equals(r2) == false) goto L11;
        return zzgxn.zzd;
    L11:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(r2.toString()));
    }
}
