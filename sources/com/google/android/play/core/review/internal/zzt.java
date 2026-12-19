package com.google.android.play.core.review.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt {
    private static final Map zza = null;
    private final Context zzb;
    private final zzi zzc;
    private final String zzd;
    private final List zze;

    @GuardedBy
    private final Set zzf;
    private final Object zzg;
    private boolean zzh;
    private final Intent zzi;
    private final WeakReference zzj;
    private final IBinder.DeathRecipient zzk;

    @GuardedBy
    private final AtomicInteger zzl;

    @Nullable
    private ServiceConnection zzm;

    @Nullable
    private IInterface zzn;
    private final com.google.android.play.core.review.zze zzo;

    static {
        zza = new HashMap();
    }

    public zzt(Context r1, zzi r2, String r3, Intent r4, com.google.android.play.core.review.zze r5, @Nullable zzo r6, byte[] r7) {
        this.zze = new ArrayList();
        this.zzf = new HashSet();
        this.zzg = new Object();
        this.zzk = new zzl(this);
        this.zzl = new AtomicInteger(0);
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = "com.google.android.finsky.inappreviewservice.InAppReviewService";
        this.zzi = r4;
        this.zzo = r5;
        this.zzj = new WeakReference(null);
    }

    static /* bridge */ /* synthetic */ Context zza(zzt r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ ServiceConnection zzb(zzt r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ IInterface zzd(zzt r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ zzi zzf(zzt r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ List zzg(zzt r0) {
        return r0.zze;
    }

    public static /* synthetic */ void zzh(zzt r4) {
        r4.zzc.zzd("reportBinderDeath", new Object[0]);
        zzo r0 = (zzo) r4.zzj.get();
        if (r0 == null) goto L5;
        r4.zzc.zzd("calling onBinderDied", new Object[0]);
        r0.zza();
    L10:
        r4.zzt();
        return;
    L5:
        r4.zzc.zzd("%s : Binder has died.", new Object[]{r4.zzd});
        Iterator r1 = r4.zze.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ((zzj) r1.next()).zzc(r4.zzs());
        goto L7
    L9:
        r4.zze.clear();
        goto L10
    }

    static /* bridge */ /* synthetic */ void zzi(zzt r0, ServiceConnection r1) {
        r0.zzm = null;
    }

    static /* bridge */ /* synthetic */ void zzj(zzt r0, boolean r1) {
        r0.zzh = false;
    }

    static /* bridge */ /* synthetic */ void zzk(zzt r0, IInterface r1) {
        r0.zzn = r1;
    }

    static /* bridge */ /* synthetic */ void zzl(zzt r0) {
        r0.zzt();
    }

    static /* bridge */ /* synthetic */ void zzm(zzt r4, zzj r5) {
        if (r4.zzn != null) goto L15;
        if (r4.zzh == true) goto L15;
        r4.zzc.zzd("Initiate binding to the service.", new Object[0]);
        r4.zze.add(r5);
        zzs r6 = new zzs(r4, null);
        r4.zzm = r6;
        r4.zzh = true;
        if (r4.zzb.bindService(r4.zzi, r6, 1) == true) goto L21;
        r4.zzc.zzd("Failed to bind to the service.", new Object[0]);
        r4.zzh = false;
        Iterator r7 = r4.zze.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        ((zzj) r7.next()).zzc(new zzu());
        goto L10
    L12:
        r4.zze.clear();
        return;
    L21:
        return;
    L15:
        if (r4.zzh == false) goto L18;
        r4.zzc.zzd("Waiting to bind to the service.", new Object[0]);
        r4.zze.add(r5);
        return;
    L18:
        r5.run();
    }

    static /* bridge */ /* synthetic */ void zzn(zzt r4) {
        r4.zzc.zzd("linkToDeath", new Object[0]);
        r4.zzn.asBinder().linkToDeath(r4.zzk, 0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        r4.zzc.zzc(e, "linkToDeath failed", new Object[0]);
    }

    static /* bridge */ /* synthetic */ void zzo(zzt r4) {
        r4.zzc.zzd("unlinkToDeath", new Object[0]);
        r4.zzn.asBinder().unlinkToDeath(r4.zzk, 0);
    }

    private final RemoteException zzs() {
        return new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died."));
    }

    private final void zzt() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        Iterator r1 = this.zzf.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        ((TaskCompletionSource) r1.next()).trySetException(zzs());     // Catch: Throwable -> L11
        goto L6
    L8:
        this.zzf.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final Handler zzc() {
        Map r0 = zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0.containsKey(this.zzd) == true) goto L7;
        b r1 = new b(this.zzd, 10, "\u200bcom.google.android.play.core.review.internal.zzt", "com.google.android.play.core.review.internal.zzt#zzc");     // Catch: Throwable -> L10
        f.h(r1, "\u200bcom.google.android.play.core.review.internal.zzt").start();     // Catch: Throwable -> L10
        r0.put(this.zzd, new Handler(r1.getLooper()));     // Catch: Throwable -> L10
    L7:
        Handler r2 = (Handler) r0.get(this.zzd);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    }

    @Nullable
    public final IInterface zze() {
        return this.zzn;
    }

    public final void zzp(zzj r4, @Nullable final TaskCompletionSource r5) {
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzf.add(r5);     // Catch: Throwable -> L17
        r5.getTask().addOnCompleteListener(new zzk(this, r5));     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        Object r6 = this.zzg;
        monitor-enter(r6);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (this.zzl.getAndIncrement() <= 0) goto L11;
        this.zzc.zza("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L14
    L11:
        monitor-exit(r6);     // Catch: Throwable -> L14
        zzm r7 = new zzm(this, r4.zzb(), r4);
        zzc().post(r7);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzq(TaskCompletionSource r2, Task r3) {
        Object r4 = this.zzg;
        monitor-enter(r4);
        this.zzf.remove(r2);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzr(TaskCompletionSource r4) {
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzf.remove(r4);     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        Object r5 = this.zzg;
        monitor-enter(r5);
    L18:
        th = move-exception;
        throw th;
    L9:
        if (this.zzl.get() > 0) goto L11;
    L15:
        monitor-exit(r5);     // Catch: Throwable -> L18
        zzn r6 = new zzn(this);
        zzc().post(r6);
        return;
    L11:
        if (this.zzl.decrementAndGet() <= 0) goto L15;
        this.zzc.zzd("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L18
        monitor-exit(r5);     // Catch: Throwable -> L18
        return;
    L21:
        th = move-exception;
        throw th;
    }
}
