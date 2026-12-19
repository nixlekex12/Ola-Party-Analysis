package com.google.android.gms.dynamite;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class DynamiteModule {

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = null;

    @NonNull
    public static final VersionPolicy zza = null;

    @Nullable
    @GuardedBy
    private static Boolean zzb = null;

    @Nullable
    @GuardedBy
    private static String zzc = null;

    @GuardedBy
    private static boolean zzd = false;

    @GuardedBy
    private static int zze = -1;

    @Nullable
    @GuardedBy
    private static Boolean zzf;
    private static final ThreadLocal zzg = null;
    private static final ThreadLocal zzh = null;
    private static final VersionPolicy.IVersions zzi = null;

    @Nullable
    @GuardedBy
    private static zzq zzk;

    @Nullable
    @GuardedBy
    private static zzr zzl;
    private final Context zzj;

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @Nullable
        @GuardedBy
        public static ClassLoader sClassLoader;

        public DynamiteLoaderClassLoader() {
        }
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String r1, zzp r2) {
            super(r1);
        }

        /* synthetic */ LoadingException(String r1, Throwable r2, zzp r3) {
            super(r1, r2);
        }
    }

    public interface VersionPolicy {

        @KeepForSdk
        public interface IVersions {
            int zza(@NonNull Context r1, @NonNull String r2);

            int zzb(@NonNull Context r1, @NonNull String r2, boolean r3) throws LoadingException;
        }

        @KeepForSdk
        public static class SelectionResult {

            @KeepForSdk
            public int localVersion;

            @KeepForSdk
            public int remoteVersion;

            @KeepForSdk
            public int selection;

            public SelectionResult() {
            }
        }

        @NonNull
        @KeepForSdk
        SelectionResult selectModule(@NonNull Context r1, @NonNull String r2, @NonNull IVersions r3) throws LoadingException;
    }

    static {
        zzg = new ThreadLocal();
        zzh = new zzd();
        zzi = new zze();
        PREFER_REMOTE = new zzf();
        PREFER_LOCAL = new zzg();
        PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();
        PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();
        PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();
        PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
        zza = new zzl();
    }

    private DynamiteModule(Context r1) {
        Preconditions.checkNotNull(r1);
        this.zzj = r1;
    }

    @KeepForSdk
    public static int getLocalVersion(@NonNull Context r5, @NonNull String r6) {
        Class<?> r7 = r5.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + r6 + ".ModuleDescriptor");     // Catch: Exception -> L9 ClassNotFoundException -> L11
        Field r2 = r7.getDeclaredField("MODULE_ID");     // Catch: Exception -> L9 ClassNotFoundException -> L11
        Field r8 = r7.getDeclaredField("MODULE_VERSION");     // Catch: Exception -> L9 ClassNotFoundException -> L11
        if (Objects.equal(r2.get(null), r6) == true) goto L8;
        Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(r2.get(null)) + "' didn't match expected id '" + r6 + "'");     // Catch: Exception -> L9 ClassNotFoundException -> L11
        return 0;
    L8:
        return r8.getInt(null);
    L11:
        Log.w("DynamiteModule", "Local module descriptor class for " + r6 + " not found.");
    L12:
        return 0;
    L9:
        e = move-exception;
        Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
        goto L12
    }

    @KeepForSdk
    public static int getRemoteVersion(@NonNull Context r1, @NonNull String r2) {
        return zza(r1, r2, false);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static DynamiteModule load(@NonNull Context r16, @NonNull VersionPolicy r17, @NonNull String r18) throws LoadingException {
        Context r5 = r16.getApplicationContext();
        if (r5 == null) goto L133;
        ThreadLocal r0 = zzg;
        zzn r7 = (zzn) r0.get();
        zzn r8 = new zzn(null);
        r0.set(r8);
        ThreadLocal r9 = zzh;
        long r10 = ((Long) r9.get()).longValue();
        r9.set(Long.valueOf(SystemClock.elapsedRealtime()));     // Catch: Throwable -> L122
        VersionPolicy.SelectionResult r11 = r17.selectModule(r16, r18, zzi);     // Catch: Throwable -> L122
        Log.i("DynamiteModule", "Considering local module " + r18 + ":" + r11.localVersion + " and remote module " + r18 + ":" + r11.remoteVersion);     // Catch: Throwable -> L122
        int r6 = r11.selection;     // Catch: Throwable -> L122
        if (r6 == 0) goto L121;
        if (r6 != (-1)) goto L13;
        if (r11.localVersion == 0) goto L121;
        r6 = -1;
    L13:
        if (r6 == 1) goto L15;
    L16:
        if (r6 != (-1)) goto L19;
    L17:
        DynamiteModule r1 = zzc(r5, r18);     // Catch: Throwable -> L122
    L107:
        ThreadLocal r2 = zzh;
        if (r10 != 0) goto L110;
        r2.remove();
    L111:
        Cursor r3 = r8.zza;
        if (r3 == null) goto L114;
        r3.close();
    L114:
        zzg.set(r7);
        return r1;
    L110:
        r2.set(Long.valueOf(r10));
        goto L111
    L19:
        if (r6 != 1) goto L119;
        int r14 = r11.remoteVersion;     // Catch: LoadingException -> L100 Throwable -> L122
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L89:
        th = move-exception;
        throw th;     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L23:
        if (zzf(r16) == false) goto L88;
        Boolean r15 = zzb;     // Catch: Throwable -> L89
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L89
        if (r15 == null) goto L86;
        if (r15.booleanValue() == false) goto L65;
        Log.i("DynamiteModule", "Selected remote version of " + r18 + ", version >= " + r14);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        zzr r12 = zzl;     // Catch: Throwable -> L62
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L62
        if (r12 == null) goto L61;
        zzn r4 = (zzn) r0.get();     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        if (r4 == null) goto L59;
        if (r4.zza == null) goto L59;
        Context r13 = r16.getApplicationContext();     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        Cursor r19 = r4.zza;     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        ObjectWrapper.wrap(null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L55:
        th = move-exception;
        throw th;     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L41:
        if (zze < 2) goto L43;
        boolean r110 = true;
    L44:
        Boolean r111 = Boolean.valueOf(r110);     // Catch: Throwable -> L55
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L55
        if (r111.booleanValue() == false) goto L49;
        IObjectWrapper r20 = r12.zzf(ObjectWrapper.wrap(r13), r18, r14, ObjectWrapper.wrap(r19));     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L50:
        Context r21 = (Context) ObjectWrapper.unwrap(r20);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        if (r21 == null) goto L54;
        DynamiteModule r22 = new DynamiteModule(r21);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L80:
        r1 = r22;
        goto L107
    L54:
        throw new LoadingException("Failed to get module context", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L49:
        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        r20 = r12.zze(ObjectWrapper.wrap(r13), r18, r14, ObjectWrapper.wrap(r19));     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        goto L50
    L43:
        r110 = false;
    L59:
        throw new LoadingException("No result cursor", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L61:
        throw new LoadingException("DynamiteLoaderV2 was not cached.", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L62:
        th = move-exception;
        throw th;     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L65:
        Log.i("DynamiteModule", "Selected remote version of " + r18 + ", version >= " + r14);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        zzq r23 = zzg(r16);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        if (r23 == null) goto L84;
        int r24 = r23.zze();     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        if (r24 < 3) goto L74;
        zzn r25 = (zzn) r0.get();     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        if (r25 == null) goto L73;
        IObjectWrapper r26 = r23.zzi(ObjectWrapper.wrap(r16), r18, r14, ObjectWrapper.wrap(r25.zza));     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L77:
        Object r27 = ObjectWrapper.unwrap(r26);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        if (r27 == null) goto L82;
        r22 = new DynamiteModule((Context) r27);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        goto L80
    L82:
        throw new LoadingException("Failed to load remote module.", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L73:
        throw new LoadingException("No cached result cursor holder", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L74:
        if (r24 != 2) goto L76;
        Log.w("DynamiteModule", "IDynamite loader version = 2");     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        r26 = r23.zzj(ObjectWrapper.wrap(r16), r18, r14);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        goto L77
    L76:
        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        r26 = r23.zzh(ObjectWrapper.wrap(r16), r18, r14);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
        goto L77
    L84:
        throw new LoadingException("Failed to create IDynamiteLoader.", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L86:
        throw new LoadingException("Failed to determine which loading route to use.", null);     // Catch: Throwable -> L92 LoadingException -> L95 RemoteException -> L97
    L88:
        throw new LoadingException("Remote loading disabled", null);     // Catch: Throwable -> L89
    L97:
        e = move-exception;
        throw new LoadingException("Failed to load remote module.", e, null);     // Catch: LoadingException -> L100 Throwable -> L122
    L95:
        e = move-exception;
        throw e;     // Catch: LoadingException -> L100 Throwable -> L122
    L92:
        th = move-exception;
        CrashUtils.addDynamiteErrorToDropBox(r16, th);     // Catch: LoadingException -> L100 Throwable -> L122
        throw new LoadingException("Failed to load remote module.", th, null);     // Catch: LoadingException -> L100 Throwable -> L122
    L100:
        e = move-exception;
        Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());     // Catch: Throwable -> L122
        int r28 = r11.localVersion;     // Catch: Throwable -> L122
        if (r28 == 0) goto L117;
        if (r17.selectModule(r16, r18, new zzo(r28, 0)).selection == (-1)) goto L17;
    L117:
        throw new LoadingException("Remote load failed. No local fallback found.", e, null);     // Catch: Throwable -> L122
    L119:
        throw new LoadingException("VersionPolicy returned invalid code:" + r6, null);     // Catch: Throwable -> L122
    L15:
        if (r11.remoteVersion != 0) goto L16;
    L121:
        throw new LoadingException("No acceptable module " + r18 + " found. Local version is " + r11.localVersion + " and remote version is " + r11.remoteVersion + ".", null);     // Catch: Throwable -> L122
    L122:
        th = move-exception;
        ThreadLocal r29 = zzh;
        if (r10 != 0) goto L126;
        r29.remove();
    L127:
        Cursor r30 = r8.zza;
        if (r30 == null) goto L130;
        r30.close();
    L130:
        zzg.set(r7);
        throw th;
    L126:
        r29.set(Long.valueOf(r10));
        goto L127
    L133:
        throw new LoadingException("null application Context", null);
    }

    public static int zza(@NonNull Context r10, @NonNull String r11, boolean r12) {
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L120
        Boolean r1 = zzb;     // Catch: Throwable -> L117
        Cursor r2 = null;
        int r3 = 0;
        if (r1 == null) goto L138;
    L60:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L117
        if (r1.booleanValue() == true) goto L128;
        zzq r4 = zzg(r10);     // Catch: Throwable -> L120
        if (r4 != null) goto L132;
    L111:
        return r3;
    L132:
        int r0 = r4.zze();     // Catch: RemoteException -> L106 Throwable -> L112
        if (r0 < 3) goto L101;
        zzn r5 = (zzn) zzg.get();     // Catch: RemoteException -> L106 Throwable -> L112
        if (r5 == null) goto L78;
        Cursor r6 = r5.zza;     // Catch: RemoteException -> L106 Throwable -> L112
        if (r6 == null) goto L78;
        r3 = r6.getInt(0);     // Catch: RemoteException -> L106 Throwable -> L112
    L131:
    L78:
        Cursor r13 = (Cursor) ObjectWrapper.unwrap(r4.zzk(ObjectWrapper.wrap(r10), r11, r12, ((Long) zzh.get()).longValue()));     // Catch: RemoteException -> L106 Throwable -> L112
        if (r13 != null) goto L137;
    L92:
        Log.w("DynamiteModule", "Failed to retrieve remote module version.");     // Catch: Throwable -> L96 RemoteException -> L98
        if (r13 == null) goto L131;
        r13.close();     // Catch: Throwable -> L120
        goto L131
    L137:
    L98:
        RemoteException e = e;
        r2 = r13;
    L108:
        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e.getMessage());     // Catch: Throwable -> L112
        if (r2 == null) goto L111;
        r2.close();     // Catch: Throwable -> L120
    L96:
        Throwable th = th;
        r2 = r13;
    L114:
        if (r2 == null) goto L116;
        r2.close();     // Catch: Throwable -> L120
    L116:
        throw th;     // Catch: Throwable -> L120
    L81:
        if (r13.moveToFirst() == false) goto L92;
        int r14 = r13.getInt(0);     // Catch: Throwable -> L96 RemoteException -> L98
        if (r14 > 0) goto L86;
    L88:
        r2 = r13;
    L89:
        if (r2 == null) goto L91;
        r2.close();     // Catch: Throwable -> L120
    L91:
        r3 = r14;
        goto L131
    L86:
        if (zze(r13) == false) goto L88;
    L101:
        if (r0 != 2) goto L103;
        Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");     // Catch: RemoteException -> L106 Throwable -> L112
        r3 = r4.zzg(ObjectWrapper.wrap(r10), r11, r12);     // Catch: RemoteException -> L106 Throwable -> L112
        goto L131
    L103:
        Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");     // Catch: RemoteException -> L106 Throwable -> L112
        r3 = r4.zzf(ObjectWrapper.wrap(r10), r11, r12);     // Catch: RemoteException -> L106 Throwable -> L112
    L106:
        e = move-exception;
        e = e;
    L112:
        th = move-exception;
        th = th;
        goto L114
    L128:
        return zzb(r10, r11, r12, false);
    L65:
        e = move-exception;
        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e.getMessage());     // Catch: Throwable -> L120
        return 0;
    L138:
        Field r7 = r10.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");     // Catch: Throwable -> L53 IllegalAccessException -> L55 ClassNotFoundException -> L57 Throwable -> L117
        Class<?> r8 = r7.getDeclaringClass();     // Catch: Throwable -> L53 IllegalAccessException -> L55 ClassNotFoundException -> L57 Throwable -> L117
        monitor-enter(r8);     // Catch: Throwable -> L53 IllegalAccessException -> L55 ClassNotFoundException -> L57 Throwable -> L117
        ClassLoader r9 = (ClassLoader) r7.get(null);     // Catch: Throwable -> L50
        if (r9 != ClassLoader.getSystemClassLoader()) goto L13;
    L11:
        r1 = Boolean.FALSE;     // Catch: Throwable -> L50
    L48:
        monitor-exit(r8);     // Catch: Throwable -> L50
    L59:
        zzb = r1;     // Catch: Throwable -> L117
        goto L60
    L13:
        if (r9 == null) goto L17;
        zzd(r9);     // Catch: LoadingException -> L123 Throwable -> L50
    L15:
        r1 = Boolean.TRUE;     // Catch: Throwable -> L50
        goto L48
    L17:
        if (zzf(r10) == true) goto L22;
        monitor-exit(r8);     // Catch: Throwable -> L50
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L117
        return 0;
    L22:
        if (zzd == true) goto L47;
        Boolean r15 = Boolean.TRUE;     // Catch: Throwable -> L50
        if (r15.equals(null) == true) goto L47;
        int r16 = zzb(r10, r11, r12, true);     // Catch: LoadingException -> L46 Throwable -> L50
        String r17 = zzc;     // Catch: LoadingException -> L46 Throwable -> L50
        if (r17 != null) goto L30;
    L43:
        monitor-exit(r8);     // Catch: Throwable -> L50
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L117
        return r16;
    L30:
        if (r17.isEmpty() == true) goto L43;
        ClassLoader r18 = zzb.zza();     // Catch: LoadingException -> L46 Throwable -> L50
        if (r18 == null) goto L36;
    L39:
        zzd(r18);     // Catch: LoadingException -> L46 Throwable -> L50
        r7.set(null, r18);     // Catch: LoadingException -> L46 Throwable -> L50
        zzb = r15;     // Catch: LoadingException -> L46 Throwable -> L50
        monitor-exit(r8);     // Catch: Throwable -> L50
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L117
        return r16;
    L36:
        if (Build.VERSION.SDK_INT < 29) goto L38;
        String r19 = zzc;     // Catch: LoadingException -> L46 Throwable -> L50
        Preconditions.checkNotNull(r19);     // Catch: LoadingException -> L46 Throwable -> L50
        r18 = new DelegateLastClassLoader(r19, ClassLoader.getSystemClassLoader());     // Catch: LoadingException -> L46 Throwable -> L50
        goto L39
    L38:
        String r20 = zzc;     // Catch: LoadingException -> L46 Throwable -> L50
        Preconditions.checkNotNull(r20);     // Catch: LoadingException -> L46 Throwable -> L50
        r18 = new zzc(r20, ClassLoader.getSystemClassLoader());     // Catch: LoadingException -> L46 Throwable -> L50
    L46:
        r7.set(null, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L50
    L47:
        r7.set(null, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        throw th;     // Catch: Throwable -> L53 IllegalAccessException -> L55 ClassNotFoundException -> L57 Throwable -> L117
    L53:
        e = move-exception;
        Log.w("DynamiteModule", "Failed to load module via V2: " + e.toString());     // Catch: Throwable -> L117
        r1 = Boolean.FALSE;     // Catch: Throwable -> L117
    L117:
        th = move-exception;
        throw th;     // Catch: Throwable -> L120
    L120:
        th = move-exception;
        CrashUtils.addDynamiteErrorToDropBox(r10, th);
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private static int zzb(Context r8, String r9, boolean r10, boolean r11) throws LoadingException {
        ?? r0 = 0;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        ContentResolver r4 = r8.getContentResolver();     // Catch: Throwable -> L44 Exception -> L46
        long r5 = ((Long) zzh.get()).longValue();     // Catch: Throwable -> L44 Exception -> L46
        String r12 = "api_force_staging";
        boolean r7 = true;
        if (true == r10) goto L6;
        r12 = "api";
    L6:
        Cursor r13 = r4.query(new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority("com.google.android.gms.chimera").path(r12).appendPath(r9).appendQueryParameter("requestStartTime", String.valueOf(r5)).build(), null, null, null, null);     // Catch: Throwable -> L44 Exception -> L46
        if (r13 != null) goto L58;
    L42:
        Log.w("DynamiteModule", "Failed to retrieve remote module version.");     // Catch: Exception -> L37 Throwable -> L53
        throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r3 == true ? 1 : 0);     // Catch: Exception -> L37 Throwable -> L53
    L58:
    L37:
        Exception e = e;
    L49:
        if ((e instanceof LoadingException) == false) goto L52;
        throw e;     // Catch: Throwable -> L53
    L52:
        throw new LoadingException("V2 version check failed: " + e.getMessage(), e, r1 == true ? 1 : 0);     // Catch: Throwable -> L53
    L9:
        if (r13.moveToFirst() == false) goto L42;
        boolean r14 = false;
        int r15 = r13.getInt(0);     // Catch: Exception -> L37 Throwable -> L53
        if (r15 > 0) goto L13;
    L32:
        if (r11 == false) goto L39;
        if (r14 == false) goto L39;
        throw new LoadingException("forcing fallback to container DynamiteLoader impl", r2 == true ? 1 : 0);     // Catch: Exception -> L37 Throwable -> L53
    L39:
        if (r13 == null) goto L41;
        r13.close();
    L41:
        return r15;
    L13:
        monitor-enter(DynamiteModule.class);     // Catch: Exception -> L37 Throwable -> L53
        zzc = r13.getString(2);     // Catch: Throwable -> L29
        int r6 = r13.getColumnIndex("loaderVersion");     // Catch: Throwable -> L29
        if (r6 < 0) goto L18;
        zze = r13.getInt(r6);     // Catch: Throwable -> L29
    L18:
        int r16 = r13.getColumnIndex("disableStandaloneDynamiteLoader2");     // Catch: Throwable -> L29
        if (r16 >= 0) goto L21;
    L25:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L29
        if (zze(r13) == false) goto L32;
        r13 = null;
        goto L32
    L21:
        if (r13.getInt(r16) != 0) goto L24;
        r7 = false;
    L24:
        zzd = r7;     // Catch: Throwable -> L29
        r14 = r7;
    L29:
        th = move-exception;
        throw th;     // Catch: Exception -> L37 Throwable -> L53
    L53:
        Throwable th = th;
        r0 = r8;
    L55:
        if (r0 == 0) goto L57;
        r0.close();
    L57:
        throw th;
    L46:
        e = move-exception;
        e = e;
    L44:
        th = move-exception;
        th = th;
        goto L55
    }

    private static DynamiteModule zzc(Context r1, String r2) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(r2)));
        return new DynamiteModule(r1);
    }

    @GuardedBy
    private static void zzd(ClassLoader r3) throws LoadingException {
        zzp r0 = null;
        IBinder r4 = (IBinder) r3.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: NoSuchMethodException -> L12 Throwable -> L14 InstantiationException -> L16 IllegalAccessException -> L18 ClassNotFoundException -> L20
        if (r4 != null) goto L6;
        zzr r1 = null;
    L10:
        zzl = r1;     // Catch: NoSuchMethodException -> L12 Throwable -> L14 InstantiationException -> L16 IllegalAccessException -> L18 ClassNotFoundException -> L20
        return;
    L6:
        IInterface r2 = r4.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");     // Catch: NoSuchMethodException -> L12 Throwable -> L14 InstantiationException -> L16 IllegalAccessException -> L18 ClassNotFoundException -> L20
        if ((r2 instanceof zzr) == false) goto L9;
        r1 = (zzr) r2;     // Catch: NoSuchMethodException -> L12 Throwable -> L14 InstantiationException -> L16 IllegalAccessException -> L18 ClassNotFoundException -> L20
        goto L10
    L9:
        r1 = new zzr(r4);     // Catch: NoSuchMethodException -> L12 Throwable -> L14 InstantiationException -> L16 IllegalAccessException -> L18 ClassNotFoundException -> L20
    L14:
        e = move-exception;
        throw new LoadingException("Failed to instantiate dynamite loader", e, r0);
    }

    private static boolean zze(Cursor r2) {
        zzn r0 = (zzn) zzg.get();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zza != null) goto L10;
        r0.zza = r2;
        return true;
    L10:
        return false;
    }

    @GuardedBy
    private static boolean zzf(Context r6) {
        Boolean r0 = Boolean.TRUE;
        if (r0.equals(null) == false) goto L6;
        return true;
    L6:
        if (r0.equals(zzf) == false) goto L8;
        return true;
    L8:
        boolean r3 = false;
        if (zzf != null) goto L23;
        ProviderInfo r1 = r6.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
        if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r6, ExceptionCode.CRASH_EXCEPTION) != 0) goto L16;
        if (r1 == null) goto L16;
        if ("com.google.android.gms".equals(r1.packageName) == false) goto L16;
        r3 = true;
    L16:
        Boolean r7 = Boolean.valueOf(r3);
        zzf = r7;
        r3 = r7.booleanValue();
        if (r3 == false) goto L23;
        ApplicationInfo r8 = r1.applicationInfo;
        if (r8 == null) goto L23;
        if ((r8.flags & 129) != 0) goto L23;
        Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
        zzd = true;
    L23:
        if (r3 == true) goto L25;
        Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
    L25:
        return r3;
    }

    @Nullable
    private static zzq zzg(Context r5) {
        monitor-enter(DynamiteModule.class);
        zzq r1 = zzk;     // Catch: Throwable -> L24
        if (r1 == null) goto L27;
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        return r1;
    L27:
        IBinder r6 = (IBinder) r5.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();     // Catch: Exception -> L20 Throwable -> L24
        if (r6 != null) goto L12;
        zzq r2 = null;
    L16:
        if (r2 == null) goto L22;
        zzk = r2;     // Catch: Exception -> L20 Throwable -> L24
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        return r2;
    L22:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        return null;
    L12:
        IInterface r3 = r6.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");     // Catch: Exception -> L20 Throwable -> L24
        if ((r3 instanceof zzq) == false) goto L15;
        r2 = (zzq) r3;     // Catch: Exception -> L20 Throwable -> L24
        goto L16
    L15:
        r2 = new zzq(r6);     // Catch: Exception -> L20 Throwable -> L24
    L20:
        e = move-exception;
        Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e.getMessage());     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public Context getModuleContext() {
        return this.zzj;
    }

    @NonNull
    @KeepForSdk
    public IBinder instantiate(@NonNull String r4) throws LoadingException {
        return (IBinder) this.zzj.getClassLoader().loadClass(r4).newInstance();
    L4:
        e = move-exception;
        throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(r4)), e, null);
    }
}
