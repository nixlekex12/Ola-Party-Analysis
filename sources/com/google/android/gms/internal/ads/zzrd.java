package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrd {

    @Nullable
    private final Context zza;
    private Boolean zzb;

    public zzrd() {
    }

    public zzrd(@Nullable Context r1) {
        this.zza = r1;
    }

    public final zzqa zza(zzan r5, zzk r6) {
        r5.getClass();
        r6.getClass();
        int r0 = zzgd.zza;
        if (r0 < 29) goto L42;
        if (r5.zzB == (-1)) goto L42;
        Context r1 = this.zza;
        Boolean r2 = this.zzb;
        if (r2 == null) goto L10;
        boolean r3 = r2.booleanValue();
    L21:
        String r4 = r5.zzn;
        r4.getClass();
        int r7 = zzcg.zza(r4, r5.zzk);
        if (r7 == 0) goto L40;
        if (r0 < zzgd.zzg(r7)) goto L40;
        int r8 = zzgd.zzh(r5.zzA);
        if (r8 == 0) goto L29;
        AudioFormat r9 = zzgd.zzw(r5.zzB, r8, r7);     // Catch: IllegalArgumentException -> L37
        AudioAttributes r10 = r6.zza().zza;
        if (r0 < 31) goto L36;
        return zzrc.zza(r9, r10, r3);
    L36:
        return zzrb.zza(r9, r10, r3);
    L38:
        return zzqa.zza;
    L29:
        return zzqa.zza;
    L40:
        return zzqa.zza;
    L10:
        if (r1 == null) goto L19;
        AudioManager r11 = (AudioManager) r1.getSystemService("audio");
        if (r11 == null) goto L19;
        String r12 = r11.getParameters("offloadVariableRateSupported");
        boolean r13 = false;
        if (r12 != null) goto L16;
    L18:
        Boolean r14 = Boolean.valueOf(r13);
    L20:
        this.zzb = r14;
        r3 = this.zzb.booleanValue();
        goto L21
    L16:
        if (r12.equals("offloadVariableRateSupported=1") == false) goto L18;
        r13 = true;
    L19:
        r14 = Boolean.FALSE;
    L42:
        return zzqa.zza;
    }
}
