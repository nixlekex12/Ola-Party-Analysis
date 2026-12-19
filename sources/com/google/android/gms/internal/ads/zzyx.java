package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzyx {
    private final Spatializer zza;
    private final boolean zzb;

    @Nullable
    private Handler zzc;

    @Nullable
    private Spatializer.OnSpatializerStateChangedListener zzd;

    private zzyx(Spatializer r1) {
        this.zza = r1;
        if (r1.getImmersiveAudioLevel() == 0) goto L5;
        boolean r2 = true;
    L6:
        this.zzb = r2;
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Nullable
    public static zzyx zza(Context r1) {
        AudioManager r2 = (AudioManager) r1.getSystemService("audio");
        if (r2 != null) goto L7;
        return null;
    L7:
        return new zzyx(r2.getSpatializer());
    }

    public final void zzb(zzze r2, Looper r3) {
        if (this.zzd == null) goto L5;
        return;
    L5:
        if (this.zzc != null) goto L10;
        this.zzd = new zzyw(this, r2);
        final Handler r4 = new Handler(r3);
        this.zzc = r4;
        Spatializer r5 = this.zza;
        Objects.requireNonNull(r4);
        r5.addOnSpatializerStateChangedListener(new zzyv(r4), this.zzd);
        return;
    }

    public final void zzc() {
        Spatializer.OnSpatializerStateChangedListener r0 = this.zzd;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.zzc == null) goto L10;
        this.zza.removeOnSpatializerStateChangedListener(r0);
        Handler r1 = this.zzc;
        int r2 = zzgd.zza;
        r1.removeCallbacksAndMessages(null);
        this.zzc = null;
        this.zzd = null;
        return;
    }

    public final boolean zzd(zzk r4, zzan r5) {
        if ("audio/eac3-joc".equals(r5.zzn) == true) goto L5;
    L7:
        int r0 = r5.zzA;
    L8:
        int r1 = zzgd.zzh(r0);
        if (r1 != 0) goto L12;
        return false;
    L12:
        AudioFormat.Builder r2 = new AudioFormat.Builder().setEncoding(2).setChannelMask(r1);
        int r6 = r5.zzB;
        if (r6 == (-1)) goto L16;
        r2.setSampleRate(r6);
    L16:
        return this.zza.canBeSpatialized(r4.zza().zza, r2.build());
    L5:
        if (r5.zzA != 16) goto L7;
        r0 = 12;
        goto L8
    }

    public final boolean zze() {
        return this.zza.isAvailable();
    }

    public final boolean zzf() {
        return this.zza.isEnabled();
    }

    public final boolean zzg() {
        return this.zzb;
    }
}
