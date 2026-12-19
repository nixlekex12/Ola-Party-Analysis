package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnz {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgnv(), zzgmh.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgnw(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzgnx(), zzgmb.class, zzgql.class);
        zzf = zzgon.zzb(new zzgny(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgmb zza(zzgql r2, zzgic r3) {
        if (r2.zzg().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key") == false) goto L13;
        zzgxt r0 = zzgxt.zze(r2.zze(), zzhay.zza());     // Catch: zzhcd -> L10
        if (r0.zza() != 0) goto L9;
        return zzgmb.zza(zzf(r2.zzc()), zzgzf.zzb(r0.zzf().zzB(), r3), r2.zzf());
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzhcd -> L10
    L11:
        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgmh zzb(zzgqm r2) {
        if (r2.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key") == false) goto L15;
        if (zzgxw.zze(r2.zzc().zzh(), zzhay.zza()).zza() != 0) goto L10;
        return zzgmh.zzc(zzf(r2.zzc().zzg()));
    L10:
        throw new GeneralSecurityException("Only version 0 parameters are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
    L15:
        throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(r2.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgmb r3, zzgic r4) {
        zzgxs r0 = zzgxt.zzc();
        byte[] r5 = r3.zzd().zzd(r4);
        r0.zza(zzhac.zzv(r5, 0, r5.length));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zzgxt) r0.zzbn()).zzaN(), zzgwg.zzb, zzg(r3.zzb().zzb()), r3.zze());
    }

    public static /* synthetic */ zzgqm zzd(zzgmh r2) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        r0.zzc(zzgxw.zzd().zzaN());
        r0.zza(zzg(r2.zzb()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzgmg zzf(zzgxn r3) throws GeneralSecurityException {
        zzgxn r0 = zzgxn.zza;
        int r1 = r3.ordinal();
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L16;
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L14:
        return zzgmg.zzc;
    L16:
        return zzgmg.zzb;
    L18:
        return zzgmg.zza;
    }

    private static zzgxn zzg(zzgmg r2) throws GeneralSecurityException {
        if (zzgmg.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzgmg.zzb.equals(r2) == false) goto L11;
        return zzgxn.zze;
    L11:
        if (zzgmg.zzc.equals(r2) == false) goto L15;
        return zzgxn.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(r2.toString()));
    }
}
