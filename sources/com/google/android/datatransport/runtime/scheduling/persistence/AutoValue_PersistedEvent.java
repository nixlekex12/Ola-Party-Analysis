package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_PersistedEvent extends PersistedEvent {
    private final EventInternal event;
    private final long id;
    private final TransportContext transportContext;

    AutoValue_PersistedEvent(long r1, TransportContext r3, EventInternal r4) {
        this.id = r1;
        if (r3 == null) goto L11;
        this.transportContext = r3;
        if (r4 == null) goto L9;
        this.event = r4;
        return;
    L9:
        throw new NullPointerException("Null event");
    L11:
        throw new NullPointerException("Null transportContext");
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof PersistedEvent) == false) goto L16;
        PersistedEvent r9 = (PersistedEvent) r8;
        if (this.id == r9.getId()) goto L10;
    L14:
        return false;
    L10:
        if (this.transportContext.equals(r9.getTransportContext()) == false) goto L14;
        if (this.event.equals(r9.getEvent()) == false) goto L14;
        return true;
    L16:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public EventInternal getEvent() {
        return this.event;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public long getId() {
        return this.id;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public TransportContext getTransportContext() {
        return this.transportContext;
    }

    public int hashCode() {
        long r0 = this.id;
        int r1 = (((((int) (r0 ^ (r0 >>> 32))) ^ 1000003) * 1000003) ^ this.transportContext.hashCode()) * 1000003;
        return this.event.hashCode() ^ r1;
    }

    public String toString() {
        return "PersistedEvent{id=" + this.id + ", transportContext=" + this.transportContext + ", event=" + this.event + "}";
    }
}
