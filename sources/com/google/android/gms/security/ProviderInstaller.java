package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class ProviderInstaller {
    private static final GoogleApiAvailabilityLight zza = null;
    private static final Object zzb = null;

    @GuardedBy
    private static Method zzc;

    @GuardedBy
    private static Method zzd;

    public interface ProviderInstallListener {
        void onProviderInstallFailed(int r1, @Nullable Intent r2);

        void onProviderInstalled();
    }

    static {
        zza = GoogleApiAvailabilityLight.getInstance();
        zzb = new Object();
        zzc = null;
        zzd = null;
    }

    public ProviderInstaller() {
    }

    public static void installIfNeeded(@NonNull Context r15) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        Preconditions.checkNotNull(r15, "Context must not be null");
        zza.verifyGooglePlayServicesIsAvailable(r15, 11925000);
        Object r0 = zzb;
        monitor-enter(r0);
        long r1 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L29
        Context r4 = DynamiteModule.load(r15, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.providerinstaller.dynamite").getModuleContext();     // Catch: DynamiteModule.LoadingException -> L8 Throwable -> L29
    L10:
        if (r4 == null) goto L14;
        zzc(r4, r15, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L14:
        long r5 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L29
        Context r6 = GooglePlayServicesUtilLight.getRemoteContext(r15);     // Catch: Throwable -> L29
        if (r6 != null) goto L32;
    L23:
        if (r6 == null) goto L27;
        zzc(r6, r15, "com.google.android.gms.common.security.ProviderInstallerImpl");     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L27:
        Log.e("ProviderInstaller", "Failed to get remote context");     // Catch: Throwable -> L29
        throw new GooglePlayServicesNotAvailableException(8);     // Catch: Throwable -> L29
    L32:
    L21:
        e = move-exception;
        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(String.valueOf(e.getMessage())));     // Catch: Throwable -> L29
        goto L23
    L17:
        if (zzd != null) goto L19;
        Class r14 = Long.TYPE;     // Catch: Exception -> L21 Throwable -> L29
        zzd = zzb(r6, "com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats", new Class[]{Context.class, r14, r14});     // Catch: Exception -> L21 Throwable -> L29
    L19:
        zzd.invoke(null, new Object[]{r15, Long.valueOf(r1), Long.valueOf(r5)});     // Catch: Exception -> L21 Throwable -> L29
    L8:
        e = move-exception;
        Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));     // Catch: Throwable -> L29
        r4 = null;
    L29:
        th = move-exception;
        throw th;
    }

    public static void installIfNeededAsync(@NonNull Context r1, @NonNull ProviderInstallListener r2) {
        Preconditions.checkNotNull(r1, "Context must not be null");
        Preconditions.checkNotNull(r2, "Listener must not be null");
        Preconditions.checkMainThread("Must be called on the UI thread");
        new zza(r1, r2).execute(new Void[0]);
    }

    static /* bridge */ /* synthetic */ GoogleApiAvailabilityLight zza() {
        return zza;
    }

    private static Method zzb(Context r0, String r1, String r2, Class[] r3) throws ClassNotFoundException, NoSuchMethodException {
        return r0.getClassLoader().loadClass(r1).getMethod(r2, r3);
    }

    @GuardedBy
    private static void zzc(Context r4, Context r5, String r6) throws GooglePlayServicesNotAvailableException {
    L7:
        e = move-exception;
        Throwable r7 = e.getCause();
        if (Log.isLoggable("ProviderInstaller", 6) == false) goto L15;
        if (r7 != null) goto L12;
        String r8 = e.getMessage();
    L13:
        Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(r8)));
        goto L15
    L12:
        r8 = r7.getMessage();
    L15:
        throw new GooglePlayServicesNotAvailableException(8);
    L3:
        if (zzc != null) goto L5;
        zzc = zzb(r4, r6, "insertProvider", new Class[]{Context.class});     // Catch: Exception -> L7
    L5:
        zzc.invoke(null, new Object[]{r4});     // Catch: Exception -> L7
    }
}
