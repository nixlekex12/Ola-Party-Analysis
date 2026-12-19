package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zziv {
    private final AudioManager zza;
    private final zzit zzb;

    @Nullable
    private zziu zzc;
    private int zzd;
    private float zze;

    public zziv(Context r2, Handler r3, zziu r4) {
        this.zze = 1.0f;
        AudioManager r5 = (AudioManager) r2.getApplicationContext().getSystemService("audio");
        r5.getClass();
        this.zza = r5;
        this.zzc = r4;
        this.zzb = new zzit(this, r3);
        this.zzd = 0;
    }

    static /* bridge */ /* synthetic */ void zzc(zziv r2, int r3) {
        if (r3 == (-3)) goto L15;
        if (r3 == (-2)) goto L15;
        if (r3 != (-1)) goto L8;
        r2.zzf(-1);
        r2.zze();
        return;
    L8:
        if (r3 == 1) goto L11;
        zzfk.zzf("AudioFocusManager", "Unknown focus change type: " + r3);
        return;
    L11:
        r2.zzg(1);
        r2.zzf(1);
        return;
    L15:
        if (r3 == (-2)) goto L18;
        r2.zzg(3);
        return;
    L18:
        r2.zzf(0);
        r2.zzg(2);
    }

    private final void zze() {
        if (this.zzd != 0) goto L6;
        return;
    L6:
        if (zzgd.zza >= 26) goto L8;
        this.zza.abandonAudioFocus(this.zzb);
    L8:
        zzg(0);
    }

    private final void zzf(int r4) {
        zziu r0 = this.zzc;
        if (r0 == null) goto L6;
        zzks r1 = (zzks) r0;
        boolean r2 = r1.zza.zzv();
        int r3 = zzkw.zzC(r2, r4);
        zzkw.zzR(r1.zza, r2, r4, r3);
        return;
    }

    private final void zzg(int r2) {
        if (this.zzd == r2) goto L17;
        this.zzd = r2;
        if (r2 != 3) goto L8;
        float r3 = 0.2f;
    L10:
        if (this.zze == r3) goto L15;
        this.zze = r3;
        zziu r4 = this.zzc;
        if (r4 == null) goto L16;
        zzkw.zzO(((zzks) r4).zza);
        return;
    L16:
        return;
    L15:
        return;
    L8:
        r3 = 1.0f;
        goto L10
    }

    public final float zza() {
        return this.zze;
    }

    public final int zzb(boolean r1, int r2) {
        zze();
        if (r1 == false) goto L6;
        return 1;
    L6:
        return -1;
    }

    public final void zzd() {
        this.zzc = null;
        zze();
    }
}
