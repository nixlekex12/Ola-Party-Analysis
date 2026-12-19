package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgni {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        zzb = r2;
        zzc = zzgpu.zzb(new zzgne(), zzgks.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzgnf(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzgng(), zzgkn.class, zzgql.class);
        zzf = zzgon.zzb(new zzgnh(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgkn zza(zzgql r2, zzgic r3) {
        if (r2.zzg().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key") == false) goto L13;
        zzgvo r0 = zzgvo.zze(r2.zze(), zzhay.zza());     // Catch: zzhcd -> L10
        if (r0.zza() != 0) goto L9;
        return zzgkn.zza(zzf(r2.zzc()), zzgzf.zzb(r0.zzf().zzB(), r3), r2.zzf());
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzhcd -> L10
    L11:
        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgks zzb(zzgqm r2) {
        if (r2.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key") == false) goto L11;
        zzgvr.zzd(r2.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L7
        return zzgks.zzc(zzf(r2.zzc().zzg()));
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e);
    L11:
        throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(r2.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgkn r3, zzgic r4) {
        zzgvn r0 = zzgvo.zzc();
        byte[] r5 = r3.zzd().zzd(r4);
        r0.zza(zzhac.zzv(r5, 0, r5.length));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((zzgvo) r0.zzbn()).zzaN(), zzgwg.zzb, zzg(r3.zzb().zzb()), r3.zze());
    }

    public static /* synthetic */ zzgqm zzd(zzgks r2) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        r0.zzc(zzgvr.zzc().zzaN());
        r0.zza(zzg(r2.zzb()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzgkr zzf(zzgxn r3) throws GeneralSecurityException {
        zzgxn r0 = zzgxn.zza;
        int r1 = r3.ordinal();
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L16;
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r3.zza());
    L14:
        return zzgkr.zzc;
    L16:
        return zzgkr.zzb;
    L18:
        return zzgkr.zza;
    }

    private static zzgxn zzg(zzgkr r2) throws GeneralSecurityException {
        if (zzgkr.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzgkr.zzb.equals(r2) == false) goto L11;
        return zzgxn.zze;
    L11:
        if (zzgkr.zzc.equals(r2) == false) goto L15;
        return zzgxn.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(r2.toString()));
    }
}
