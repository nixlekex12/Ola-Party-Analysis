package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class WorkInitializer {
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final WorkScheduler scheduler;
    private final EventStore store;

    @Inject
    WorkInitializer(Executor r1, EventStore r2, WorkScheduler r3, SynchronizationGuard r4) {
        this.executor = r1;
        this.store = r2;
        this.scheduler = r3;
        this.guard = r4;
    }

    public static /* synthetic */ Object a(WorkInitializer r0) {
        return r0.lambda$ensureContextsScheduled$0();
    }

    public static /* synthetic */ void b(WorkInitializer r0) {
        r0.lambda$ensureContextsScheduled$1();
    }

    private /* synthetic */ Object lambda$ensureContextsScheduled$0() {
        Iterator<TransportContext> r0 = this.store.loadActiveContexts().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        TransportContext r1 = r0.next();
        this.scheduler.schedule(r1, 1);
        goto L4
    L6:
        return null;
    }

    private /* synthetic */ void lambda$ensureContextsScheduled$1() {
        this.guard.runCriticalSection(new n(this));
    }

    public void ensureContextsScheduled() {
        this.executor.execute(new o(this));
    }
}
