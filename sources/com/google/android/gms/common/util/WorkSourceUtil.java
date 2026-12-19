package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class WorkSourceUtil {
    private static final int zza = 0;
    private static final Method zzb = null;
    private static final Method zzc = null;
    private static final Method zzd = null;
    private static final Method zze = null;
    private static final Method zzf = null;
    private static final Method zzg = null;
    private static final Method zzh = null;
    private static final Method zzi = null;

    @GuardedBy
    private static Boolean zzj;

    static {
        zza = Process.myUid();
        Method r5 = WorkSource.class.getMethod("add", new Class[]{Integer.TYPE});     // Catch: Exception -> L5
    L6:
        zzb = r5;
        if (PlatformVersion.isAtLeastJellyBeanMR2() == true) goto L64;
    L10:
        Method r1 = null;
    L11:
        zzc = r1;
        Method r2 = WorkSource.class.getMethod("size", new Class[0]);     // Catch: Exception -> L14
    L15:
        zzd = r2;
        Method r3 = WorkSource.class.getMethod("get", new Class[]{Integer.TYPE});     // Catch: Exception -> L18
    L19:
        zze = r3;
        if (PlatformVersion.isAtLeastJellyBeanMR2() == true) goto L50;
    L24:
        Method r4 = null;
    L25:
        zzf = r4;
        if (PlatformVersion.isAtLeastP() == true) goto L60;
    L31:
        Method r6 = null;
    L32:
        zzg = r6;
        if (PlatformVersion.isAtLeastP() == true) goto L54;
    L38:
        Method r0 = null;
    L39:
        zzh = r0;
        if (PlatformVersion.isAtLeastP() == true) goto L58;
    L44:
        Method r7 = null;
    L45:
        zzi = r7;
        zzj = null;
        return;
    L58:
        r7 = WorkSource.class.getMethod("isEmpty", new Class[0]);     // Catch: Exception -> L48
        r7.setAccessible(true);     // Catch: Exception -> L47
        goto L45
    L54:
        r0 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", new Class[]{Integer.TYPE, String.class});     // Catch: Exception -> L36
    L36:
        e = move-exception;
        Log.w("WorkSourceUtil", "Missing WorkChain class", e);
        goto L38
    L60:
        r6 = WorkSource.class.getMethod("createWorkChain", new Class[0]);     // Catch: Exception -> L29
    L29:
        e = move-exception;
        Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e);
        goto L31
    L50:
        r4 = WorkSource.class.getMethod("getName", new Class[]{Integer.TYPE});     // Catch: Exception -> L23
    L18:
        r3 = null;
    L14:
        r2 = null;
        goto L15
    L64:
        r1 = WorkSource.class.getMethod("add", new Class[]{Integer.TYPE, String.class});     // Catch: Exception -> L49
    L5:
        r5 = null;
        goto L6
    }

    private WorkSourceUtil() {
    }

    @KeepForSdk
    public static void add(@NonNull WorkSource r6, int r7, @NonNull String r8) {
        Method r0 = zzc;
        if (r0 == null) goto L12;
        if (r8 != null) goto L19;
        r8 = "";
    L19:
        r0.invoke(r6, new Object[]{Integer.valueOf(r7), r8});     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        return;
    L12:
        Method r9 = zzb;
        if (r9 == null) goto L23;
        r9.invoke(r6, new Object[]{Integer.valueOf(r7)});     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        return;
    }

    @NonNull
    @KeepForSdk
    public static WorkSource fromPackage(@NonNull Context r3, @NonNull String r4) {
        if (r3 != null) goto L5;
    L15:
        return null;
    L5:
        if (r3.getPackageManager() == null) goto L15;
        if (r4 == null) goto L15;
        ApplicationInfo r5 = Wrappers.packageManager(r3).getApplicationInfo(r4, 0);     // Catch: PackageManager.NameNotFoundException -> L14
        if (r5 != null) goto L12;
        String r6 = "Could not get applicationInfo from package: ";
    L10:
        Log.e("WorkSourceUtil", r6.concat(r4));
        return null;
    L12:
        int r7 = r5.uid;
        WorkSource r0 = new WorkSource();
        add(r0, r7, r4);
        return r0;
    L14:
        r6 = "Could not find package: ";
        goto L10
    }

    @NonNull
    @KeepForSdk
    public static WorkSource fromPackageAndModuleExperimentalPi(@NonNull Context r9, @NonNull String r10, @NonNull String r11) {
        if (r9 != null) goto L5;
    L32:
        Log.w("WorkSourceUtil", "Unexpected null arguments");
        return null;
    L5:
        if (r9.getPackageManager() == null) goto L32;
        if (r11 == null) goto L32;
        if (r10 == null) goto L32;
        int r2 = -1;
        ApplicationInfo r12 = Wrappers.packageManager(r9).getApplicationInfo(r10, 0);     // Catch: PackageManager.NameNotFoundException -> L14
        if (r12 != null) goto L13;
        String r13 = "Could not get applicationInfo from package: ";
    L15:
        Log.e("WorkSourceUtil", r13.concat(r10));
    L16:
        if (r2 >= 0) goto L18;
        return null;
    L18:
        WorkSource r14 = new WorkSource();
        Method r0 = zzg;
        if (r0 == null) goto L30;
        Method r4 = zzh;
        if (r4 == null) goto L30;
        Object r1 = r0.invoke(r14, new Object[0]);     // Catch: Exception -> L28
        int r5 = zza;     // Catch: Exception -> L28
        if (r2 == r5) goto L26;
        r4.invoke(r1, new Object[]{Integer.valueOf(r2), r10});     // Catch: Exception -> L28
    L26:
        r4.invoke(r1, new Object[]{Integer.valueOf(r5), r11});     // Catch: Exception -> L28
    L31:
        return r14;
    L28:
        e = move-exception;
        Log.w("WorkSourceUtil", "Unable to assign chained blame through WorkSource", e);
    L30:
        add(r14, r2, r10);
        goto L31
    L13:
        r2 = r12.uid;
    L14:
        r13 = "Could not find package: ";
        goto L15
    }

    @KeepForSdk
    public static int get(@NonNull WorkSource r3, int r4) {
        Method r0 = zze;
        if (r0 != null) goto L10;
    L9:
        return 0;
    L10:
        Object r5 = r0.invoke(r3, new Object[]{Integer.valueOf(r4)});     // Catch: Exception -> L7
        Preconditions.checkNotNull(r5);     // Catch: Exception -> L7
        return ((Integer) r5).intValue();
    L7:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        goto L9
    }

    @NonNull
    @KeepForSdk
    public static String getName(@NonNull WorkSource r3, int r4) {
        Method r0 = zzf;
        if (r0 != null) goto L11;
        return null;
    L11:
        return (String) r0.invoke(r3, new Object[]{Integer.valueOf(r4)});
    L7:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        return null;
    }

    @NonNull
    @KeepForSdk
    public static List<String> getNames(@NonNull WorkSource r5) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        if (r5 != null) goto L5;
        int r2 = 0;
    L6:
        if (r2 == 0) goto L12;
    L7:
        if (r1 >= r2) goto L12;
        String r3 = getName(r5, r1);
        if (Strings.isEmptyOrWhitespace(r3) == true) goto L11;
        Preconditions.checkNotNull(r3);
        r0.add(r3);
    L11:
        r1 = r1 + 1;
    L12:
        return r0;
    L5:
        r2 = size(r5);
        goto L6
    }

    @KeepForSdk
    public static synchronized boolean hasWorkSourcePermission(@NonNull Context r3) {
        monitor-enter(WorkSourceUtil.class);
        Boolean r1 = zzj;     // Catch: Throwable -> L19
        if (r1 == null) goto L9;
        boolean r4 = r1.booleanValue();     // Catch: Throwable -> L19
        monitor-exit(WorkSourceUtil.class);
        return r4;
    L9:
        boolean r2 = false;
        if (r3 != null) goto L14;
        monitor-exit(WorkSourceUtil.class);
        return false;
    L14:
        if (ContextCompat.checkSelfPermission(r3, "android.permission.UPDATE_DEVICE_STATS") != 0) goto L16;
        r2 = true;
    L16:
        Boolean r5 = Boolean.valueOf(r2);     // Catch: Throwable -> L19
        zzj = r5;     // Catch: Throwable -> L19
        boolean r6 = r5.booleanValue();     // Catch: Throwable -> L19
        monitor-exit(WorkSourceUtil.class);
        return r6;
    L19:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public static boolean isEmpty(@NonNull WorkSource r4) {
        Method r0 = zzi;
        if (r0 == null) goto L9;
        Object r1 = r0.invoke(r4, new Object[0]);     // Catch: Exception -> L6
        Preconditions.checkNotNull(r1);     // Catch: Exception -> L6
        return ((Boolean) r1).booleanValue();
    L6:
        e = move-exception;
        Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e);
    L9:
        if (size(r4) != 0) goto L12;
        return true;
    L12:
        return false;
    }

    @KeepForSdk
    public static int size(@NonNull WorkSource r3) {
        Method r0 = zzd;
        if (r0 != null) goto L9;
    L8:
        return 0;
    L9:
        Object r4 = r0.invoke(r3, new Object[0]);     // Catch: Exception -> L6
        Preconditions.checkNotNull(r4);     // Catch: Exception -> L6
        return ((Integer) r4).intValue();
    L6:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        goto L8
    }
}
