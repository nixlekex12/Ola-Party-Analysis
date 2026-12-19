package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.huawei.hms.api.HuaweiApiClientImpl;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class BaseGmsClient<T extends IInterface> {

    @NonNull
    @KeepForSdk
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = null;
    private static final Feature[] zze = null;

    @Nullable
    private volatile String zzA;

    @Nullable
    private ConnectionResult zzB;
    private boolean zzC;

    @Nullable
    private volatile zzk zzD;

    @VisibleForTesting
    zzv zza;
    final Handler zzb;

    @NonNull
    @VisibleForTesting
    protected ConnectionProgressReportCallbacks zzc;

    @NonNull
    @VisibleForTesting
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;

    @Nullable
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final GmsClientSupervisor zzn;
    private final GoogleApiAvailabilityLight zzo;
    private final Object zzp;
    private final Object zzq;

    @Nullable
    @GuardedBy
    private IGmsServiceBroker zzr;

    @Nullable
    @GuardedBy
    private IInterface zzs;
    private final ArrayList zzt;

    @Nullable
    @GuardedBy
    private zze zzu;

    @GuardedBy
    private int zzv;

    @Nullable
    private final BaseConnectionCallbacks zzw;

    @Nullable
    private final BaseOnConnectionFailedListener zzx;
    private final int zzy;

    @Nullable
    private final String zzz;

    @KeepForSdk
    public interface BaseConnectionCallbacks {
        @KeepForSdk
        void onConnected(@Nullable Bundle r1);

        @KeepForSdk
        void onConnectionSuspended(int r1);
    }

    @KeepForSdk
    public interface BaseOnConnectionFailedListener {
        @KeepForSdk
        void onConnectionFailed(@NonNull ConnectionResult r1);
    }

    @KeepForSdk
    public interface ConnectionProgressReportCallbacks {
        @KeepForSdk
        void onReportServiceBinding(@NonNull ConnectionResult r1);
    }

    protected class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {
        final /* synthetic */ BaseGmsClient zza;

        @KeepForSdk
        public LegacyClientCallbackAdapter(BaseGmsClient r1) {
            this.zza = r1;
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        public final void onReportServiceBinding(@NonNull ConnectionResult r3) {
            if (r3.isSuccess() == false) goto L7;
            BaseGmsClient r0 = this.zza;
            r0.getRemoteService(null, r0.getScopes());
            return;
        L7:
            if (BaseGmsClient.zzc(this.zza) == null) goto L10;
            BaseGmsClient.zzc(this.zza).onConnectionFailed(r3);
            return;
        }
    }

    @KeepForSdk
    public interface SignOutCallbacks {
        @KeepForSdk
        void onSignOutComplete();
    }

    static {
        zze = new Feature[0];
        GOOGLE_PLUS_REQUIRED_FEATURES = new String[]{"service_esmobile", "service_googleme"};
    }

    @KeepForSdk
    @VisibleForTesting
    protected BaseGmsClient(@NonNull Context r4, @NonNull Handler r5, @NonNull GmsClientSupervisor r6, @NonNull GoogleApiAvailabilityLight r7, int r8, @Nullable BaseConnectionCallbacks r9, @Nullable BaseOnConnectionFailedListener r10) {
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        Preconditions.checkNotNull(r4, "Context must not be null");
        this.zzl = r4;
        Preconditions.checkNotNull(r5, "Handler must not be null");
        this.zzb = r5;
        this.zzm = r5.getLooper();
        Preconditions.checkNotNull(r6, "Supervisor must not be null");
        this.zzn = r6;
        Preconditions.checkNotNull(r7, "API availability must not be null");
        this.zzo = r7;
        this.zzy = r8;
        this.zzw = r9;
        this.zzx = r10;
        this.zzz = null;
    }

    @KeepForSdk
    protected BaseGmsClient(@NonNull Context r10, @NonNull Looper r11, int r12, @Nullable BaseConnectionCallbacks r13, @Nullable BaseOnConnectionFailedListener r14, @Nullable String r15) {
        GmsClientSupervisor r3 = GmsClientSupervisor.getInstance(r10);
        GoogleApiAvailabilityLight r4 = GoogleApiAvailabilityLight.getInstance();
        Preconditions.checkNotNull(r13);
        Preconditions.checkNotNull(r14);
        this(r10, r11, r3, r4, r12, r13, r14, r15);
    }

    @KeepForSdk
    @VisibleForTesting
    protected BaseGmsClient(@NonNull Context r3, @NonNull Looper r4, @NonNull GmsClientSupervisor r5, @NonNull GoogleApiAvailabilityLight r6, int r7, @Nullable BaseConnectionCallbacks r8, @Nullable BaseOnConnectionFailedListener r9, @Nullable String r10) {
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        Preconditions.checkNotNull(r3, "Context must not be null");
        this.zzl = r3;
        Preconditions.checkNotNull(r4, "Looper must not be null");
        this.zzm = r4;
        Preconditions.checkNotNull(r5, "Supervisor must not be null");
        this.zzn = r5;
        Preconditions.checkNotNull(r6, "API availability must not be null");
        this.zzo = r6;
        this.zzb = new zzb(this, r4);
        this.zzy = r7;
        this.zzw = r8;
        this.zzx = r9;
        this.zzz = r10;
    }

    static /* bridge */ /* synthetic */ ConnectionResult zza(BaseGmsClient r0) {
        return r0.zzB;
    }

    static /* bridge */ /* synthetic */ BaseConnectionCallbacks zzb(BaseGmsClient r0) {
        return r0.zzw;
    }

    static /* bridge */ /* synthetic */ BaseOnConnectionFailedListener zzc(BaseGmsClient r0) {
        return r0.zzx;
    }

    static /* bridge */ /* synthetic */ Object zzd(BaseGmsClient r0) {
        return r0.zzq;
    }

    static /* bridge */ /* synthetic */ ArrayList zzf(BaseGmsClient r0) {
        return r0.zzt;
    }

    static /* bridge */ /* synthetic */ void zzg(BaseGmsClient r0, ConnectionResult r1) {
        r0.zzB = r1;
    }

    static /* bridge */ /* synthetic */ void zzh(BaseGmsClient r0, IGmsServiceBroker r1) {
        r0.zzr = r1;
    }

    static /* bridge */ /* synthetic */ void zzi(BaseGmsClient r0, int r1, IInterface r2) {
        r0.zzp(r1, null);
    }

    static /* bridge */ /* synthetic */ void zzj(BaseGmsClient r0, zzk r1) {
        r0.zzD = r1;
        if (r0.usesClientTelemetry() == false) goto L10;
        ConnectionTelemetryConfiguration r2 = r1.zzd;
        RootTelemetryConfigManager r3 = RootTelemetryConfigManager.getInstance();
        if (r2 != null) goto L7;
        RootTelemetryConfiguration r4 = null;
    L8:
        r3.zza(r4);
        return;
    L7:
        r4 = r2.zza();
        goto L8
    }

    static /* bridge */ /* synthetic */ void zzk(BaseGmsClient r2, int r3) {
        Object r4 = r2.zzp;
        monitor-enter(r4);
        int r0 = r2.zzv;     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        if (r0 != 3) goto L9;
        r2.zzC = true;
        int r5 = 5;
    L10:
        Handler r1 = r2.zzb;
        r1.sendMessage(r1.obtainMessage(r5, r2.zzd.get(), 16));
        return;
    L9:
        r5 = 4;
    L12:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ boolean zzm(BaseGmsClient r0) {
        return r0.zzC;
    }

    static /* bridge */ /* synthetic */ boolean zzn(BaseGmsClient r2, int r3, int r4, IInterface r5) {
        Object r0 = r2.zzp;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r2.zzv == r3) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L8:
        r2.zzp(r4, r5);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    }

    static /* bridge */ /* synthetic */ boolean zzo(BaseGmsClient r2) {
        if (r2.zzC == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(r2.getServiceDescriptor()) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(r2.getLocalStartServiceAction()) == true) goto L19;
        Class.forName(r2.getServiceDescriptor());     // Catch: ClassNotFoundException -> L14
        return true;
    L20:
        return false;
    L19:
        return false;
    }

    private final void zzp(int r13, @Nullable IInterface r14) {
        boolean r1 = false;
        if (r13 == 4) goto L5;
        boolean r3 = false;
    L6:
        if (r14 != null) goto L8;
        boolean r4 = false;
    L9:
        if (r3 != r4) goto L11;
        r1 = true;
    L11:
        Preconditions.checkArgument(r1);
        Object r2 = this.zzp;
        monitor-enter(r2);
        this.zzv = r13;     // Catch: Throwable -> L47
        this.zzs = r14;     // Catch: Throwable -> L47
        if (r13 != 1) goto L16;
        zze r8 = this.zzu;     // Catch: Throwable -> L47
        if (r8 == null) goto L45;
        GmsClientSupervisor r5 = this.zzn;     // Catch: Throwable -> L47
        String r6 = this.zza.zzb();     // Catch: Throwable -> L47
        Preconditions.checkNotNull(r6);     // Catch: Throwable -> L47
        r5.zzb(r6, this.zza.zza(), 4225, r8, zze(), this.zza.zzc());     // Catch: Throwable -> L47
        this.zzu = null;     // Catch: Throwable -> L47
    L45:
        monitor-exit(r2);     // Catch: Throwable -> L47
        return;
    L16:
        if (r13 == 2) goto L21;
        if (r13 == 3) goto L21;
        if (r13 != 4) goto L45;
        Preconditions.checkNotNull(r14);     // Catch: Throwable -> L47
        onConnectedLocked(r14);     // Catch: Throwable -> L47
    L21:
        zze r9 = this.zzu;     // Catch: Throwable -> L47
        if (r9 == null) goto L26;
        zzv r15 = this.zza;     // Catch: Throwable -> L47
        if (r15 == null) goto L26;
        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + r15.zzb() + " on " + r15.zza());     // Catch: Throwable -> L47
        GmsClientSupervisor r7 = this.zzn;     // Catch: Throwable -> L47
        String r10 = this.zza.zzb();     // Catch: Throwable -> L47
        Preconditions.checkNotNull(r10);     // Catch: Throwable -> L47
        r7.zzb(r10, this.zza.zza(), 4225, r9, zze(), this.zza.zzc());     // Catch: Throwable -> L47
        this.zzd.incrementAndGet();     // Catch: Throwable -> L47
    L26:
        zze r16 = new zze(this, this.zzd.get());     // Catch: Throwable -> L47
        this.zzu = r16;     // Catch: Throwable -> L47
        if (this.zzv == 3) goto L29;
    L31:
        zzv r17 = new zzv(getStartServicePackage(), getStartServiceAction(), false, 4225, getUseDynamicLookup());     // Catch: Throwable -> L47
    L32:
        this.zza = r17;     // Catch: Throwable -> L47
        if (r17.zzc() == true) goto L35;
    L39:
        GmsClientSupervisor r18 = this.zzn;     // Catch: Throwable -> L47
        String r0 = this.zza.zzb();     // Catch: Throwable -> L47
        Preconditions.checkNotNull(r0);     // Catch: Throwable -> L47
        String r11 = this.zza.zza();     // Catch: Throwable -> L47
        String r12 = zze();     // Catch: Throwable -> L47
        boolean r19 = this.zza.zzc();     // Catch: Throwable -> L47
        if (r18.zzc(new zzo(r0, r11, 4225, r19), r16, r12, getBindServiceExecutor()) == true) goto L45;
        Log.w("GmsClient", "unable to connect to service: " + this.zza.zzb() + " on " + this.zza.zza());     // Catch: Throwable -> L47
        zzl(16, null, this.zzd.get());     // Catch: Throwable -> L47
        goto L45
    L35:
        if (getMinApkVersion() >= 17895000) goto L39;
        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.zzb())));     // Catch: Throwable -> L47
    L29:
        if (getLocalStartServiceAction() == null) goto L31;
        r17 = new zzv(getContext().getPackageName(), getLocalStartServiceAction(), true, 4225, false);     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        throw th;
    L8:
        r4 = true;
        goto L9
    L5:
        r3 = true;
        goto L6
    }

    @KeepForSdk
    public void checkAvailabilityAndConnect() {
        int r0 = this.zzo.isGooglePlayServicesAvailable(this.zzl, getMinApkVersion());
        if (r0 == 0) goto L6;
        zzp(1, null);
        triggerNotAvailable(new LegacyClientCallbackAdapter(this), r0, null);
        return;
    L6:
        connect(new LegacyClientCallbackAdapter(this));
    }

    @KeepForSdk
    protected final void checkConnected() {
        if (isConnected() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    @KeepForSdk
    public void connect(@NonNull ConnectionProgressReportCallbacks r2) {
        Preconditions.checkNotNull(r2, "Connection progress callbacks cannot be null.");
        this.zzc = r2;
        zzp(2, null);
    }

    @Nullable
    @KeepForSdk
    protected abstract T createServiceInterface(@NonNull IBinder r1);

    @KeepForSdk
    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList r0 = this.zzt;
        monitor-enter(r0);
        int r1 = this.zzt.size();     // Catch: Throwable -> L19
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        ((zzc) this.zzt.get(r2)).zzf();     // Catch: Throwable -> L19
        r2 = r2 + 1;     // Catch: Throwable -> L19
        goto L5
    L7:
        this.zzt.clear();     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        Object r3 = this.zzq;
        monitor-enter(r3);
        this.zzr = null;     // Catch: Throwable -> L16
        monitor-exit(r3);     // Catch: Throwable -> L16
        zzp(1, null);
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public void disconnect(@NonNull String r1) {
        this.zzk = r1;
        disconnect();
    }

    @KeepForSdk
    public void dump(@NonNull String r10, @NonNull FileDescriptor r11, @NonNull PrintWriter r12, @NonNull String[] r13) {
        Object r14 = this.zzp;
        monitor-enter(r14);
        int r15 = this.zzv;     // Catch: Throwable -> L53
        IInterface r0 = this.zzs;     // Catch: Throwable -> L53
        monitor-exit(r14);     // Catch: Throwable -> L53
        Object r1 = this.zzq;
        monitor-enter(r1);
        IGmsServiceBroker r16 = this.zzr;     // Catch: Throwable -> L50
        monitor-exit(r1);     // Catch: Throwable -> L50
        r12.append(r10).append("mConnectState=");
        if (r15 == 1) goto L23;
        if (r15 == 2) goto L22;
        if (r15 != 3) goto L15;
        String r17 = "LOCAL_CONNECTING";
    L24:
        r12.print(r17);
        r12.append(" mService=");
        if (r0 != null) goto L27;
        r12.append("null");
    L28:
        r12.append(" mServiceBroker=");
        if (r16 != null) goto L31;
        r12.println("null");
    L32:
        SimpleDateFormat r18 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh <= 0) goto L36;
        PrintWriter r19 = r12.append(r10).append("lastConnectedTime=");
        long r4 = this.zzh;
        r19.println(r4 + " " + r18.format(new Date(r4)));
    L36:
        if (this.zzg <= 0) goto L47;
        r12.append(r10).append("lastSuspendedCause=");
        int r110 = this.zzf;
        if (r110 == 1) goto L44;
        if (r110 == 2) goto L43;
        if (r110 == 3) goto L42;
        String r111 = String.valueOf(r110);
    L45:
        r12.append(r111);
        PrintWriter r112 = r12.append(" lastSuspendedTime=");
        long r2 = this.zzg;
        r112.println(r2 + " " + r18.format(new Date(r2)));
        goto L47
    L42:
        r111 = "CAUSE_DEAD_OBJECT_EXCEPTION";
        goto L45
    L43:
        r111 = "CAUSE_NETWORK_LOST";
        goto L45
    L44:
        r111 = "CAUSE_SERVICE_DISCONNECTED";
    L47:
        if (this.zzj <= 0) goto L60;
        r12.append(r10).append("lastFailedStatus=").append(CommonStatusCodes.getStatusCodeString(this.zzi));
        PrintWriter r113 = r12.append(" lastFailedTime=");
        long r114 = this.zzj;
        r113.println(r114 + " " + r18.format(new Date(r114)));
        return;
    L60:
        return;
    L31:
        r12.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(r16.asBinder())));
        goto L32
    L27:
        r12.append(getServiceDescriptor()).append("@").append(Integer.toHexString(System.identityHashCode(r0.asBinder())));
        goto L28
    L15:
        if (r15 != 4) goto L17;
        r17 = "CONNECTED";
        goto L24
    L17:
        if (r15 == 5) goto L19;
        r17 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L24
    L19:
        r17 = "DISCONNECTING";
        goto L24
    L22:
        r17 = "REMOTE_CONNECTING";
        goto L24
    L23:
        r17 = "DISCONNECTED";
    L50:
        th = move-exception;
        throw th;
    L53:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    protected boolean enableLocalFallback() {
        return false;
    }

    @Nullable
    @KeepForSdk
    public Account getAccount() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public Feature[] getApiFeatures() {
        return zze;
    }

    @Nullable
    @KeepForSdk
    public final Feature[] getAvailableFeatures() {
        zzk r0 = this.zzD;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.zzb;
    }

    @Nullable
    @KeepForSdk
    protected Executor getBindServiceExecutor() {
        return null;
    }

    @Nullable
    @KeepForSdk
    public Bundle getConnectionHint() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public final Context getContext() {
        return this.zzl;
    }

    @NonNull
    @KeepForSdk
    public String getEndpointPackageName() {
        if (isConnected() == false) goto L9;
        zzv r0 = this.zza;
        if (r0 == null) goto L9;
        return r0.zza();
    L9:
        throw new RuntimeException("Failed to connect when checking package");
    }

    @KeepForSdk
    public int getGCoreServiceId() {
        return this.zzy;
    }

    @NonNull
    @KeepForSdk
    protected Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    @Nullable
    @KeepForSdk
    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    @Nullable
    @KeepForSdk
    protected String getLocalStartServiceAction() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public final Looper getLooper() {
        return this.zzm;
    }

    @KeepForSdk
    public int getMinApkVersion() {
        return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    @KeepForSdk
    @WorkerThread
    public void getRemoteService(@Nullable IAccountAccessor r22, @NonNull Set<Scope> r23) {
        Bundle r2 = getGetServiceRequestExtraArgs();
        String r14 = this.zzA;
        int r6 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Scope[] r9 = GetServiceRequest.zza;
        Bundle r10 = new Bundle();
        int r5 = this.zzy;
        Feature[] r13 = GetServiceRequest.zzb;
        GetServiceRequest r15 = new GetServiceRequest(6, r5, r6, null, null, r9, r10, null, r13, r13, true, 0, false, r14);
        r15.zzf = this.zzl.getPackageName();
        r15.zzi = r2;
        if (r23 == null) goto L6;
        r15.zzh = (Scope[]) r23.toArray(new Scope[0]);
    L6:
        if (requiresSignIn() == false) goto L14;
        Account r0 = getAccount();
        if (r0 != null) goto L10;
        r0 = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
    L10:
        r15.zzj = r0;
        if (r22 == null) goto L16;
        r15.zzg = r22.asBinder();
    L16:
        r15.zzk = zze;
        r15.zzl = getApiFeatures();
        if (usesClientTelemetry() == false) goto L42;
        r15.zzo = true;
    L42:
        Object r3 = this.zzq;     // Catch: RuntimeException -> L30 RemoteException -> L32 SecurityException -> L35 DeadObjectException -> L37
        monitor-enter(r3);     // Catch: RuntimeException -> L30 RemoteException -> L32 SecurityException -> L35 DeadObjectException -> L37
        IGmsServiceBroker r1 = this.zzr;     // Catch: Throwable -> L27
        if (r1 == null) goto L24;
        r1.getService(new zzd(this, this.zzd.get()), r15);     // Catch: Throwable -> L27
    L25:
        monitor-exit(r3);     // Catch: Throwable -> L27
        return;
    L24:
        Log.w("GmsClient", "mServiceBroker is null, client disconnected");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L30 RemoteException -> L32 SecurityException -> L35 DeadObjectException -> L37
    L37:
        e = move-exception;
        Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
        triggerConnectionSuspended(3);
        return;
    L32:
        e = e;
    L33:
        Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
        onPostInitHandler(8, null, null, this.zzd.get());
        return;
    L35:
        e = move-exception;
        throw e;
    L30:
        e = e;
        goto L33
    L14:
        if (requiresAccount() == false) goto L16;
        r15.zzj = getAccount();
        goto L16
    }

    @NonNull
    @KeepForSdk
    protected Set<Scope> getScopes() {
        return Collections.emptySet();
    }

    @NonNull
    @KeepForSdk
    public final T getService() throws DeadObjectException {
        Object r0 = this.zzp;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv == 5) goto L10;
        checkConnected();     // Catch: Throwable -> L11
        T r1 = (T) this.zzs;
        Preconditions.checkNotNull(r1, "Client is connected but service is null");     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L10:
        throw new DeadObjectException();     // Catch: Throwable -> L11
    }

    @Nullable
    @KeepForSdk
    public IBinder getServiceBrokerBinder() {
        Object r0 = this.zzq;
        monitor-enter(r0);
        IGmsServiceBroker r1 = this.zzr;     // Catch: Throwable -> L12
        if (r1 != null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L9:
        IBinder r2 = r1.asBinder();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L12:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    protected abstract String getServiceDescriptor();

    @NonNull
    @KeepForSdk
    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @NonNull
    @KeepForSdk
    protected abstract String getStartServiceAction();

    @NonNull
    @KeepForSdk
    protected String getStartServicePackage() {
        return "com.google.android.gms";
    }

    @Nullable
    @KeepForSdk
    public ConnectionTelemetryConfiguration getTelemetryConfiguration() {
        zzk r0 = this.zzD;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.zzd;
    }

    @KeepForSdk
    protected boolean getUseDynamicLookup() {
        if (getMinApkVersion() < 211700000) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public boolean hasConnectionInfo() {
        if (this.zzD == null) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public boolean isConnected() {
        Object r0 = this.zzp;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv != 4) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @KeepForSdk
    public boolean isConnecting() {
        Object r0 = this.zzp;
        monitor-enter(r0);
        int r1 = this.zzv;     // Catch: Throwable -> L12
        boolean r3 = true;
        if (r1 != 2) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r3;
    L7:
        if (r1 == 3) goto L10;
        r3 = false;
    L12:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectedLocked(@NonNull T r3) {
        this.zzh = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectionFailed(@NonNull ConnectionResult r3) {
        this.zzi = r3.getErrorCode();
        this.zzj = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectionSuspended(int r3) {
        this.zzf = r3;
        this.zzg = System.currentTimeMillis();
    }

    @KeepForSdk
    protected void onPostInitHandler(int r2, @Nullable IBinder r3, @Nullable Bundle r4, int r5) {
        zzf r0 = new zzf(this, r2, r3, r4);
        Message r6 = this.zzb.obtainMessage(1, r5, -1, r0);
        this.zzb.sendMessage(r6);
    }

    @KeepForSdk
    public void onUserSignOut(@NonNull SignOutCallbacks r1) {
        r1.onSignOutComplete();
    }

    @KeepForSdk
    public boolean providesSignIn() {
        return false;
    }

    @KeepForSdk
    public boolean requiresAccount() {
        return false;
    }

    @KeepForSdk
    public boolean requiresGooglePlayServices() {
        return true;
    }

    @KeepForSdk
    public boolean requiresSignIn() {
        return false;
    }

    @KeepForSdk
    public void setAttributionTag(@NonNull String r1) {
        this.zzA = r1;
    }

    @KeepForSdk
    public void triggerConnectionSuspended(int r4) {
        int r0 = this.zzd.get();
        Message r5 = this.zzb.obtainMessage(6, r0, r4);
        this.zzb.sendMessage(r5);
    }

    @KeepForSdk
    @VisibleForTesting
    protected void triggerNotAvailable(@NonNull ConnectionProgressReportCallbacks r3, int r4, @Nullable PendingIntent r5) {
        Preconditions.checkNotNull(r3, "Connection progress callbacks cannot be null.");
        this.zzc = r3;
        int r6 = this.zzd.get();
        Message r7 = this.zzb.obtainMessage(3, r6, r4, r5);
        this.zzb.sendMessage(r7);
    }

    @KeepForSdk
    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    protected final String zze() {
        String r0 = this.zzz;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.zzl.getClass().getName();
    }

    protected final void zzl(int r3, @Nullable Bundle r4, int r5) {
        zzg r6 = new zzg(this, r3, null);
        Message r7 = this.zzb.obtainMessage(7, r5, -1, r6);
        this.zzb.sendMessage(r7);
    }
}
