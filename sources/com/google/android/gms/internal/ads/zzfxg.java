package com.google.android.gms.internal.ads;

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
public final class zzfxg {
    private static final Map zza = null;
    private final Context zzb;
    private final zzfwv zzc;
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
    private final zzfwi zzo;

    static {
        zza = new HashMap();
    }

    public zzfxg(Context r1, zzfwv r2, String r3, Intent r4, zzfwi r5, @Nullable zzfxb r6) {
        this.zze = new ArrayList();
        this.zzf = new HashSet();
        this.zzg = new Object();
        this.zzk = new zzfwx(this);
        this.zzl = new AtomicInteger(0);
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = "OverlayDisplayService";
        this.zzi = r4;
        this.zzo = r5;
        this.zzj = new WeakReference(null);
    }

    static /* bridge */ /* synthetic */ Context zza(zzfxg r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ ServiceConnection zzb(zzfxg r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ IInterface zzd(zzfxg r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ zzfwv zzf(zzfxg r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Object zzg(zzfxg r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ List zzh(zzfxg r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ AtomicInteger zzi(zzfxg r0) {
        return r0.zzl;
    }

    public static /* synthetic */ void zzj(zzfxg r4) {
        r4.zzc.zzc("reportBinderDeath", new Object[0]);
        zzfxb r0 = (zzfxb) r4.zzj.get();
        if (r0 == null) goto L5;
        r4.zzc.zzc("calling onBinderDied", new Object[0]);
        r0.zza();
    L10:
        Object r1 = r4.zzg;
        monitor-enter(r1);
        r4.zzw();     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L5:
        r4.zzc.zzc("%s : Binder has died.", new Object[]{r4.zzd});
        Iterator r2 = r4.zze.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        ((zzfww) r2.next()).zzc(r4.zzv());
        goto L7
    L9:
        r4.zze.clear();
        goto L10
    }

    static /* bridge */ /* synthetic */ void zzk(zzfxg r0, ServiceConnection r1) {
        r0.zzm = null;
    }

    static /* bridge */ /* synthetic */ void zzl(zzfxg r0, boolean r1) {
        r0.zzh = false;
    }

    static /* bridge */ /* synthetic */ void zzm(zzfxg r0, IInterface r1) {
        r0.zzn = r1;
    }

    static /* bridge */ /* synthetic */ void zzn(final zzfxg r2, final TaskCompletionSource r3) {
        r2.zzf.add(r3);
        r3.getTask().addOnCompleteListener(new zzfwy(r2, r3));
    }

    static /* bridge */ /* synthetic */ void zzo(zzfxg r0) {
        r0.zzw();
    }

    static /* bridge */ /* synthetic */ void zzp(zzfxg r4, zzfww r5) {
        if (r4.zzn != null) goto L15;
        if (r4.zzh == true) goto L15;
        r4.zzc.zzc("Initiate binding to the service.", new Object[0]);
        r4.zze.add(r5);
        zzfxf r6 = new zzfxf(r4, null);
        r4.zzm = r6;
        r4.zzh = true;
        if (r4.zzb.bindService(r4.zzi, r6, 1) == true) goto L21;
        r4.zzc.zzc("Failed to bind to the service.", new Object[0]);
        r4.zzh = false;
        Iterator r7 = r4.zze.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        ((zzfww) r7.next()).zzc(new zzfxh());
        goto L10
    L12:
        r4.zze.clear();
        return;
    L21:
        return;
    L15:
        if (r4.zzh == false) goto L18;
        r4.zzc.zzc("Waiting to bind to the service.", new Object[0]);
        r4.zze.add(r5);
        return;
    L18:
        r5.run();
    }

    static /* bridge */ /* synthetic */ void zzq(zzfxg r4) {
        r4.zzc.zzc("linkToDeath", new Object[0]);
        r4.zzn.asBinder().linkToDeath(r4.zzk, 0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        r4.zzc.zzb(e, "linkToDeath failed", new Object[0]);
    }

    static /* bridge */ /* synthetic */ void zzr(zzfxg r4) {
        r4.zzc.zzc("unlinkToDeath", new Object[0]);
        r4.zzn.asBinder().unlinkToDeath(r4.zzk, 0);
    }

    private final RemoteException zzv() {
        return new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died."));
    }

    @GuardedBy
    private final void zzw() {
        Iterator r0 = this.zzf.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((TaskCompletionSource) r0.next()).trySetException(zzv());
        goto L4
    L6:
        this.zzf.clear();
    }

    public final Handler zzc() {
        Map r0 = zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0.containsKey(this.zzd) == true) goto L7;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b(this.zzd, 10, "\u200bcom.google.android.gms.internal.ads.zzfxg", "com.google.android.gms.internal.ads.zzfxg#zzc");     // Catch: Throwable -> L10
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.google.android.gms.internal.ads.zzfxg").start();     // Catch: Throwable -> L10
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

    public final void zzs(zzfww r3, @Nullable TaskCompletionSource r4) {
        zzfwz r0 = new zzfwz(this, r3.zzb(), r4, r3);
        zzc().post(r0);
    }

    final /* synthetic */ void zzt(TaskCompletionSource r2, Task r3) {
        Object r4 = this.zzg;
        monitor-enter(r4);
        this.zzf.remove(r2);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzu() {
        zzfxa r0 = new zzfxa(this);
        zzc().post(r0);
    }
}
