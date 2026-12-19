package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelf {
    private final Clock zza;
    private final zzelh zzb;
    private final zzfoe zzc;

    @GuardedBy
    private final LinkedHashMap zzd;
    private final boolean zze;
    private final zzehq zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;

    public zzelf(Clock r2, zzelh r3, zzehq r4, zzfoe r5) {
        this.zzd = new LinkedHashMap();
        this.zza = r2;
        this.zzb = r3;
        zzbeg r6 = zzbep.zzhb;
        this.zze = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue();
        this.zzf = r4;
        this.zzc = r5;
    }

    static /* bridge */ /* synthetic */ zzehq zzb(zzelf r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzelh zzc(zzelf r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzfoe zzd(zzelf r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Clock zze(zzelf r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ LinkedHashMap zzh(zzelf r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ boolean zzn(zzelf r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ boolean zzo(zzelf r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ boolean zzp(zzelf r0, zzfgt r1) {
        return r0.zzq(r1);
    }

    private final synchronized boolean zzq(zzfgt r3) {
        monitor-enter(this);
        zzele r4 = (zzele) this.zzd.get(r3);     // Catch: Throwable -> L16
        if (r4 != null) goto L8;
        monitor-exit(this);
        return false;
    L8:
        if (r4.zzc == 8) goto L12;
        monitor-exit(this);
        return false;
    L12:
        monitor-exit(this);
        return true;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized long zza() {
        monitor-enter(this);
        long r0 = this.zzh;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    final synchronized com.google.common.util.concurrent.m zzf(zzfhf r20, zzfgt r21, com.google.common.util.concurrent.m r22, zzfoa r23) {
        monitor-enter(this);
        zzfgw r5 = r20.zzb.zzb;     // Catch: Throwable -> L10
        long r3 = this.zza.elapsedRealtime();     // Catch: Throwable -> L10
        String r7 = r21.zzx;     // Catch: Throwable -> L10
        if (r7 == null) goto L8;
        this.zzd.put(r21, new zzele(r7, r21.zzag, 9, 0, null));     // Catch: Throwable -> L10
        zzgft.zzr(r22, new zzeld(this, r3, r5, r21, r7, r23, r20), zzcci.zzf);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r22;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzg() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L12
        Iterator r1 = this.zzd.entrySet().iterator();     // Catch: Throwable -> L12
    L5:
        if (r1.hasNext() == false) goto L9;
        zzele r2 = (zzele) ((Map.Entry) r1.next()).getValue();     // Catch: Throwable -> L12
        if (r2.zzc == Integer.MAX_VALUE) goto L5;
        r0.add(r2.toString());     // Catch: Throwable -> L12
        goto L5
    L9:
        String r3 = TextUtils.join("_", r0);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r3;
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzi(@Nullable zzfgt r5) {
        monitor-enter(this);
        this.zzh = this.zza.elapsedRealtime() - this.zzi;     // Catch: Throwable -> L9
        if (r5 == null) goto L6;
        this.zzf.zze(r5);     // Catch: Throwable -> L9
    L6:
        this.zzg = true;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzj() {
        monitor-enter(this);
        this.zzh = this.zza.elapsedRealtime() - this.zzi;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzk(List r11) {
        monitor-enter(this);
        this.zzi = this.zza.elapsedRealtime();     // Catch: Throwable -> L12
        Iterator r12 = r11.iterator();     // Catch: Throwable -> L12
    L5:
        if (r12.hasNext() == false) goto L10;
        zzfgt r0 = (zzfgt) r12.next();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r0.zzx) == true) goto L5;
        this.zzd.put(r0, new zzele(r0.zzx, r0.zzag, Integer.MAX_VALUE, 0, null));     // Catch: Throwable -> L12
        goto L5
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzl() {
        monitor-enter(this);
        this.zzi = this.zza.elapsedRealtime();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzm(zzfgt r2) {
        monitor-enter(this);
        zzele r3 = (zzele) this.zzd.get(r2);     // Catch: Throwable -> L12
        if (r3 != null) goto L6;
    L10:
        monitor-exit(this);
        return;
    L6:
        if (this.zzg == true) goto L10;
        r3.zzc = 8;     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
