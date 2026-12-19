package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsy {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.AesCmacKey");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgsu(), zzgrn.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgsv(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzgsw(), zzgre.class, zzgql.class);
        zzf = zzgon.zzb(new zzgsx(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgql zza(zzgre r3, zzgic r4) {
        zzgtu r0 = zzgtv.zzc();
        r0.zzb(zzg(r3.zzb()));
        byte[] r5 = r3.zzd().zzd(r4);
        r0.zza(zzhac.zzv(r5, 0, r5.length));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", ((zzgtv) r0.zzbn()).zzaN(), zzgwg.zzb, zzh(r3.zzb().zzf()), r3.zze());
    }

    public static /* synthetic */ zzgqm zzb(zzgrn r3) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.AesCmacKey");
        zzgtx r1 = zzgty.zzc();
        r1.zzb(zzg(r3));
        r1.zza(r3.zzc());
        r0.zzc(((zzgty) r1.zzbn()).zzaN());
        r0.zza(zzh(r3.zzf()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static /* synthetic */ zzgre zzc(zzgql r3, zzgic r4) {
        if (r3.zzg().equals("type.googleapis.com/google.crypto.tink.AesCmacKey") == false) goto L13;
        zzgtv r0 = zzgtv.zze(r3.zze(), zzhay.zza());     // Catch: Throwable -> L10
        if (r0.zza() != 0) goto L9;
        zzgrk r1 = zzgrn.zze();     // Catch: Throwable -> L10
        r1.zza(r0.zzg().zzd());     // Catch: Throwable -> L10
        r1.zzb(r0.zzf().zza());     // Catch: Throwable -> L10
        r1.zzc(zzf(r3.zzc()));     // Catch: Throwable -> L10
        zzgrn r2 = r1.zzd();     // Catch: Throwable -> L10
        zzgrc r5 = zzgre.zza();     // Catch: Throwable -> L10
        r5.zzc(r2);     // Catch: Throwable -> L10
        r5.zza(zzgzf.zzb(r0.zzg().zzB(), r4));     // Catch: Throwable -> L10
        r5.zzb(r3.zzf());     // Catch: Throwable -> L10
        return r5.zzd();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesCmacKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgrn zzd(zzgqm r3) {
        if (r3.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.AesCmacKey") == false) goto L11;
        zzgty r0 = zzgty.zze(r3.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L7
        zzgrk r1 = zzgrn.zze();
        r1.zza(r0.zza());
        r1.zzb(r0.zzf().zza());
        r1.zzc(zzf(r3.zzc().zzg()));
        return r1.zzd();
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
    L11:
        throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(r3.zzc().zzi())));
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzgrl zzf(zzgxn r3) throws GeneralSecurityException {
        zzgxn r0 = zzgxn.zza;
        int r1 = r3.ordinal();
        if (r1 == 1) goto L19;
        if (r1 == 2) goto L17;
        if (r1 == 3) goto L15;
        if (r1 != 4) goto L13;
        return zzgrl.zzb;
    L13:
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L15:
        return zzgrl.zzd;
    L17:
        return zzgrl.zzc;
    L19:
        return zzgrl.zza;
    }

    private static zzgub zzg(zzgrn r1) {
        zzgua r0 = zzgub.zzc();
        r0.zza(r1.zzb());
        return (zzgub) r0.zzbn();
    }

    private static zzgxn zzh(zzgrl r2) throws GeneralSecurityException {
        if (zzgrl.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzgrl.zzb.equals(r2) == false) goto L11;
        return zzgxn.zze;
    L11:
        if (zzgrl.zzd.equals(r2) == false) goto L15;
        return zzgxn.zzd;
    L15:
        if (zzgrl.zzc.equals(r2) == false) goto L19;
        return zzgxn.zzc;
    L19:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r2)));
    }
}
