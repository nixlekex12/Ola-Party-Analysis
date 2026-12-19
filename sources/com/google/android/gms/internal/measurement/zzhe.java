package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.collection.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhe implements zzhj {
    public static final String[] zza = null;

    @GuardedBy
    private static final Map zzb = null;
    private final ContentResolver zzc;
    private final Uri zzd;
    private final ContentObserver zze;
    private final Object zzf;
    private volatile Map zzg;

    @GuardedBy
    private final List zzh;

    static {
        zzb = new a();
        zza = new String[]{"key", "value"};
    }

    private zzhe(ContentResolver r3, Uri r4) {
        zzhd r0 = new zzhd(this, null);
        this.zze = r0;
        this.zzf = new Object();
        this.zzh = new ArrayList();
        r3.getClass();
        r4.getClass();
        this.zzc = r3;
        this.zzd = r4;
        r3.registerContentObserver(r4, false, r0);
    }

    public static zzhe zza(ContentResolver r4, Uri r5) {
        monitor-enter(zzhe.class);
        Map r1 = zzb;     // Catch: Throwable -> L11
        zzhe r2 = (zzhe) r1.get(r5);     // Catch: Throwable -> L11
        if (r2 == null) goto L18;
    L9:
        monitor-exit(zzhe.class);     // Catch: Throwable -> L11
        return r2;
    L18:
        zzhe r3 = new zzhe(r4, r5);     // Catch: SecurityException -> L15 Throwable -> L11
        r1.put(r5, r3);     // Catch: SecurityException -> L14 Throwable -> L11
    L8:
        r2 = r3;
    L11:
        th = move-exception;
        throw th;
    }

    static synchronized void zze() {
        monitor-enter(zzhe.class);
        Iterator r1 = zzb.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        zzhe r2 = (zzhe) r1.next();     // Catch: Throwable -> L11
        r2.zzc.unregisterContentObserver(r2.zze);     // Catch: Throwable -> L11
        goto L6
    L8:
        zzb.clear();     // Catch: Throwable -> L11
        monitor-exit(zzhe.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.measurement.zzhj
    public final /* bridge */ /* synthetic */ Object zzb(String r2) {
        return (String) zzc().get(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map zzc() {
        Map r0 = this.zzg;
        ?? r1 = r0;
        if (r0 != null) goto L24;
        Object r2 = this.zzf;
        monitor-enter(r2);
        Map r3 = this.zzg;     // Catch: Throwable -> L21
        ?? r4 = r3;
        if (r3 != null) goto L19;
        ?? r5 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L21
        Map r6 = (Map) zzhh.zza(new zzhc(this));     // Catch: Throwable -> L12 Throwable -> L14
        StrictMode.setThreadPolicy(r5);     // Catch: Throwable -> L21
    L16:
        this.zzg = r6;     // Catch: Throwable -> L21
        r5 = r6;
        r4 = r5;
    L12:
        th = move-exception;
        StrictMode.setThreadPolicy(r5);     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L14:
        Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");     // Catch: Throwable -> L12
        StrictMode.setThreadPolicy(r5);     // Catch: Throwable -> L21
        r6 = null;
    L19:
        monitor-exit(r2);     // Catch: Throwable -> L21
        r1 = r4;
    L21:
        th = move-exception;
        throw th;
    L24:
        if (r1 == 0) goto L27;
        return r1;
    L27:
        return Collections.emptyMap();
    }

    final /* synthetic */ Map zzd() {
        Cursor r0 = this.zzc.query(this.zzd, zza, null, null, null);
        if (r0 == null) goto L5;
        int r1 = r0.getCount();     // Catch: Throwable -> L21
        if (r1 != 0) goto L12;
        Map r2 = Collections.emptyMap();     // Catch: Throwable -> L21
        r0.close();
        return r2;
    L12:
        if (r1 > 256) goto L14;
        Map r3 = new a(r1);     // Catch: Throwable -> L21
    L16:
        if (r0.moveToNext() == false) goto L19;
        r3.put(r0.getString(0), r0.getString(1));     // Catch: Throwable -> L21
        goto L16
    L19:
        r0.close();
        return r3;
    L14:
        r3 = new HashMap(r1, 1.0f);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        r0.close();
        throw th;
    L5:
        return Collections.emptyMap();
    }

    public final void zzf() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        this.zzg = null;     // Catch: Throwable -> L17
        zzhy.zzd();     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        monitor-enter(this);
        Iterator r1 = this.zzh.iterator();     // Catch: Throwable -> L14
    L10:
        if (r1.hasNext() == false) goto L12;
        ((zzhf) r1.next()).zza();     // Catch: Throwable -> L14
        goto L10
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    L17:
        th = move-exception;
        throw th;
    }
}
