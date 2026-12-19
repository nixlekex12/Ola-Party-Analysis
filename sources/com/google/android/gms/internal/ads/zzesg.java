package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesg implements zzexw {
    private final zzgge zza;
    private final Context zzb;

    public zzesg(zzgge r1, Context r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 13;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzesf(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzesh zzc() throws Exception {
        AudioManager r0 = (AudioManager) this.zzb.getSystemService("audio");
        int r2 = r0.getMode();
        boolean r3 = r0.isMusicActive();
        boolean r4 = r0.isSpeakerphoneOn();
        int r5 = r0.getStreamVolume(3);
        zzbeg r6 = zzbep.zzkV;
        int r7 = -1;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L5;
        int r8 = com.google.android.gms.ads.internal.zzu.zzq().zzj(r0);
        r7 = r0.getStreamMaxVolume(3);
    L7:
        return new zzesh(r2, r3, r4, r5, r8, r7, r0.getRingerMode(), r0.getStreamVolume(2), com.google.android.gms.ads.internal.zzu.zzr().zza(), com.google.android.gms.ads.internal.zzu.zzr().zze());
    L5:
        r8 = -1;
        goto L7
    }
}
