package com.google.android.datatransport.runtime;

import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.Transport;

/* JADX INFO: loaded from: classes2.dex */
public final class ForcedSender {
    private ForcedSender() {
    }

    private static TransportContext getTransportContextOrThrow(Transport<?> r1) {
        if ((r1 instanceof TransportImpl) == false) goto L7;
        return ((TransportImpl) r1).getTransportContext();
    L7:
        throw new IllegalArgumentException("Expected instance of TransportImpl.");
    }

    @WorkerThread
    public static void sendBlocking(Transport<?> r1, Priority r2) {
        TransportContext r3 = getTransportContextOrThrow(r1).withPriority(r2);
        TransportRuntime.getInstance().getUploader().logAndUpdateState(r3, 1);
    }
}
