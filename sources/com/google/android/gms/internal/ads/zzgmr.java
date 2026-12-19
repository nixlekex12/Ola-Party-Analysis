package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgmr {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgmn(), zzgjm.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgmo(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzgmp(), zzgje.class, zzgql.class);
        zzf = zzgon.zzb(new zzgmq(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgje zza(zzgql r3, zzgic r4) {
        if (r3.zzg().equals("type.googleapis.com/google.crypto.tink.AesEaxKey") == false) goto L13;
        zzgut r0 = zzgut.zze(r3.zze(), zzhay.zza());     // Catch: zzhcd -> L10
        if (r0.zza() != 0) goto L9;
        zzgjj r1 = zzgjm.zzd();     // Catch: zzhcd -> L10
        r1.zzb(r0.zzg().zzd());     // Catch: zzhcd -> L10
        r1.zza(r0.zzf().zza());     // Catch: zzhcd -> L10
        r1.zzc(16);     // Catch: zzhcd -> L10
        r1.zzd(zzf(r3.zzc()));     // Catch: zzhcd -> L10
        zzgjm r2 = r1.zze();     // Catch: zzhcd -> L10
        zzgjc r5 = zzgje.zza();     // Catch: zzhcd -> L10
        r5.zzc(r2);     // Catch: zzhcd -> L10
        r5.zzb(zzgzf.zzb(r0.zzg().zzB(), r4));     // Catch: zzhcd -> L10
        r5.zza(r3.zzf());     // Catch: zzhcd -> L10
        return r5.zzd();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzhcd -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesEaxcKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgjm zzb(zzgqm r3) {
        if (r3.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.AesEaxKey") == false) goto L11;
        zzguw r0 = zzguw.zze(r3.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L7
        zzgjj r1 = zzgjm.zzd();
        r1.zzb(r0.zza());
        r1.zza(r0.zzf().zza());
        r1.zzc(16);
        r1.zzd(zzf(r3.zzc().zzg()));
        return r1.zze();
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e);
    L11:
        throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(r3.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgje r3, zzgic r4) {
        zzgus r0 = zzgut.zzc();
        r0.zzb(zzg(r3.zzb()));
        byte[] r5 = r3.zzd().zzd(r4);
        r0.zza(zzhac.zzv(r5, 0, r5.length));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", ((zzgut) r0.zzbn()).zzaN(), zzgwg.zzb, zzh(r3.zzb().zze()), r3.zze());
    }

    public static /* synthetic */ zzgqm zzd(zzgjm r3) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzguv r1 = zzguw.zzc();
        r1.zzb(zzg(r3));
        r1.zza(r3.zzc());
        r0.zzc(((zzguw) r1.zzbn()).zzaN());
        r0.zza(zzh(r3.zze()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzgjk zzf(zzgxn r3) throws GeneralSecurityException {
        zzgxn r0 = zzgxn.zza;
        int r1 = r3.ordinal();
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L16;
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L14:
        return zzgjk.zzc;
    L16:
        return zzgjk.zzb;
    L18:
        return zzgjk.zza;
    }

    private static zzguz zzg(zzgjm r1) throws GeneralSecurityException {
        zzguy r0 = zzguz.zzc();
        r0.zza(r1.zzb());
        return (zzguz) r0.zzbn();
    }

    private static zzgxn zzh(zzgjk r2) throws GeneralSecurityException {
        if (zzgjk.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzgjk.zzb.equals(r2) == false) goto L11;
        return zzgxn.zze;
    L11:
        if (zzgjk.zzc.equals(r2) == false) goto L15;
        return zzgxn.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r2)));
    }
}
