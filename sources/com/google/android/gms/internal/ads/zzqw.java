package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes3.dex */
final class zzqw {
    private final AudioTrack zza;
    private final AudioTimestamp zzb;
    private long zzc;
    private long zzd;
    private long zze;

    public zzqw(AudioTrack r1) {
        this.zza = r1;
        this.zzb = new AudioTimestamp();
    }

    public final long zza() {
        return this.zze;
    }

    public final long zzb() {
        return this.zzb.nanoTime / 1000;
    }

    public final boolean zzc() {
        boolean r0 = this.zza.getTimestamp(this.zzb);
        if (r0 == false) goto L8;
        long r1 = this.zzb.framePosition;
        if (this.zzd <= r1) goto L7;
        this.zzc++;
    L7:
        this.zzd = r1;
        this.zze = r1 + (this.zzc << 32);
    L8:
        return r0;
    }
}
