package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjd implements zzlk {
    private final zzzv zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long zzf;
    private final long zzg;
    private final HashMap zzh;
    private long zzi;

    public zzjd() {
        zzzv r0 = new zzzv(true, 65536);
        zzk(2500, 0, "bufferForPlaybackMs", "0");
        zzk(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, 0, "bufferForPlaybackAfterRebufferMs", "0");
        zzk(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        zzk(50000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zzk(50000, 50000, "maxBufferMs", "minBufferMs");
        zzk(0, 0, "backBufferDurationMs", "0");
        this.zzb = r0;
        this.zzc = zzgd.zzr(50000);
        this.zzd = zzgd.zzr(50000);
        this.zze = zzgd.zzr(2500);
        this.zzf = zzgd.zzr(5000);
        this.zzg = zzgd.zzr(0);
        this.zzh = new HashMap();
        this.zzi = -1;
    }

    private static void zzk(int r1, int r2, String r3, String r4) {
        String r5 = r3 + " cannot be less than " + r4;
        if (r1 < r2) goto L5;
        boolean r6 = true;
    L6:
        zzeq.zze(r6, r5);
        return;
    L5:
        r6 = false;
        goto L6
    }

    private final void zzl(zzpj r2) {
        if (this.zzh.remove(r2) == null) goto L6;
        zzm();
        return;
    }

    private final void zzm() {
        if (this.zzh.isEmpty() == false) goto L6;
        this.zzb.zze();
        return;
    L6:
        this.zzb.zzf(zza());
    }

    @VisibleForTesting
    final int zza() {
        Iterator r0 = this.zzh.values().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + ((zzjc) r0.next()).zzb;
        goto L4
    L6:
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final long zzb(zzpj r3) {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzc(zzpj r10) {
        long r0 = Thread.currentThread().getId();
        long r2 = this.zzi;
        boolean r5 = true;
        if (r2 != (-1)) goto L5;
    L8:
        zzeq.zzg(r5, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.zzi = r0;
        if (this.zzh.containsKey(r10) == true) goto L11;
        this.zzh.put(r10, new zzjc(null));
    L11:
        zzjc r11 = (zzjc) this.zzh.get(r10);
        r11.getClass();
        r11.zzb = 13107200;
        r11.zza = false;
        return;
    L5:
        if (r2 == r0) goto L8;
        r5 = false;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzd(zzpj r3) {
        zzl(r3);
        if (this.zzh.isEmpty() == false) goto L6;
        this.zzi = -1;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zze(zzpj r1) {
        zzl(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzf(zzpj r3, zzdc r4, zzvo r5, zzmn[] r6, zzxr r7, zzzg[] r8) {
        zzjc r9 = (zzjc) this.zzh.get(r3);
        r9.getClass();
        int r10 = 0;
        int r11 = 0;
    L3:
        int r12 = r6.length;
        int r0 = 13107200;
        if (r10 >= 2) goto L12;
        if (r8[r10] == null) goto L11;
        if (r6[r10].zzb() == 1) goto L10;
        r0 = 131072000;
    L10:
        r11 = r11 + r0;
    L11:
        r10 = r10 + 1;
        goto L3
    L12:
        r9.zzb = Math.max(13107200, r11);
        zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final boolean zzg(zzpj r1) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final boolean zzh(zzpj r4, zzdc r5, zzvo r6, long r7, long r9, float r11) {
        zzjc r8 = (zzjc) this.zzh.get(r4);
        r8.getClass();
        int r10 = this.zzb.zza();
        int r12 = zza();
        long r13 = this.zzc;
        if (r11 <= 1.0f) goto L5;
        r13 = Math.min(zzgd.zzp(r13, r11), this.zzd);
    L5:
        boolean r14 = false;
        if (r9 >= Math.max(r13, 500000)) goto L15;
        if (r10 >= r12) goto L9;
        r14 = true;
    L9:
        r8.zza = r14;
        if (r14 == true) goto L19;
        if (r9 >= 500000) goto L19;
        zzfk.zzf("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
    L19:
        return r8.zza;
    L15:
        if (r9 >= this.zzd) goto L17;
        if (r10 < r12) goto L19;
    L17:
        r8.zza = false;
        goto L19
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final boolean zzi(zzpj r1, zzdc r2, zzvo r3, long r4, float r6, boolean r7, long r8) {
        long r5 = zzgd.zzq(r4, r6);
        if (r7 == false) goto L5;
        long r9 = this.zzf;
    L7:
        if (r8 == (-9223372036854775807L)) goto L10;
        r9 = Math.min(r8 / 2, r9);
    L10:
        if (r9 > 0) goto L12;
        return true;
    L12:
        if (r5 < r9) goto L14;
        return true;
    L14:
        if (this.zzb.zza() >= zza()) goto L21;
        return false;
    L21:
        return true;
    L5:
        r9 = this.zze;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final zzzv zzj() {
        return this.zzb;
    }
}
