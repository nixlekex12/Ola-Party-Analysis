package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.MotionEvent;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbfs {
    private MotionEvent zza;
    private MotionEvent zzb;
    private final Context zzc;
    private final ScheduledExecutorService zzd;
    private final zzfmn zze;
    private final zzbfu zzf;

    public zzbfs(Context r10, ScheduledExecutorService r11, zzbfu r12, zzfmn r13) {
        this.zza = MotionEvent.obtain(0, 0, 1, 0.0f, 0.0f, 0);
        this.zzb = MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0);
        this.zzc = r10;
        this.zzd = r11;
        this.zzf = r12;
        this.zze = r13;
    }

    public final com.google.common.util.concurrent.m zza() {
        return (zzgfk) zzgft.zzo(zzgfk.zzu(zzgft.zzh(null)), ((Long) zzbgj.zzc.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzd);
    }

    public final void zzb(MotionEvent r6) {
        if (r6.getAction() != 1) goto L10;
        if (r6.getEventTime() <= this.zza.getEventTime()) goto L10;
        this.zza = MotionEvent.obtain(r6);
        return;
    L10:
        if (r6.getAction() == 0) goto L12;
        return;
    L12:
        if (r6.getEventTime() <= this.zzb.getEventTime()) goto L16;
        this.zzb = MotionEvent.obtain(r6);
        return;
    }
}
