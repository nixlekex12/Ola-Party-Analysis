package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgzb implements zzghw {
    private static final byte[] zza = null;
    private final zzgts zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    static {
        zza = new byte[]{0};
    }

    private zzgzb(zzgre r4) throws GeneralSecurityException {
        this.zzb = new zzgyy(r4.zzd().zzd(zzghh.zza()));
        this.zzc = r4.zzb().zzb();
        this.zzd = r4.zzc().zzc();
        if (r4.zzb().zzf().equals(zzgrl.zzc) == false) goto L6;
        this.zze = Arrays.copyOf(zza, 1);
        return;
    L6:
        this.zze = new byte[0];
    }

    private zzgzb(zzgrv r6) throws GeneralSecurityException {
        String r1 = String.valueOf(r6.zzb().zzf());
        SecretKeySpec r2 = new SecretKeySpec(r6.zzd().zzd(zzghh.zza()), "HMAC");
        this.zzb = new zzgza("HMAC".concat(r1), r2);
        this.zzc = r6.zzb().zzb();
        this.zzd = r6.zzc().zzc();
        if (r6.zzb().zzg().equals(zzgse.zzc) == false) goto L6;
        this.zze = Arrays.copyOf(zza, 1);
        return;
    L6:
        this.zze = new byte[0];
    }

    public zzgzb(zzgts r3, int r4) throws GeneralSecurityException {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        r3.zza(new byte[0], r4);
    }

    public static zzghw zza(zzgre r1) throws GeneralSecurityException {
        return new zzgzb(r1);
    }

    public static zzghw zzb(zzgrv r1) throws GeneralSecurityException {
        return new zzgzb(r1);
    }

    public final byte[] zzc(byte[] r7) throws GeneralSecurityException {
        byte[] r0 = this.zze;
        if (r0.length <= 0) goto L7;
        return zzgyd.zzb(new byte[][]{this.zzd, this.zzb.zza(zzgyd.zzb(new byte[][]{r7, r0}), this.zzc)});
    L7:
        return zzgyd.zzb(new byte[][]{this.zzd, this.zzb.zza(r7, this.zzc)});
    }
}
