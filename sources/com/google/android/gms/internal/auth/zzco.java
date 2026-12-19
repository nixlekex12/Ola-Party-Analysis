package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzco implements zzcl {

    @GuardedBy
    private static zzco zza;

    @Nullable
    private final Context zzb;

    @Nullable
    private final ContentObserver zzc;

    private zzco() {
    }

    private zzco(Context r4) {
        this.zzb = r4;
        zzcn r0 = new zzcn(this, null);
        this.zzc = r0;
        r4.getContentResolver().registerContentObserver(zzcb.zza, true, r0);
    }

    static zzco zza(Context r2) {
        monitor-enter(zzco.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (zza == null) goto L7;
    L11:
        zzco r3 = zza;     // Catch: Throwable -> L14
        monitor-exit(zzco.class);     // Catch: Throwable -> L14
        return r3;
    L7:
        if (PermissionChecker.c(r2, "com.google.android.providers.gsf.permission.READ_GSERVICES") != 0) goto L9;
        zzco r1 = new zzco(r2);     // Catch: Throwable -> L14
    L10:
        zza = r1;     // Catch: Throwable -> L14
        goto L11
    L9:
        r1 = new zzco();     // Catch: Throwable -> L14
        goto L10
    }

    static synchronized void zze() {
        monitor-enter(zzco.class);
        zzco r1 = zza;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        Context r2 = r1.zzb;     // Catch: Throwable -> L14
        if (r2 == null) goto L11;
        if (r1.zzc == null) goto L11;
        r2.getContentResolver().unregisterContentObserver(zza.zzc);     // Catch: Throwable -> L14
    L11:
        zza = null;     // Catch: Throwable -> L14
        monitor-exit(zzco.class);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.auth.zzcl
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb(String r1) {
        return zzc(r1);
    }

    @Nullable
    public final String zzc(final String r4) {
        Context r0 = this.zzb;
        if (r0 != null) goto L5;
    L15:
        return null;
    L5:
        if (zzcc.zza(r0) == true) goto L15;
        return (String) zzcj.zza(new zzcm(this, r4));
    L9:
        e = move-exception;
        Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(r4)), e);
        goto L15
    }

    final /* synthetic */ String zzd(String r3) {
        return zzcb.zza(this.zzb.getContentResolver(), r3, null);
    }
}
