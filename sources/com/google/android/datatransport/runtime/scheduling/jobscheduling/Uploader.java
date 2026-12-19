package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class Uploader {
    private final BackendRegistry backendRegistry;
    private final ClientHealthMetricsStore clientHealthMetricsStore;
    private final Clock clock;
    private final Context context;
    private final EventStore eventStore;
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final Clock uptimeClock;
    private final WorkScheduler workScheduler;

    @Inject
    public Uploader(Context r1, BackendRegistry r2, EventStore r3, WorkScheduler r4, Executor r5, SynchronizationGuard r6, @WallTime Clock r7, @Monotonic Clock r8, ClientHealthMetricsStore r9) {
        this.context = r1;
        this.backendRegistry = r2;
        this.eventStore = r3;
        this.workScheduler = r4;
        this.executor = r5;
        this.guard = r6;
        this.clock = r7;
        this.uptimeClock = r8;
        this.clientHealthMetricsStore = r9;
    }

    public static /* synthetic */ void a(Uploader r0, TransportContext r1, int r2, Runnable r3) {
        r0.lambda$upload$1(r1, r2, r3);
    }

    public static /* synthetic */ Boolean b(Uploader r0, TransportContext r1) {
        return r0.lambda$logAndUpdateState$2(r1);
    }

    public static /* synthetic */ Object c(Uploader r0, Map r1) {
        return r0.lambda$logAndUpdateState$7(r1);
    }

    public static /* synthetic */ Iterable d(Uploader r0, TransportContext r1) {
        return r0.lambda$logAndUpdateState$3(r1);
    }

    public static /* synthetic */ Object e(Uploader r0, Iterable r1, TransportContext r2, long r3) {
        return r0.lambda$logAndUpdateState$4(r1, r2, r3);
    }

    public static /* synthetic */ Object f(Uploader r0, TransportContext r1, long r2) {
        return r0.lambda$logAndUpdateState$8(r1, r2);
    }

    public static /* synthetic */ Object g(Uploader r0, Iterable r1) {
        return r0.lambda$logAndUpdateState$5(r1);
    }

    public static /* synthetic */ Object h(Uploader r0, TransportContext r1, int r2) {
        return r0.lambda$upload$0(r1, r2);
    }

    public static /* synthetic */ Object i(Uploader r0) {
        return r0.lambda$logAndUpdateState$6();
    }

    private /* synthetic */ Boolean lambda$logAndUpdateState$2(TransportContext r2) {
        return Boolean.valueOf(this.eventStore.hasPendingEventsFor(r2));
    }

    private /* synthetic */ Iterable lambda$logAndUpdateState$3(TransportContext r2) {
        return this.eventStore.loadBatch(r2);
    }

    private /* synthetic */ Object lambda$logAndUpdateState$4(Iterable r3, TransportContext r4, long r5) {
        this.eventStore.recordFailure(r3);
        this.eventStore.recordNextCallTime(r4, this.clock.getTime() + r5);
        return null;
    }

    private /* synthetic */ Object lambda$logAndUpdateState$5(Iterable r2) {
        this.eventStore.recordSuccess(r2);
        return null;
    }

    private /* synthetic */ Object lambda$logAndUpdateState$6() {
        this.clientHealthMetricsStore.resetClientMetrics();
        return null;
    }

    private /* synthetic */ Object lambda$logAndUpdateState$7(Map r6) {
        Iterator r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry r0 = (Map.Entry) r7.next();
        this.clientHealthMetricsStore.recordLogEventDropped(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) r0.getKey());
        goto L4
    L6:
        return null;
    }

    private /* synthetic */ Object lambda$logAndUpdateState$8(TransportContext r4, long r5) {
        this.eventStore.recordNextCallTime(r4, this.clock.getTime() + r5);
        return null;
    }

    private /* synthetic */ Object lambda$upload$0(TransportContext r2, int r3) {
        this.workScheduler.schedule(r2, r3 + 1);
        return null;
    }

    private /* synthetic */ void lambda$upload$1(final TransportContext r4, final int r5, Runnable r6) {
        SynchronizationGuard r0 = this.guard;     // Catch: Throwable -> L7 SynchronizationException -> L9
        final EventStore r1 = this.eventStore;     // Catch: Throwable -> L7 SynchronizationException -> L9
        Objects.requireNonNull(r1);     // Catch: Throwable -> L7 SynchronizationException -> L9
        r0.runCriticalSection(new f(r1));     // Catch: Throwable -> L7 SynchronizationException -> L9
        if (isNetworkAvailable() == true) goto L5;
        this.guard.runCriticalSection(new g(this, r4, r5));     // Catch: Throwable -> L7 SynchronizationException -> L9
    L16:
    L10:
        r6.run();
        return;
    L5:
        logAndUpdateState(r4, r5);     // Catch: Throwable -> L7 SynchronizationException -> L9
    L7:
        th = move-exception;
        r6.run();
        throw th;
    L9:
        this.workScheduler.schedule(r4, r5 + 1);     // Catch: Throwable -> L7
        goto L10
    }

    @VisibleForTesting
    public EventInternal createMetricsEvent(TransportBackend r5) {
        SynchronizationGuard r0 = this.guard;
        final ClientHealthMetricsStore r1 = this.clientHealthMetricsStore;
        Objects.requireNonNull(r1);
        ClientMetrics r2 = (ClientMetrics) r0.runCriticalSection(new c(r1));
        return r5.decorate(EventInternal.builder().setEventMillis(this.clock.getTime()).setUptimeMillis(this.uptimeClock.getTime()).setTransportName("GDT_CLIENT_METRICS").setEncodedPayload(new EncodedPayload(Encoding.of("proto"), r2.toByteArray())).build());
    }

    boolean isNetworkAvailable() {
        NetworkInfo r0 = ((ConnectivityManager) this.context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isConnected() == false) goto L7;
        return true;
    }

    @RestrictTo
    public BackendResponse logAndUpdateState(final TransportContext r12, int r13) {
        TransportBackend r0 = this.backendRegistry.get(r12.getBackendName());
        long r1 = 0;
        BackendResponse r3 = BackendResponse.ok(0);
    L3:
        final long r8 = r1;
    L5:
        if (((Boolean) this.guard.runCriticalSection(new h(this, r12))).booleanValue() == false) goto L40;
        final Iterable r6 = (Iterable) this.guard.runCriticalSection(new i(this, r12));
        if (r6.iterator().hasNext() == false) goto L8;
        if (r0 != null) goto L12;
        Logging.d("Uploader", "Unknown backend for %s, deleting event batch for it...", r12);
        BackendResponse r2 = BackendResponse.fatalError();
    L11:
        r3 = r2;
        if (r3.getStatus() == BackendResponse.Status.TRANSIENT_ERROR) goto L22;
        this.guard.runCriticalSection(new k(this, r6));
        if (r3.getStatus() == BackendResponse.Status.OK) goto L26;
        if (r3.getStatus() != BackendResponse.Status.INVALID_PAYLOAD) goto L5;
        final HashMap r4 = new HashMap();
        Iterator r5 = r6.iterator();
    L33:
        if (r5.hasNext() == false) goto L39;
        String r7 = ((PersistedEvent) r5.next()).getEvent().getTransportName();
        if (r4.containsKey(r7) == true) goto L37;
        int r9 = 1;
    L38:
        r4.put(r7, r9);
        goto L33
    L37:
        r9 = Integer.valueOf(((Integer) r4.get(r7)).intValue() + 1);
        goto L38
    L39:
        this.guard.runCriticalSection(new m(this, r4));
        goto L5
    L26:
        r1 = Math.max(r8, r3.getNextRequestWaitMillis());
        if (r12.shouldUploadClientHealthMetrics() == false) goto L3;
        this.guard.runCriticalSection(new l(this));
        goto L3
    L22:
        this.guard.runCriticalSection(new j(this, r6, r12, r8));
        this.workScheduler.schedule(r12, r13 + 1, true);
        return r3;
    L12:
        ArrayList r10 = new ArrayList();
        Iterator r11 = r6.iterator();
    L14:
        if (r11.hasNext() == false) goto L17;
        r10.add(((PersistedEvent) r11.next()).getEvent());
        goto L14
    L17:
        if (r12.shouldUploadClientHealthMetrics() == false) goto L19;
        r10.add(createMetricsEvent(r0));
    L19:
        r2 = r0.send(BackendRequest.builder().setEvents(r10).setExtras(r12.getExtras()).build());
        goto L11
    L8:
        return r3;
    L40:
        this.guard.runCriticalSection(new d(this, r12, r8));
        return r3;
    }

    public void upload(final TransportContext r3, final int r4, final Runnable r5) {
        this.executor.execute(new e(this, r3, r4, r5));
    }
}
