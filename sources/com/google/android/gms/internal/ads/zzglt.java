package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzglt {
    public static final /* synthetic */ int zza = 0;
    private static final zzgze zzb = null;
    private static final zzgpu zzc = null;
    private static final zzgpq zzd = null;
    private static final zzgor zze = null;
    private static final zzgon zzf = null;

    static {
        zzgze r2 = zzgra.zzb("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        zzb = r2;
        zzc = zzgpu.zzb(new zzglp(), zzglo.class, zzgqm.class);
        zzd = zzgpq.zzb(new zzglq(), r2, zzgqm.class);
        zze = zzgor.zzb(new zzglr(), zzgli.class, zzgql.class);
        zzf = zzgon.zzb(new zzgls(), r2, zzgql.class);
    }

    public static /* synthetic */ zzgli zza(zzgql r2, zzgic r3) {
        if (r2.zzg().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey") == false) goto L14;
        zzgxi r4 = zzgxi.zze(r2.zze(), zzhay.zza());     // Catch: zzhcd -> L10
        if (r4.zza() != 0) goto L9;
        return zzgli.zza(zzf(r4.zzf(), r2.zzc()), r2.zzf());
    L9:
        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + String.valueOf(r4));     // Catch: zzhcd -> L10
    L10:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
    L14:
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzglo zzb(zzgqm r2) {
        if (r2.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey") == false) goto L11;
        zzgxl r0 = zzgxl.zzf(r2.zzc().zzh(), zzhay.zza());     // Catch: zzhcd -> L7
        return zzf(r0, r2.zzc().zzg());
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
    L11:
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(r2.zzc().zzi())));
    }

    public static /* synthetic */ zzgql zzc(zzgli r3, zzgic r4) {
        zzgxh r5 = zzgxi.zzc();
        r5.zza(zzg(r3.zzb()));
        return zzgql.zza("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((zzgxi) r5.zzbn()).zzaN(), zzgwg.zze, zzh(r3.zzb().zzc()), r3.zzd());
    }

    public static /* synthetic */ zzgqm zzd(zzglo r2) {
        zzgwl r0 = zzgwm.zza();
        r0.zzb("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        r0.zzc(zzg(r2).zzaN());
        r0.zza(zzh(r2.zzc()));
        return zzgqm.zzb((zzgwm) r0.zzbn());
    }

    public static void zze(zzgpl r1) throws GeneralSecurityException {
        r1.zzi(zzc);
        r1.zzh(zzd);
        r1.zzg(zze);
        r1.zzf(zzf);
    }

    private static zzglo zzf(zzgxl r5, zzgxn r6) throws GeneralSecurityException {
        zzgwl r0 = zzgwm.zza();
        r0.zzb(r5.zza().zzi());
        r0.zzc(r5.zza().zzh());
        r0.zza(zzgxn.zzd);
        zzghx r1 = zzgie.zza(((zzgwm) r0.zzbn()).zzaV());
        if ((r1 instanceof zzgjz) == false) goto L6;
        zzgll r2 = zzgll.zza;
    L20:
        zzglk r3 = new zzglk(null);
        int r4 = r6.ordinal();
        if (r4 != 1) goto L23;
        zzglm r7 = zzglm.zza;
    L28:
        r3.zzd(r7);
        r3.zzc(r5.zzg());
        r3.zza((zzgii) r1);
        r3.zzb(r2);
        return r3.zze();
    L23:
        if (r4 != 3) goto L26;
        r7 = zzglm.zzb;
        goto L28
    L26:
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r6.zza());
    L6:
        if ((r1 instanceof zzgks) == false) goto L9;
        r2 = zzgll.zzc;
        goto L20
    L9:
        if ((r1 instanceof zzgmh) == false) goto L12;
        r2 = zzgll.zzb;
        goto L20
    L12:
        if ((r1 instanceof zzgja) == false) goto L15;
        r2 = zzgll.zzd;
        goto L20
    L15:
        if ((r1 instanceof zzgjm) == false) goto L18;
        r2 = zzgll.zze;
        goto L20
    L18:
        if ((r1 instanceof zzgkm) == false) goto L31;
        r2 = zzgll.zzf;
        goto L20
    L31:
        throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(r1.toString()));
    }

    private static zzgxl zzg(zzglo r2) throws GeneralSecurityException {
        byte[] r0 = zzgie.zzb(r2.zzb());
        zzgwm r1 = zzgwm.zzf(r0, zzhay.zza());     // Catch: zzhcd -> L5
        zzgxk r3 = zzgxl.zzc();     // Catch: zzhcd -> L5
        r3.zzb(r2.zzd());     // Catch: zzhcd -> L5
        r3.zza(r1);     // Catch: zzhcd -> L5
        return (zzgxl) r3.zzbn();
    L5:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
    }

    private static zzgxn zzh(zzglm r2) throws GeneralSecurityException {
        if (zzglm.zza.equals(r2) == false) goto L7;
        return zzgxn.zzb;
    L7:
        if (zzglm.zzb.equals(r2) == false) goto L11;
        return zzgxn.zzd;
    L11:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r2)));
    }
}
