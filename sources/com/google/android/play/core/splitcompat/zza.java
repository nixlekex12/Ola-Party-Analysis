package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.play.core.splitinstall.internal.zzbk;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zza {
    private final zze zza;

    public zza(zze r1) {
        this.zza = r1;
    }

    public static final int zzc(AssetManager r3, File r4) {
        return ((Integer) zzbk.zzd(r3, "addAssetPath", Integer.class, String.class, r4.getPath())).intValue();
    }

    public final synchronized void zza(Context r2, Set r3) {
        monitor-enter(this);
        AssetManager r4 = r2.getAssets();     // Catch: Throwable -> L10
        Iterator r5 = r3.iterator();     // Catch: Throwable -> L10
    L5:
        if (r5.hasNext() == false) goto L8;
        zzc(r4, (File) r5.next());     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    final synchronized boolean zzb(Context r5, Set r6) {
        monitor-enter(this);
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();     // Catch: Throwable -> L8 Exception -> L10
        StrictMode.allowThreadDiskReads();     // Catch: Exception -> L6 Throwable -> L8
        StrictMode.allowThreadDiskWrites();     // Catch: Exception -> L6 Throwable -> L8
    L38:
        HashSet r1 = new HashSet();     // Catch: Throwable -> L23 Exception -> L25
        Iterator r7 = r6.iterator();     // Catch: Throwable -> L23 Exception -> L25
    L15:
        if (r7.hasNext() == false) goto L17;
        String r2 = (String) r7.next();     // Catch: Throwable -> L23 Exception -> L25
        r1.add(this.zza.zzg(r2));     // Catch: Throwable -> L23 Exception -> L25
        goto L15
    L17:
        zza(r5, r1);     // Catch: Throwable -> L23 Exception -> L25
        if (r0 == null) goto L20;
        StrictMode.setThreadPolicy(r0);     // Catch: Throwable -> L8
    L20:
        boolean r8 = true;
    L21:
        monitor-exit(this);
        return r8;
    L23:
        th = move-exception;
        if (r0 == null) goto L33;
        StrictMode.setThreadPolicy(r0);     // Catch: Throwable -> L8
    L33:
        throw th;     // Catch: Throwable -> L8
    L25:
        e = move-exception;
        Log.e("SplitCompat", "Error installing additional splits", e);     // Catch: Throwable -> L23
        if (r0 == null) goto L29;
        StrictMode.setThreadPolicy(r0);     // Catch: Throwable -> L8
    L29:
        r8 = false;
    L6:
        e = e;
    L12:
        Log.i("SplitCompat", "Unable to set up strict mode.", e);     // Catch: Throwable -> L8
    L10:
        e = e;
        r0 = null;
    L8:
        th = move-exception;
        throw th;
    }
}
