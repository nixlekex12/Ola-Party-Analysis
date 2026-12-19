package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzhm implements zzhj {

    @GuardedBy
    private static zzhm zza;

    @Nullable
    private final Context zzb;

    @Nullable
    private final ContentObserver zzc;

    private zzhm() {
    }

    private zzhm(Context r4) {
        this.zzb = r4;
        zzhl r0 = new zzhl(this, null);
        this.zzc = r0;
        r4.getContentResolver().registerContentObserver(zzgz.zza, true, r0);
    }

    static zzhm zza(Context r2) {
        monitor-enter(zzhm.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (zza == null) goto L7;
    L11:
        zzhm r3 = zza;     // Catch: Throwable -> L14
        monitor-exit(zzhm.class);     // Catch: Throwable -> L14
        return r3;
    L7:
        if (PermissionChecker.c(r2, "com.google.android.providers.gsf.permission.READ_GSERVICES") != 0) goto L9;
        zzhm r1 = new zzhm(r2);     // Catch: Throwable -> L14
    L10:
        zza = r1;     // Catch: Throwable -> L14
        goto L11
    L9:
        r1 = new zzhm();     // Catch: Throwable -> L14
        goto L10
    }

    static synchronized void zze() {
        monitor-enter(zzhm.class);
        zzhm r1 = zza;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        Context r2 = r1.zzb;     // Catch: Throwable -> L14
        if (r2 == null) goto L11;
        if (r1.zzc == null) goto L11;
        r2.getContentResolver().unregisterContentObserver(zza.zzc);     // Catch: Throwable -> L14
    L11:
        zza = null;     // Catch: Throwable -> L14
        monitor-exit(zzhm.class);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.measurement.zzhj
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb(String r1) {
        return zzc(r1);
    }

    @Nullable
    public final String zzc(final String r4) {
        if (this.zzb != null) goto L14;
        return null;
    L14:
        return (String) zzhh.zza(new zzhk(this, r4));
    L11:
        e = move-exception;
        Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(r4)), e);
        return null;
    }

    final /* synthetic */ String zzd(String r3) {
        return zzgz.zza(this.zzb.getContentResolver(), r3, null);
    }
}
