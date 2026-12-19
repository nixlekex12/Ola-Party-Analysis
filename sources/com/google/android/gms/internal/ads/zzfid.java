package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfid {
    @VisibleForTesting
    public zzfid() {
        zzgig.zza();     // Catch: GeneralSecurityException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Failed to Configure Aead. ".concat(e.toString()));
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CryptoUtils.registerAead");
    }

    public static final String zza() {
        zzgzz r0 = zzhac.zzt();
        zzghb.zzb(zzght.zzb(zzghl.zza(zzgph.zzb().zza("AES128_GCM"))), zzgha.zzb(r0));     // Catch: IOException -> L5 Throwable -> L7
    L9:
        String r1 = Base64.encodeToString(r0.zzb().zzB(), 11);
        r0.zzc();
        return r1;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Failed to generate key".concat(e.toString()));
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CryptoUtils.generateKey");
        goto L9
    }

    @Nullable
    public static final String zzb(byte[] r3, byte[] r4, String r5, zzdux r6) {
        zzght r7 = zzc(r5);
        if (r7 != null) goto L14;
        return null;
    L14:
        byte[] r8 = ((zzggy) r7.zzd(zzgqp.zza(), zzggy.class)).zza(r3, r4);     // Catch: UnsupportedOperationException -> L7 Throwable -> L9 GeneralSecurityException -> L11
        r6.zzb().put("ds", "1");     // Catch: UnsupportedOperationException -> L7 Throwable -> L9 GeneralSecurityException -> L11
        return new String(r8, "UTF-8");
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Failed to decrypt ".concat(e.toString()));
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CryptoUtils.decrypt");
        r6.zzb().put("dsf", e.toString());
        return null;
    }

    @Nullable
    private static final zzght zzc(String r2) {
        return zzghb.zza(zzggz.zzb(Base64.decode(r2, 11)));
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get keysethandle".concat(e.toString()));
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CryptoUtils.getHandle");
        return null;
    }
}
