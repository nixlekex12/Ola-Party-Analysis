package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@ParametersAreNonnullByDefault
public class AdvertisingIdClient {

    @Nullable
    @GuardedBy
    BlockingServiceConnection zza;

    @Nullable
    @GuardedBy
    zzf zzb;

    @GuardedBy
    boolean zzc;
    final Object zzd;

    @Nullable
    @GuardedBy
    zzb zze;
    final long zzf;

    @GuardedBy
    private final Context zzg;

    @KeepForSdkWithMembers
    public static final class Info {

        @Nullable
        private final String zza;
        private final boolean zzb;

        @Deprecated
        public Info(@Nullable String r1, boolean r2) {
            this.zza = r1;
            this.zzb = r2;
        }

        @Nullable
        public String getId() {
            return this.zza;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.zzb;
        }

        @NonNull
        public String toString() {
            String r0 = this.zza;
            boolean r1 = this.zzb;
            StringBuilder r3 = new StringBuilder(String.valueOf(r0).length() + 7);
            r3.append("{");
            r3.append(r0);
            r3.append("}");
            r3.append(r1);
            return r3.toString();
        }
    }

    @KeepForSdk
    public AdvertisingIdClient(@NonNull Context r7) {
        this(r7, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, false, false);
    }

    @VisibleForTesting
    public AdvertisingIdClient(@NonNull Context r1, long r2, boolean r4, boolean r5) {
        this.zzd = new Object();
        Preconditions.checkNotNull(r1);
        if (r4 == false) goto L7;
        Context r6 = r1.getApplicationContext();
        if (r6 == null) goto L7;
        r1 = r6;
    L7:
        this.zzg = r1;
        this.zzc = false;
        this.zzf = r2;
    }

