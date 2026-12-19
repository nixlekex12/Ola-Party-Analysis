package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcbr {
    private final Clock zza;
    private final zzccc zzb;
    private final LinkedList zzc;
    private final Object zzd;
    private final String zze;
    private final String zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;

    zzcbr(Clock r5, zzccc r6, String r7, String r8) {
        this.zzd = new Object();
        this.zzg = -1;
        this.zzh = -1;
        this.zzi = 0;
        this.zzj = -1;
        this.zzk = -1;
        this.zza = r5;
        this.zzb = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzc = new LinkedList();
    }

    static /* bridge */ /* synthetic */ Clock zzb(zzcbr r0) {
        return r0.zza;
    }

    public final Bundle zza() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        Bundle r1 = new Bundle();     // Catch: Throwable -> L11
        r1.putString("seq_num", this.zze);     // Catch: Throwable -> L11
        r1.putString("slotid", this.zzf);     // Catch: Throwable -> L11
        r1.putBoolean("ismediation", false);     // Catch: Throwable -> L11
        r1.putLong("treq", this.zzj);     // Catch: Throwable -> L11
        r1.putLong("tresponse", this.zzk);     // Catch: Throwable -> L11
        r1.putLong("timp", this.zzg);     // Catch: Throwable -> L11
        r1.putLong("tload", this.zzh);     // Catch: Throwable -> L11
        r1.putLong("pcc", this.zzi);     // Catch: Throwable -> L11
        r1.putLong("tfetch", -1);     // Catch: Throwable -> L11
        ArrayList<? extends Parcelable> r2 = new ArrayList();     // Catch: Throwable -> L11
        Iterator r3 = this.zzc.iterator();     // Catch: Throwable -> L11
    L6:
        if (r3.hasNext() == false) goto L8;
        r2.add(((zzcbq) r3.next()).zzb());     // Catch: Throwable -> L11
        goto L6
    L8:
        r1.putParcelableArrayList("tclick", r2);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L11:
        th = move-exception;
        throw th;
    }

    public final String zzc() {
        return this.zze;
    }

    public final void zzd() {
        Object r0 = this.zzd;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzk == (-1)) goto L7;
        zzcbq r1 = new zzcbq(this);     // Catch: Throwable -> L9
        r1.zzd();     // Catch: Throwable -> L9
        this.zzc.add(r1);     // Catch: Throwable -> L9
        this.zzi++;     // Catch: Throwable -> L9
        this.zzb.zzf();     // Catch: Throwable -> L9
        this.zzb.zze(this);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public final void zze() {
        Object r0 = this.zzd;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zzk != (-1)) goto L7;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L7:
        if (this.zzc.isEmpty() == true) goto L11;
        zzcbq r1 = (zzcbq) this.zzc.getLast();     // Catch: Throwable -> L13
        if (r1.zza() != (-1)) goto L11;
        r1.zzc();     // Catch: Throwable -> L13
        this.zzb.zze(this);     // Catch: Throwable -> L13
        goto L11
    }

    public final void zzf() {
        Object r0 = this.zzd;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zzk != (-1)) goto L7;
    L9:
        this.zzb.zzg();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (this.zzg != (-1)) goto L9;
        this.zzg = this.zza.elapsedRealtime();     // Catch: Throwable -> L12
        this.zzb.zze(this);     // Catch: Throwable -> L12
        goto L9
    }

    public final void zzg() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzb.zzh();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzh(boolean r6) {
        Object r7 = this.zzd;
        monitor-enter(r7);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzk == (-1)) goto L7;
        this.zzh = this.zza.elapsedRealtime();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r7);     // Catch: Throwable -> L9
    }

    public final void zzi() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzb.zzi();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzj(com.google.android.gms.ads.internal.client.zzl r5) {
        Object r0 = this.zzd;
        monitor-enter(r0);
        long r1 = this.zza.elapsedRealtime();     // Catch: Throwable -> L7
        this.zzj = r1;     // Catch: Throwable -> L7
        this.zzb.zzj(r5, r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzk(long r5) {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzk = r5;     // Catch: Throwable -> L9
        if (r5 == (-1)) goto L7;
        this.zzb.zze(this);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
