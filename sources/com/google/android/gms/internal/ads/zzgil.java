package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzgil implements zzggy {
    private final zzgqk zza;
    private final zzgtl zzb;
    private final zzgtl zzc;

    /* synthetic */ zzgil(zzgqk r3, zzgik r4) {
        this.zza = r3;
        if (r3.zzg() == false) goto L7;
        zzgtm r5 = zzgpg.zza().zzb();
        zzgtr r6 = zzgoy.zza(r3);
        this.zzb = r5.zza(r6, "aead", "encrypt");
        zzgtl r7 = r5.zza(r6, "aead", "decrypt");
    L5:
        this.zzc = r7;
        return;
    L7:
        r7 = zzgoy.zza;
        this.zzb = r7;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r4, byte[] r5) throws GeneralSecurityException {
        if (r4.length <= 5) goto L11;
        byte[] r0 = Arrays.copyOf(r4, 5);
        Iterator r1 = this.zza.zzf(r0).iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        zzgqi r2 = (zzgqi) r1.next();
        byte[] r3 = ((zzggy) r2.zze()).zza(r4, r5);     // Catch: GeneralSecurityException -> L10
        r2.zza();     // Catch: GeneralSecurityException -> L10
        return r3;
    L11:
        Iterator r6 = this.zza.zzf(zzghd.zza).iterator();
    L13:
        if (r6.hasNext() == false) goto L19;
        zzgqi r7 = (zzgqi) r6.next();
        byte[] r8 = ((zzggy) r7.zze()).zza(r4, r5);     // Catch: GeneralSecurityException -> L17
        r7.zza();     // Catch: GeneralSecurityException -> L17
        return r8;
    L19:
        throw new GeneralSecurityException("decryption failed");
    }
}
