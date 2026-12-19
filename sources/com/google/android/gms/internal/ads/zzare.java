package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzare implements Comparable {
    private final zzarp zza;
    private final int zzb;
    private final String zzc;
    private final int zzd;
    private final Object zze;

    @Nullable
    @GuardedBy
    private final zzari zzf;
    private Integer zzg;
    private zzarh zzh;

    @GuardedBy
    private boolean zzi;

    @Nullable
    private zzaqn zzj;

    @GuardedBy
    private zzard zzk;
    private final zzaqs zzl;

    public zzare(int r3, String r4, @Nullable zzari r5) {
        if (zzarp.zza == false) goto L5;
        zzarp r0 = new zzarp();
    L6:
        this.zza = r0;
        this.zze = new Object();
        int r1 = 0;
        this.zzi = false;
        this.zzj = null;
        this.zzb = r3;
        this.zzc = r4;
        this.zzf = r5;
        this.zzl = new zzaqs();
        if (TextUtils.isEmpty(r4) == true) goto L13;
        Uri r6 = Uri.parse(r4);
        if (r6 == null) goto L13;
        String r7 = r6.getHost();
        if (r7 == null) goto L13;
        r1 = r7.hashCode();
    L13:
        this.zzd = r1;
        return;
    L5:
        r0 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ zzarp zzi(zzare r0) {
        return r0.zza;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r2) {
        return this.zzg.intValue() - ((zzare) r2).zzg.intValue();
    }

    public final String toString() {
        String r0 = String.valueOf(Integer.toHexString(this.zzd));
        zzw();
        return "[ ] " + this.zzc + " " + "0x".concat(r0) + " NORMAL " + this.zzg;
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzl.zzb();
    }

    public final int zzc() {
        return this.zzd;
    }

    @Nullable
    public final zzaqn zzd() {
        return this.zzj;
    }

    public final zzare zze(zzaqn r1) {
        this.zzj = r1;
        return this;
    }

    public final zzare zzf(zzarh r1) {
        this.zzh = r1;
        return this;
    }

    public final zzare zzg(int r1) {
        this.zzg = Integer.valueOf(r1);
        return this;
    }

    protected abstract zzark zzh(zzara r1);

    public final String zzj() {
        int r0 = this.zzb;
        String r1 = this.zzc;
        if (r0 != 0) goto L5;
        return r1;
    L5:
        return Integer.toString(1) + "-" + r1;
    }

    public final String zzk() {
        return this.zzc;
    }

    public Map zzl() throws zzaqm {
        return Collections.emptyMap();
    }

    public final void zzm(String r4) {
        if (zzarp.zza == false) goto L6;
        this.zza.zza(r4, Thread.currentThread().getId());
        return;
    }

    public final void zzn(zzarn r3) {
        Object r0 = this.zze;
        monitor-enter(r0);
        zzari r1 = this.zzf;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        r1.zza(r3);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    protected abstract void zzo(Object r1);

    final void zzp(String r5) {
        zzarh r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzb(this);
    L6:
        if (zzarp.zza == false) goto L13;
        long r1 = Thread.currentThread().getId();
        if (Looper.myLooper() == Looper.getMainLooper()) goto L11;
        new Handler(Looper.getMainLooper()).post(new zzarc(this, r5, r1));
        return;
    L11:
        this.zza.zza(r5, r1);
        this.zza.zzb(toString());
        return;
    }

    public final void zzq() {
        Object r0 = this.zze;
        monitor-enter(r0);
        this.zzi = true;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    final void zzr() {
        Object r0 = this.zze;
        monitor-enter(r0);
        zzard r1 = this.zzk;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.zza(this);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    final void zzs(zzark r3) {
        Object r0 = this.zze;
        monitor-enter(r0);
        zzard r1 = this.zzk;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.zzb(this, r3);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    final void zzt(int r2) {
        zzarh r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzc(this, r2);
        return;
    }

    final void zzu(zzard r2) {
        Object r0 = this.zze;
        monitor-enter(r0);
        this.zzk = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzv() {
        Object r0 = this.zze;
        monitor-enter(r0);
        boolean r1 = this.zzi;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzw() {
        Object r0 = this.zze;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        throw th;
    }

    public byte[] zzx() throws zzaqm {
        return null;
    }

    public final zzaqs zzy() {
        return this.zzl;
    }
}
