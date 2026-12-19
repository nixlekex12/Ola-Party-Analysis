package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultScheduler implements Scheduler {
    private static final Logger LOGGER = null;
    private final BackendRegistry backendRegistry;
    private final EventStore eventStore;
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final WorkScheduler workScheduler;

    static {
        LOGGER = Logger.getLogger(TransportRuntime.class.getName());
    }

    @Inject
    public DefaultScheduler(Executor r1, BackendRegistry r2, WorkScheduler r3, EventStore r4, SynchronizationGuard r5) {
        this.executor = r1;
        this.backendRegistry = r2;
        this.workScheduler = r3;
        this.eventStore = r4;
        this.guard = r5;
    }

    public static /* synthetic */ void a(DefaultScheduler r0, TransportContext r1, TransportScheduleCallback r2, EventInternal r3) {
        r0.lambda$schedule$1(r1, r2, r3);
    }

    public static /* synthetic */ Object b(DefaultScheduler r0, TransportContext r1, EventInternal r2) {
        return r0.lambda$schedule$0(r1, r2);
    }

    private /* synthetic */ Object lambda$schedule$0(TransportContext r2, EventInternal r3) {
        this.eventStore.persist(r2, r3);
        this.workScheduler.schedule(r2, 1);
        return null;
    }

    private /* synthetic */ void lambda$schedule$1(final TransportContext r3, TransportScheduleCallback r4, EventInternal r5) {
        TransportBackend r0 = this.backendRegistry.get(r3.getBackendName());     // Catch: Exception -> L8
        if (r0 != null) goto L6;
        String r6 = String.format("Transport backend '%s' is not registered", new Object[]{r3.getBackendName()});     // Catch: Exception -> L8
        LOGGER.warning(r6);     // Catch: Exception -> L8
        r4.onSchedule(new IllegalArgumentException(r6));     // Catch: Exception -> L8
        return;
    L6:
        final EventInternal r7 = r0.decorate(r5);     // Catch: Exception -> L8
        this.guard.runCriticalSection(new a(this, r3, r7));     // Catch: Exception -> L8
        r4.onSchedule(null);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        LOGGER.warning("Error scheduling event " + e.getMessage());
        r4.onSchedule(e);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    public void schedule(final TransportContext r3, final EventInternal r4, final TransportScheduleCallback r5) {
        this.executor.execute(new b(this, r3, r5, r4));
    }
}