    @NonNull
    @KeepForSdk
    public static Info getAdvertisingIdInfo(@NonNull Context r9) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        AdvertisingIdClient r8 = new AdvertisingIdClient(r9, -1, true, false);
        long r0 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L6
        r8.zzb(false);     // Catch: Throwable -> L6
        Info r10 = r8.zzd(-1);     // Catch: Throwable -> L6
        r8.zzc(r10, true, 0.0f, SystemClock.elapsedRealtime() - r0, "", null);     // Catch: Throwable -> L6
        r8.zza();
        return r10;
    L6:
        th = move-exception;
        r8.zzc(null, true, 0.0f, -1, "", th);     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r8.zza();
        throw th;
    }

    @KeepForSdk
    public static boolean getIsAdIdFakeForDebugLogging(@NonNull Context r7) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        AdvertisingIdClient r6 = new AdvertisingIdClient(r7, -1, false, false);
        r6.zzb(false);     // Catch: Throwable -> L40
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");     // Catch: Throwable -> L40
        monitor-enter(r6);     // Catch: Throwable -> L40
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40
    L6:
        if (r6.zzc == true) goto L28;
        Object r0 = r6.zzd;     // Catch: Throwable -> L37
        monitor-enter(r0);     // Catch: Throwable -> L37
        zzb r1 = r6.zze;     // Catch: Throwable -> L25
        if (r1 == null) goto L24;
        if (r1.zzb == false) goto L24;
        monitor-exit(r0);     // Catch: Throwable -> L25
        r6.zzb(false);     // Catch: Exception -> L20 Throwable -> L37
    L16:
        if (r6.zzc == true) goto L28;
        throw new IOException("AdvertisingIdClient cannot reconnect.");     // Catch: Throwable -> L37
    L20:
        e = move-exception;
        throw new IOException("AdvertisingIdClient cannot reconnect.", e);     // Catch: Throwable -> L37
    L24:
        throw new IOException("AdvertisingIdClient is not connected.");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L28:
        Preconditions.checkNotNull(r6.zza);     // Catch: Throwable -> L37
        Preconditions.checkNotNull(r6.zzb);     // Catch: Throwable -> L37
        boolean r8 = r6.zzb.zzd();     // Catch: RemoteException -> L34 Throwable -> L37
        monitor-exit(r6);     // Catch: Throwable -> L37
        r6.zze();     // Catch: Throwable -> L40
        r6.zza();
        return r8;
    L34:
        e = move-exception;
        Log.i("AdvertisingIdClient", "GMS remote exception ", e);     // Catch: Throwable -> L37
        throw new IOException("Remote exception");     // Catch: Throwable -> L37
    L40:
        th = move-exception;
        r6.zza();
        throw th;
    }

    @ShowFirstParty
    @KeepForSdk
    public static void setShouldSkipGmsCoreVersionCheck(boolean r0) {
    }

    private final Info zzd(int r4) throws IOException {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        monitor-enter(this);
    L36:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == true) goto L28;
        Object r5 = this.zzd;     // Catch: Throwable -> L36
        monitor-enter(r5);     // Catch: Throwable -> L36
        zzb r0 = this.zze;     // Catch: Throwable -> L25
        if (r0 == null) goto L24;
        if (r0.zzb == false) goto L24;
        monitor-exit(r5);     // Catch: Throwable -> L25
        zzb(false);     // Catch: Exception -> L20 Throwable -> L36
    L16:
        if (this.zzc == true) goto L28;
        throw new IOException("AdvertisingIdClient cannot reconnect.");     // Catch: Throwable -> L36
    L20:
        e = move-exception;
        throw new IOException("AdvertisingIdClient cannot reconnect.", e);     // Catch: Throwable -> L36
    L24:
        throw new IOException("AdvertisingIdClient is not connected.");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L28:
        Preconditions.checkNotNull(this.zza);     // Catch: Throwable -> L36
        Preconditions.checkNotNull(this.zzb);     // Catch: Throwable -> L36
        Info r6 = new Info(this.zzb.zzc(), this.zzb.zze(true));     // Catch: RemoteException -> L33 Throwable -> L36
        monitor-exit(this);     // Catch: Throwable -> L36
        zze();
        return r6;
    L33:
        e = move-exception;
        Log.i("AdvertisingIdClient", "GMS remote exception ", e);     // Catch: Throwable -> L36
        throw new IOException("Remote exception");     // Catch: Throwable -> L36
    }

    private final void zze() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        zzb r1 = this.zze;     // Catch: Throwable -> L13
        if (r1 == null) goto L8;
        r1.zza.countDown();     // Catch: Throwable -> L13
        this.zze.join();     // Catch: InterruptedException -> L16 Throwable -> L13
    L8:
        long r2 = this.zzf;     // Catch: Throwable -> L13
        if (r2 <= 0) goto L11;
        this.zze = new zzb(this, r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    protected final void finalize() throws Throwable {
        zza();
        super.finalize();
    }

    @NonNull
    @KeepForSdk
    public Info getInfo() throws IOException {
        return zzd(-1);
    }

    @KeepForSdk
    public void start() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        zzb(true);
    }

    public final void zza() {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)
            monitor-enter(r3)
            android.content.Context r0 = r3.zzg     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L31
            com.google.android.gms.common.BlockingServiceConnection r0 = r3.zza     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto Lf
            goto L31
        Lf:
            boolean r0 = r3.zzc     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L27
            com.google.android.gms.common.stats.ConnectionTracker r0 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()     // Catch: java.lang.Throwable -> L1f
            android.content.Context r1 = r3.zzg     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.common.BlockingServiceConnection r2 = r3.zza     // Catch: java.lang.Throwable -> L1f
            r0.unbindService(r1, r2)     // Catch: java.lang.Throwable -> L1f
            goto L27
        L1f:
            r0 = move-exception
            java.lang.String r1 = "AdvertisingIdClient"
            java.lang.String r2 = "AdvertisingIdClient unbindService failed."
            android.util.Log.i(r1, r2, r0)     // Catch: java.lang.Throwable -> L33
        L27:
            r0 = 0
            r3.zzc = r0     // Catch: java.lang.Throwable -> L33
            r0 = 0
            r3.zzb = r0     // Catch: java.lang.Throwable -> L33
            r3.zza = r0     // Catch: java.lang.Throwable -> L33
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            return
        L31:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            return
        L33:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zza():void");
    }

    @VisibleForTesting
    protected final void zzb(boolean r6) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        monitor-enter(this);
    L39:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L7;
        zza();     // Catch: Throwable -> L39
    L7:
        Context r0 = this.zzg;     // Catch: Throwable -> L39
        r0.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: PackageManager.NameNotFoundException -> L37 Throwable -> L39
        int r1 = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r0, 12451000);     // Catch: Throwable -> L39
        if (r1 != 0) goto L12;
    L16:
        BlockingServiceConnection r2 = new BlockingServiceConnection();     // Catch: Throwable -> L39
        Intent r3 = new Intent("com.google.android.gms.ads.identifier.service.START");     // Catch: Throwable -> L39
        r3.setPackage("com.google.android.gms");     // Catch: Throwable -> L39
        if (ConnectionTracker.getInstance().bindService(r0, r3, r2, 1) == false) goto L33;
        this.zza = r2;     // Catch: Throwable -> L39
        this.zzb = zze.zza(r2.getServiceWithTimeout(10000, TimeUnit.MILLISECONDS));     // Catch: Throwable -> L39
        this.zzc = true;     // Catch: Throwable -> L39
        if (r6 == false) goto L25;
        zze();     // Catch: Throwable -> L39
    L25:
        monitor-exit(this);     // Catch: Throwable -> L39
        return;
    L27:
        th = move-exception;
        throw new IOException(th);     // Catch: Throwable -> L39
    L31:
        throw new IOException("Interrupted exception");     // Catch: Throwable -> L39
    L33:
        throw new IOException("Connection failure");     // Catch: Throwable -> L39
    L34:
        th = move-exception;
        throw new IOException(th);     // Catch: Throwable -> L39
    L12:
        if (r1 == 2) goto L16;
        throw new IOException("Google Play services not available");     // Catch: Throwable -> L39
    L38:
        throw new GooglePlayServicesNotAvailableException(9);     // Catch: Throwable -> L39
    }

    @VisibleForTesting
    final boolean zzc(@Nullable Info r3, boolean r4, float r5, long r6, String r8, @Nullable Throwable r9) {
        if (Math.random() > 0.0d) goto L16;
        HashMap r7 = new HashMap();
        String r10 = "1";
        r7.put("app_context", "1");
        if (r3 != null) goto L7;
    L12:
        if (r9 == null) goto L14;
        r7.put("error", r9.getClass().getName());
    L14:
        r7.put(RemoteMessageConst.Notification.TAG, "AdvertisingIdClient");
        r7.put("time_spent", Long.toString(r6));
        f.h(new zza(this, r7), "\u200bcom.google.android.gms.ads.identifier.AdvertisingIdClient").start();
        return true;
    L7:
        if (true == r3.isLimitAdTrackingEnabled()) goto L9;
        r10 = "0";
    L9:
        r7.put("limit_ad_tracking", r10);
        String r11 = r3.getId();
        if (r11 == null) goto L12;
        r7.put("ad_id_size", Integer.toString(r11.length()));
        goto L12
    L16:
        return false;
    }
}
