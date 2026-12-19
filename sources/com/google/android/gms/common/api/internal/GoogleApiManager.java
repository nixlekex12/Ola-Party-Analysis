package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.b;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class GoogleApiManager implements Handler.Callback {

    @NonNull
    public static final Status zaa = null;
    private static final Status zab = null;
    private static final Object zac = null;

    @Nullable
    @GuardedBy
    private static GoogleApiManager zad;
    private long zae;
    private boolean zaf;

    @Nullable
    private TelemetryData zag;

    @Nullable
    private TelemetryLoggingClient zah;
    private final Context zai;
    private final GoogleApiAvailability zaj;
    private final com.google.android.gms.common.internal.zal zak;
    private final AtomicInteger zal;
    private final AtomicInteger zam;
    private final Map zan;

    @Nullable
    @GuardedBy
    private zaae zao;

    @GuardedBy
    private final Set zap;
    private final Set zaq;

    @NotOnlyInitialized
    private final Handler zar;
    private volatile boolean zas;

    static {
        zaa = new Status(4, "Sign-out occurred while this API call was in progress.");
        zab = new Status(4, "The user must be signed in to make this API call.");
        zac = new Object();
    }

    @KeepForSdk
    private GoogleApiManager(Context r6, Looper r7, GoogleApiAvailability r8) {
        this.zae = 10000;
        this.zal = new AtomicInteger(1);
        this.zam = new AtomicInteger(0);
        this.zan = new ConcurrentHashMap(5, 0.75f, 1);
        this.zao = null;
        this.zap = new b();
        this.zaq = new b();
        this.zas = true;
        this.zai = r6;
        com.google.android.gms.internal.base.zau r0 = new com.google.android.gms.internal.base.zau(r7, this);
        this.zar = r0;
        this.zaj = r8;
        this.zak = new com.google.android.gms.common.internal.zal(r8);
        if (DeviceProperties.isAuto(r6) == false) goto L5;
        this.zas = false;
    L5:
        r0.sendMessage(r0.obtainMessage(6));
    }

    @KeepForSdk
    public static void reportSignOut() {
        Object r0 = zac;
        monitor-enter(r0);
        GoogleApiManager r1 = zad;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.zam.incrementAndGet();     // Catch: Throwable -> L9
        Handler r2 = r1.zar;     // Catch: Throwable -> L9
        r2.sendMessageAtFrontOfQueue(r2.obtainMessage(10));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ boolean zaC(GoogleApiManager r0) {
        return r0.zas;
    }

    private static Status zaF(ApiKey r4, ConnectionResult r5) {
        return new Status(r5, "API: " + r4.zaa() + " is not available on this device. Connection failed with: " + String.valueOf(r5));
    }

    @ResultIgnorabilityUnspecified
    @WorkerThread
    private final zabq zaG(GoogleApi r3) {
        ApiKey r0 = r3.getApiKey();
        zabq r1 = (zabq) this.zan.get(r0);
        if (r1 != null) goto L6;
        r1 = new zabq(this, r3);
        this.zan.put(r0, r1);
    L6:
        if (r1.zaz() == false) goto L8;
        this.zaq.add(r0);
    L8:
        r1.zao();
        return r1;
    }

    @WorkerThread
    private final TelemetryLoggingClient zaH() {
        if (this.zah != null) goto L6;
        this.zah = TelemetryLogging.getClient(this.zai);
    L6:
        return this.zah;
    }

    @WorkerThread
    private final void zaI() {
        TelemetryData r0 = this.zag;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.zaa() <= 0) goto L7;
    L8:
        zaH().log(r0);
    L9:
        this.zag = null;
        return;
    L7:
        if (zaD() == false) goto L9;
        goto L8
    }

    private final void zaJ(TaskCompletionSource r2, int r3, GoogleApi r4) {
        if (r3 == 0) goto L7;
        zacd r5 = zacd.zaa(this, r3, r4.getApiKey());
        if (r5 == null) goto L8;
        Task r6 = r2.getTask();
        final Handler r7 = this.zar;
        r7.getClass();
        r6.addOnCompleteListener(new zabk(r7), r5);
        return;
    L8:
        return;
    }

    static /* bridge */ /* synthetic */ long zab(GoogleApiManager r2) {
        return r2.zae;
    }

    static /* bridge */ /* synthetic */ Context zac(GoogleApiManager r0) {
        return r0.zai;
    }

    static /* bridge */ /* synthetic */ Handler zad(GoogleApiManager r0) {
        return r0.zar;
    }

    static /* bridge */ /* synthetic */ GoogleApiAvailability zae(GoogleApiManager r0) {
        return r0.zaj;
    }

    static /* bridge */ /* synthetic */ Status zaf() {
        return zab;
    }

    static /* bridge */ /* synthetic */ Status zag(ApiKey r0, ConnectionResult r1) {
        return zaF(r0, r1);
    }

    static /* bridge */ /* synthetic */ zaae zah(GoogleApiManager r0) {
        return r0.zao;
    }

    @NonNull
    public static GoogleApiManager zaj() {
        Object r0 = zac;
        monitor-enter(r0);
        Preconditions.checkNotNull(zad, "Must guarantee manager is non-null before using getInstance");     // Catch: Throwable -> L7
        GoogleApiManager r1 = zad;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static GoogleApiManager zak(@NonNull Context r4) {
        Object r0 = zac;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zad != null) goto L7;
        Looper r1 = GmsClientSupervisor.getOrStartHandlerThread().getLooper();     // Catch: Throwable -> L10
        zad = new GoogleApiManager(r4.getApplicationContext(), r1, GoogleApiAvailability.getInstance());     // Catch: Throwable -> L10
    L7:
        GoogleApiManager r5 = zad;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r5;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.common.internal.zal zal(GoogleApiManager r0) {
        return r0.zak;
    }

    static /* bridge */ /* synthetic */ Object zaq() {
        return zac;
    }

    static /* bridge */ /* synthetic */ Map zar(GoogleApiManager r0) {
        return r0.zan;
    }

    static /* bridge */ /* synthetic */ Set zas(GoogleApiManager r0) {
        return r0.zap;
    }

    static /* bridge */ /* synthetic */ void zat(GoogleApiManager r0, boolean r1) {
        r0.zaf = true;
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public final boolean handleMessage(@NonNull Message r10) {
        int r0 = r10.what;
        long r2 = 300000;
        zabq r6 = null;
        switch(r0) {
            case 1: goto L96;
            case 2: goto L82;
            case 3: goto L78;
            case 4: goto L69;
            case 5: goto L57;
            case 6: goto L53;
            case 7: goto L51;
            case 8: goto L69;
            case 9: goto L49;
            case 10: goto L41;
            case 11: goto L39;
            case 12: goto L36;
            case 13: goto L69;
            case 14: goto L30;
            case 15: goto L27;
            case 16: goto L24;
            case 17: goto L23;
            case 18: goto L7;
            case 19: goto L6;
            default: goto L4;
        };
    L4:
        Log.w("GoogleApiManager", "Unknown message id: " + r0);
        return false;
    L6:
        this.zaf = false;
    L103:
        return true;
    L7:
        zace r11 = (zace) r10.obj;
        if (r11.zac != 0) goto L10;
        zaH().log(new TelemetryData(r11.zab, Arrays.asList(new MethodInvocation[]{r11.zaa})));
        goto L103
    L10:
        TelemetryData r1 = this.zag;
        if (r1 == null) goto L21;
        List r3 = r1.zab();
        if (r1.zaa() != r11.zab) goto L19;
        if (r3 != null) goto L16;
    L18:
        this.zag.zac(r11.zaa);
        goto L21
    L16:
        if (r3.size() < r11.zad) goto L18;
    L19:
        this.zar.removeMessages(17);
        zaI();
    L21:
        if (this.zag != null) goto L103;
        ArrayList r4 = new ArrayList();
        r4.add(r11.zaa);
        this.zag = new TelemetryData(r11.zab, r4);
        Handler r5 = this.zar;
        r5.sendMessageDelayed(r5.obtainMessage(17), r11.zac);
        goto L103
    L23:
        zaI();
        goto L103
    L24:
        zabs r12 = (zabs) r10.obj;
        if (this.zan.containsKey(zabs.zab(r12)) == false) goto L103;
        zabq.zam((zabq) this.zan.get(zabs.zab(r12)), r12);
        goto L103
    L27:
        zabs r13 = (zabs) r10.obj;
        if (this.zan.containsKey(zabs.zab(r13)) == false) goto L103;
        zabq.zal((zabq) this.zan.get(zabs.zab(r13)), r13);
        goto L103
    L30:
        zaaf r14 = (zaaf) r10.obj;
        ApiKey r7 = r14.zaa();
        if (this.zan.containsKey(r7) == true) goto L33;
        TaskCompletionSource r15 = r14.zab();
        Boolean r8 = Boolean.FALSE;
    L34:
        r15.setResult(r8);
        goto L103
    L33:
        boolean r9 = zabq.zax((zabq) this.zan.get(r7), false);
        r15 = r14.zab();
        r8 = Boolean.valueOf(r9);
        goto L34
    L41:
        Iterator r16 = this.zaq.iterator();
    L43:
        if (r16.hasNext() == false) goto L47;
        zabq r17 = (zabq) this.zan.remove((ApiKey) r16.next());
        if (r17 == null) goto L43;
        r17.zav();
        goto L43
    L47:
        this.zaq.clear();
        goto L103
    L51:
        zaG((GoogleApi) r10.obj);
        goto L103
    L57:
        int r18 = r10.arg1;
        ConnectionResult r19 = (ConnectionResult) r10.obj;
        Iterator r20 = this.zan.values().iterator();
    L59:
        if (r20.hasNext() == false) goto L63;
        zabq r21 = (zabq) r20.next();
        if (r21.zab() != r18) goto L59;
        r6 = r21;
    L63:
        if (r6 != null) goto L65;
        Log.wtf("GoogleApiManager", "Could not find API instance " + r18 + " while trying to fail enqueued calls.", new Exception());
        goto L103
    L65:
        if (r19.getErrorCode() != 13) goto L67;
        zabq.zai(r6, new Status(17, "Error resolution was canceled by the user, original error message: " + this.zaj.getErrorString(r19.getErrorCode()) + ": " + r19.getErrorMessage()));
        goto L103
    L67:
        zabq.zai(r6, zaF(zabq.zag(r6), r19));
        goto L103
    L69:
        zach r110 = (zach) r10.obj;
        zabq r22 = (zabq) this.zan.get(r110.zac.getApiKey());
        if (r22 != null) goto L73;
        r22 = zaG(r110.zac);
    L73:
        if (r22.zaz() == true) goto L75;
    L77:
        r22.zap(r110.zaa);
        goto L103
    L75:
        if (this.zam.get() == r110.zab) goto L77;
        r110.zaa.zad(zaa);
        r22.zav();
        goto L103
    L78:
        Iterator r111 = this.zan.values().iterator();
    L80:
        if (r111.hasNext() == false) goto L103;
        zabq r23 = (zabq) r111.next();
        r23.zan();
        r23.zao();
        goto L80
    L82:
        zal r112 = (zal) r10.obj;
        Iterator r24 = r112.zab().iterator();
    L84:
        if (r24.hasNext() == false) goto L103;
        ApiKey r25 = (ApiKey) r24.next();
        zabq r26 = (zabq) this.zan.get(r25);
        if (r26 == null) goto L87;
        if (r26.zay() == true) goto L90;
        ConnectionResult r27 = r26.zad();
        if (r27 != null) goto L93;
        r26.zat(r112);
        r26.zao();
        goto L84
    L93:
        r112.zac(r25, r27, null);
        goto L84
    L90:
        r112.zac(r25, ConnectionResult.RESULT_SUCCESS, r26.zaf().getEndpointPackageName());
        goto L84
    L87:
        r112.zac(r25, new ConnectionResult(13), null);
        goto L103
    L36:
        if (this.zan.containsKey(r10.obj) == false) goto L103;
        ((zabq) this.zan.get(r10.obj)).zaA();
        goto L103
    L39:
        if (this.zan.containsKey(r10.obj) == false) goto L103;
        ((zabq) this.zan.get(r10.obj)).zaw();
        goto L103
    L49:
        if (this.zan.containsKey(r10.obj) == false) goto L103;
        ((zabq) this.zan.get(r10.obj)).zau();
        goto L103
    L53:
        if ((this.zai.getApplicationContext() instanceof Application) == false) goto L103;
        BackgroundDetector.initialize((Application) this.zai.getApplicationContext());
        BackgroundDetector.getInstance().addListener(new zabl(this));
        if (BackgroundDetector.getInstance().readCurrentStateIfPossible(true) == true) goto L103;
        this.zae = 300000;
        goto L103
    L96:
        if (true != ((Boolean) r10.obj).booleanValue()) goto L99;
        r2 = 10000;
    L99:
        this.zae = r2;
        this.zar.removeMessages(12);
        Iterator r113 = this.zan.keySet().iterator();
    L101:
        if (r113.hasNext() == false) goto L103;
        ApiKey r28 = (ApiKey) r113.next();
        Handler r29 = this.zar;
        r29.sendMessageDelayed(r29.obtainMessage(12, r28), this.zae);
        goto L101
    }

    public final void zaA(@NonNull zaae r3) {
        Object r0 = zac;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zao == r3) goto L7;
        this.zao = r3;     // Catch: Throwable -> L10
        this.zap.clear();     // Catch: Throwable -> L10
    L7:
        this.zap.addAll(r3.zaa());     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    final void zaB(@NonNull zaae r3) {
        Object r0 = zac;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zao != r3) goto L7;
        this.zao = null;     // Catch: Throwable -> L9
        this.zap.clear();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @WorkerThread
    final boolean zaD() {
        if (this.zaf == false) goto L5;
        return false;
    L5:
        RootTelemetryConfiguration r0 = RootTelemetryConfigManager.getInstance().getConfig();
        if (r0 != null) goto L8;
    L11:
        int r1 = this.zak.zaa(this.zai, 203400000);
        if (r1 == (-1)) goto L16;
        if (r1 == 0) goto L18;
        return false;
    L18:
        return true;
    L16:
        return true;
    L8:
        if (r0.getMethodInvocationTelemetryEnabled() == true) goto L11;
        return false;
    }

    @ResultIgnorabilityUnspecified
    final boolean zaE(ConnectionResult r3, int r4) {
        return this.zaj.zah(this.zai, r3, r4);
    }

    public final int zaa() {
        return this.zal.getAndIncrement();
    }

    @Nullable
    final zabq zai(ApiKey r2) {
        return (zabq) this.zan.get(r2);
    }

    @NonNull
    public final Task zam(@NonNull Iterable r3) {
        zal r0 = new zal(r3);
        Handler r4 = this.zar;
        r4.sendMessage(r4.obtainMessage(2, r0));
        return r0.zaa();
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public final Task zan(@NonNull GoogleApi r3) {
        zaaf r0 = new zaaf(r3.getApiKey());
        Handler r4 = this.zar;
        r4.sendMessage(r4.obtainMessage(14, r0));
        return r0.zab().getTask();
    }

    @NonNull
    public final Task zao(@NonNull GoogleApi r4, @NonNull RegisterListenerMethod r5, @NonNull UnregisterListenerMethod r6, @NonNull Runnable r7) {
        TaskCompletionSource r0 = new TaskCompletionSource();
        zaJ(r0, r5.zaa(), r4);
        zaf r1 = new zaf(new zaci(r5, r6, r7), r0);
        Handler r8 = this.zar;
        r8.sendMessage(r8.obtainMessage(8, new zach(r1, this.zam.get(), r4)));
        return r0.getTask();
    }

    @NonNull
    public final Task zap(@NonNull GoogleApi r4, @NonNull ListenerHolder.ListenerKey r5, int r6) {
        TaskCompletionSource r0 = new TaskCompletionSource();
        zaJ(r0, r6, r4);
        zah r7 = new zah(r5, r0);
        Handler r8 = this.zar;
        r8.sendMessage(r8.obtainMessage(13, new zach(r7, this.zam.get(), r4)));
        return r0.getTask();
    }

    public final void zau(@NonNull GoogleApi r3, int r4, @NonNull BaseImplementation.ApiMethodImpl r5) {
        zae r0 = new zae(r4, r5);
        Handler r6 = this.zar;
        r6.sendMessage(r6.obtainMessage(4, new zach(r0, this.zam.get(), r3)));
    }

    public final void zav(@NonNull GoogleApi r2, int r3, @NonNull TaskApiCall r4, @NonNull TaskCompletionSource r5, @NonNull StatusExceptionMapper r6) {
        zaJ(r5, r4.zaa(), r2);
        zag r0 = new zag(r3, r4, r5, r6);
        Handler r7 = this.zar;
        r7.sendMessage(r7.obtainMessage(4, new zach(r0, this.zam.get(), r2)));
    }

    final void zaw(MethodInvocation r9, int r10, long r11, int r13) {
        Handler r0 = this.zar;
        r0.sendMessage(r0.obtainMessage(18, new zace(r9, r10, r11, r13)));
    }

    public final void zax(@NonNull ConnectionResult r4, int r5) {
        if (zaE(r4, r5) == true) goto L6;
        Handler r0 = this.zar;
        r0.sendMessage(r0.obtainMessage(5, r5, 0, r4));
        return;
    }

    public final void zay() {
        Handler r0 = this.zar;
        r0.sendMessage(r0.obtainMessage(3));
    }

    public final void zaz(@NonNull GoogleApi r3) {
        Handler r0 = this.zar;
        r0.sendMessage(r0.obtainMessage(7, r3));
    }
}
