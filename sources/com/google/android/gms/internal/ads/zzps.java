package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzps extends AudioDeviceCallback {
    final /* synthetic */ zzpw zza;

    /* synthetic */ zzps(zzpw r1, zzpr r2) {
        this.zza = r1;
    }

    public final void onAudioDevicesAdded(AudioDeviceInfo[] r3) {
        zzpw r4 = this.zza;
        zzpp r5 = zzpp.zzc(zzpw.zza(r4), zzpw.zzb(r4), zzpw.zzd(r4));
        zzpw.zzf(this.zza, r5);
    }

    public final void onAudioDevicesRemoved(AudioDeviceInfo[] r5) {
        zzpx r0 = zzpw.zzd(this.zza);
        int r1 = zzgd.zza;
        int r2 = r5.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        if (zzgd.zzG(r5[r3], r0) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        zzpw.zze(this.zza, null);
    L8:
        zzpw r6 = this.zza;
        zzpw.zzf(r6, zzpp.zzc(zzpw.zza(r6), zzpw.zzb(r6), zzpw.zzd(r6)));
    }
}
