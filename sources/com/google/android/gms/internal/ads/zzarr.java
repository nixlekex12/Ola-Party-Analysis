package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
final class zzarr implements zzard {
    private final Map zza;

    @Nullable
    private final zzaqq zzb;

    @Nullable
    private final BlockingQueue zzc;
    private final zzaqv zzd;

    zzarr(@NonNull zzaqq r2, @NonNull BlockingQueue r3, zzaqv r4) {
        this.zza = new HashMap();
        this.zzd = r4;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzard
    public final synchronized void zza(zzare r6) {
        monitor-enter(this);
        Map r0 = this.zza;     // Catch: Throwable -> L20
        String r7 = r6.zzj();     // Catch: Throwable -> L20
        List r1 = (List) r0.remove(r7);     // Catch: Throwable -> L20
        if (r1 != null) goto L6;
    L18:
        monitor-exit(this);
        return;
    L6:
        if (r1.isEmpty() == true) goto L18;
        if (zzarq.zzb == false) goto L10;
        zzarq.zzd("%d waiting requests for cacheKey=%s; resend to network", new Object[]{Integer.valueOf(r1.size()), r7});     // Catch: Throwable -> L20
    L10:
        zzare r2 = (zzare) r1.remove(0);     // Catch: Throwable -> L20
        this.zza.put(r7, r1);     // Catch: Throwable -> L20
        r2.zzu(this);     // Catch: Throwable -> L20
        this.zzc.put(r2);     // Catch: InterruptedException -> L14 Throwable -> L20
        monitor-exit(this);
        return;
    L14:
        e = move-exception;
        zzarq.zzb("Couldn't add request to queue. %s", new Object[]{e.toString()});     // Catch: Throwable -> L20
        Thread.currentThread().interrupt();     // Catch: Throwable -> L20
        this.zzb.zzb();     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzard
    public final void zzb(zzare r5, zzark r6) {
        zzaqn r0 = r6.zzb;
        if (r0 != null) goto L5;
    L23:
        zza(r5);
        return;
    L5:
        if (r0.zza(System.currentTimeMillis()) == true) goto L23;
        String r7 = r5.zzj();
        monitor-enter(this);
        List r1 = (List) this.zza.remove(r7);     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        if (r1 != null) goto L13;
        return;
    L13:
        if (zzarq.zzb == false) goto L15;
        zzarq.zzd("Releasing %d waiting requests for cacheKey=%s.", new Object[]{Integer.valueOf(r1.size()), r7});
    L15:
        Iterator r8 = r1.iterator();
    L17:
        if (r8.hasNext() == false) goto L28;
        this.zzd.zzb((zzare) r8.next(), r6, null);
        goto L17
    L28:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    final synchronized boolean zzc(zzare r6) {
        monitor-enter(this);
        Map r0 = this.zza;     // Catch: Throwable -> L18
        String r1 = r6.zzj();     // Catch: Throwable -> L18
        if (r0.containsKey(r1) == false) goto L13;
        List r2 = (List) this.zza.get(r1);     // Catch: Throwable -> L18
        if (r2 != null) goto L8;
        r2 = new ArrayList();     // Catch: Throwable -> L18
    L8:
        r6.zzm("waiting-for-response");     // Catch: Throwable -> L18
        r2.add(r6);     // Catch: Throwable -> L18
        this.zza.put(r1, r2);     // Catch: Throwable -> L18
        if (zzarq.zzb == false) goto L11;
        zzarq.zza("Request for cacheKey=%s is in flight, putting on hold.", new Object[]{r1});     // Catch: Throwable -> L18
    L11:
        monitor-exit(this);
        return true;
    L13:
        this.zza.put(r1, null);     // Catch: Throwable -> L18
        r6.zzu(this);     // Catch: Throwable -> L18
        if (zzarq.zzb == false) goto L16;
        zzarq.zza("new request, sending to network %s", new Object[]{r1});     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return false;
    L18:
        th = move-exception;
        throw th;
    }
}
