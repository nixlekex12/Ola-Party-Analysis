package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(14)
@MainThread
final class zzim implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ zzin zza;

    /* synthetic */ zzim(zzin r1, zzil r2) {
        this.zza = r1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r9, Bundle r10) {
        this.zza.zzs.zzaz().zzj().zza("onActivityCreated");     // Catch: Throwable -> L30 RuntimeException -> L32
        Intent r0 = r9.getIntent();     // Catch: Throwable -> L30 RuntimeException -> L32
        if (r0 != null) goto L6;
    L4:
        this.zza.zzs.zzs().zzr(r9, r10);
        return;
    L6:
        Uri r4 = r0.getData();     // Catch: Throwable -> L30 RuntimeException -> L32
        if (r4 == null) goto L4;
        if (r4.isHierarchical() == false) goto L4;
        this.zza.zzs.zzv();     // Catch: Throwable -> L30 RuntimeException -> L32
        String r1 = r0.getStringExtra("android.intent.extra.REFERRER_NAME");     // Catch: Throwable -> L30 RuntimeException -> L32
        boolean r3 = true;
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(r1) == false) goto L14;
    L19:
        boolean r2 = true;
    L20:
        if (true == r2) goto L22;
        String r5 = "auto";
    L23:
        String r6 = r5;
        String r7 = r4.getQueryParameter("referrer");     // Catch: Throwable -> L30 RuntimeException -> L32
        if (r10 == null) goto L28;
        r3 = false;
    L28:
        this.zza.zzs.zzaA().zzp(new zzik(this, r3, r4, r6, r7));     // Catch: Throwable -> L30 RuntimeException -> L32
    L22:
        r5 = "gs";
        goto L23
    L14:
        if ("https://www.google.com".equals(r1) == true) goto L19;
        if ("android-app://com.google.appcrawler".equals(r1) == true) goto L19;
        r2 = false;
    L30:
        th = move-exception;
        this.zza.zzs.zzs().zzr(r9, r10);
        throw th;
    L32:
        e = move-exception;
        this.zza.zzs.zzaz().zzd().zzb("Throwable caught in onActivityCreated", e);     // Catch: Throwable -> L30
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r2) {
        this.zza.zzs.zzs().zzs(r2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity r5) {
        this.zza.zzs.zzs().zzt(r5);
        zzkr r6 = this.zza.zzs.zzu();
        long r0 = r6.zzs.zzaw().elapsedRealtime();
        r6.zzs.zzaA().zzp(new zzkk(r6, r0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity r6) {
        zzkr r0 = this.zza.zzs.zzu();
        long r1 = r0.zzs.zzaw().elapsedRealtime();
        r0.zzs.zzaA().zzp(new zzkj(r0, r1));
        this.zza.zzs.zzs().zzu(r6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r2, Bundle r3) {
        this.zza.zzs.zzs().zzv(r2, r3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r1) {
    }
}
