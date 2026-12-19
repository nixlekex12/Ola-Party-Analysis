package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzekq {

    @GuardedBy
    private final Map zza;

    @GuardedBy
    private final List zzb;

    @GuardedBy
    private final zzggm zzc;

    @GuardedBy
    private final List zzd;

    @GuardedBy
    private final Set zze;

    @GuardedBy
    private zzelg zzf;

    @GuardedBy
    private int zzg;
    private final String zzh;
    private final int zzi;
    private final zzelf zzj;
    private zzfgt zzk;

    @GuardedBy
    private boolean zzl;

    zzekq(zzfhf r3, zzelf r4, zzggm r5) {
        this.zza = new HashMap();
        this.zzb = new ArrayList();
        this.zzd = new ArrayList();
        this.zze = new HashSet();
        this.zzg = Integer.MAX_VALUE;
        int r0 = 0;
        this.zzl = false;
        this.zzi = r3.zzb.zzb.zzq;
        this.zzj = r4;
        this.zzc = r5;
        this.zzh = zzelm.zzc(r3);
        List r6 = r3.zzb.zza;
    L4:
        if (r0 >= r6.size()) goto L6;
        this.zza.put((zzfgt) r6.get(r0), Integer.valueOf(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        this.zzb.addAll(r6);
    }

    private final synchronized void zze() {
        monitor-enter(this);
        this.zzj.zzi(this.zzk);     // Catch: Throwable -> L11
        zzelg r0 = this.zzf;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        this.zzc.zzc(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.zzc.zzd(new zzelj(3, this.zzh));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private final synchronized boolean zzf(boolean r5) {
        monitor-enter(this);
        Iterator r0 = this.zzb.iterator();     // Catch: Throwable -> L22
    L4:
        if (r0.hasNext() == false) goto L21;
        zzfgt r1 = (zzfgt) r0.next();     // Catch: Throwable -> L22
        Integer r2 = (Integer) this.zza.get(r1);     // Catch: Throwable -> L22
        if (r2 == null) goto L9;
        int r3 = r2.intValue();     // Catch: Throwable -> L22
    L10:
        Integer r4 = Integer.valueOf(r3);     // Catch: Throwable -> L22
        if (r5 == true) goto L15;
        if (this.zze.contains(r1.zzau) == true) goto L4;
    L15:
        if (r4.intValue() < this.zzg) goto L16;
        if (r4.intValue() <= this.zzg) goto L4;
    L16:
        boolean r6 = true;
    L17:
        monitor-exit(this);
        return r6;
    L9:
        r3 = Integer.MAX_VALUE;
    L21:
        r6 = false;
    L22:
        th = move-exception;
        throw th;
    }

    private final synchronized boolean zzg() {
        monitor-enter(this);
        Iterator r0 = this.zzd.iterator();     // Catch: Throwable -> L16
    L4:
        if (r0.hasNext() == false) goto L15;
        zzfgt r1 = (zzfgt) r0.next();     // Catch: Throwable -> L16
        Integer r2 = (Integer) this.zza.get(r1);     // Catch: Throwable -> L16
        if (r2 == null) goto L9;
        int r3 = r2.intValue();     // Catch: Throwable -> L16
    L11:
        if (Integer.valueOf(r3).intValue() >= this.zzg) goto L4;
        boolean r4 = true;
    L13:
        monitor-exit(this);
        return r4;
    L9:
        r3 = Integer.MAX_VALUE;
        goto L11
    L15:
        r4 = false;
    L16:
        th = move-exception;
        throw th;
    }

    private final synchronized boolean zzh() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (zzf(true) == true) goto L12;
        if (zzg() == true) goto L12;
        monitor-exit(this);
        return false;
    L12:
        monitor-exit(this);
        return true;
    }

    private final synchronized boolean zzi() {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L5:
        if (this.zzl == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (this.zzb.isEmpty() == true) goto L18;
        if (((zzfgt) this.zzb.get(0)).zzaw == false) goto L18;
        if (this.zzd.isEmpty() == true) goto L18;
        monitor-exit(this);
        return false;
    L18:
        if (zzd() == true) goto L26;
        List r0 = this.zzd;     // Catch: Throwable -> L28
        int r2 = this.zzi;     // Catch: Throwable -> L28
        if (r0.size() >= r2) goto L26;
        if (zzf(false) == false) goto L26;
        monitor-exit(this);
        return true;
    L26:
        monitor-exit(this);
        return false;
    }

    @Nullable
    final synchronized zzfgt zza() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (zzi() == false) goto L21;
        int r0 = 0;
    L7:
        if (r0 >= this.zzb.size()) goto L21;
        zzfgt r1 = (zzfgt) this.zzb.get(r0);     // Catch: Throwable -> L23
        String r2 = r1.zzau;     // Catch: Throwable -> L23
        if (this.zze.contains(r2) == false) goto L12;
        r0 = r0 + 1;     // Catch: Throwable -> L23
        goto L7
    L12:
        if (r1.zzaw == false) goto L15;
        this.zzl = true;     // Catch: Throwable -> L23
    L15:
        if (TextUtils.isEmpty(r2) == true) goto L17;
        this.zze.add(r2);     // Catch: Throwable -> L23
    L17:
        this.zzd.add(r1);     // Catch: Throwable -> L23
        zzfgt r3 = (zzfgt) this.zzb.remove(r0);     // Catch: Throwable -> L23
        monitor-exit(this);
        return r3;
    L21:
        monitor-exit(this);
        return null;
    }

    final synchronized void zzb(Throwable r1, zzfgt r2) {
        monitor-enter(this);
        this.zzl = false;     // Catch: Throwable -> L13
        this.zzd.remove(r2);     // Catch: Throwable -> L13
        this.zze.remove(r2.zzau);     // Catch: Throwable -> L13
        if (zzd() == false) goto L7;
    L11:
        monitor-exit(this);
        return;
    L7:
        if (zzh() == true) goto L11;
        zze();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    final synchronized void zzc(zzelg r4, zzfgt r5) {
        monitor-enter(this);
        this.zzl = false;     // Catch: Throwable -> L28
        this.zzd.remove(r5);     // Catch: Throwable -> L28
        if (zzd() == false) goto L9;
        r4.zzq();     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L9:
        Integer r0 = (Integer) this.zza.get(r5);     // Catch: Throwable -> L28
        if (r0 == null) goto L12;
        int r1 = r0.intValue();     // Catch: Throwable -> L28
    L13:
        Integer r2 = Integer.valueOf(r1);     // Catch: Throwable -> L28
        if (r2.intValue() <= this.zzg) goto L19;
        this.zzj.zzm(r5);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L19:
        if (this.zzf == null) goto L21;
        this.zzj.zzm(this.zzk);     // Catch: Throwable -> L28
    L21:
        this.zzg = r2.intValue();     // Catch: Throwable -> L28
        this.zzf = r4;     // Catch: Throwable -> L28
        this.zzk = r5;     // Catch: Throwable -> L28
        if (zzh() == true) goto L26;
        zze();     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L26:
        monitor-exit(this);
        return;
    L12:
        r1 = Integer.MAX_VALUE;
    L28:
        th = move-exception;
        throw th;
    }

    final synchronized boolean zzd() {
        monitor-enter(this);
        boolean r0 = this.zzc.isDone();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
