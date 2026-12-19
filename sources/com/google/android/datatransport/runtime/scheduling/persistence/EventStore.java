package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
@WorkerThread
public interface EventStore extends Closeable {
    int cleanUp();

    long getNextCallTime(TransportContext r1);

    boolean hasPendingEventsFor(TransportContext r1);

    Iterable<TransportContext> loadActiveContexts();

    Iterable<PersistedEvent> loadBatch(TransportContext r1);

    @Nullable
    PersistedEvent persist(TransportContext r1, EventInternal r2);

    void recordFailure(Iterable<PersistedEvent> r1);

    void recordNextCallTime(TransportContext r1, long r2);

    void recordSuccess(Iterable<PersistedEvent> r1);
}
