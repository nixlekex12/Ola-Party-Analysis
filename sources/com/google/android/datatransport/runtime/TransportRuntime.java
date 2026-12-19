package com.google.android.datatransport.runtime;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
public class TransportRuntime implements TransportInternal {
    private static volatile TransportRuntimeComponent instance;
    private final Clock eventClock;
    private final Scheduler scheduler;
    private final Uploader uploader;
    private final Clock uptimeClock;

    static {
    }

    @Inject
    TransportRuntime(@WallTime Clock r1, @Monotonic Clock r2, Scheduler r3, Uploader r4, WorkInitializer r5) {
        this.eventClock = r1;
        this.uptimeClock = r2;
        this.scheduler = r3;
        this.uploader = r4;
        r5.ensureContextsScheduled();
    }

    private EventInternal convert(SendRequest r5) {
        return EventInternal.builder().setEventMillis(this.eventClock.getTime()).setUptimeMillis(this.uptimeClock.getTime()).setTransportName(r5.getTransportName()).setEncodedPayload(new EncodedPayload(r5.getEncoding(), r5.getPayload())).setCode(r5.getEvent().getCode()).build();
    }

    public static TransportRuntime getInstance() {
        TransportRuntimeComponent r0 = instance;
        if (r0 == null) goto L7;
        return r0.getTransportRuntime();
    L7:
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<Encoding> getSupportedEncodings(Destination r1) {
        if ((r1 instanceof EncodedDestination) == false) goto L7;
        return Collections.unmodifiableSet(((EncodedDestination) r1).getSupportedEncodings());
    L7:
        return Collections.singleton(Encoding.of("proto"));
    }

    public static void initialize(Context r2) {
        if (instance == null) goto L5;
        return;
    L5:
        monitor-enter(TransportRuntime.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = DaggerTransportRuntimeComponent.builder().setApplicationContext(r2).build();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TransportRuntime.class);     // Catch: Throwable -> L11
    }

    @RestrictTo
    @VisibleForTesting
    static void withInstance(TransportRuntimeComponent r2, Callable<Void> r3) throws Throwable {
        monitor-enter(TransportRuntime.class);
        TransportRuntimeComponent r1 = instance;     // Catch: Throwable -> L22
        instance = r2;     // Catch: Throwable -> L22
        monitor-exit(TransportRuntime.class);     // Catch: Throwable -> L22
        r3.call();     // Catch: Throwable -> L14
        monitor-enter(TransportRuntime.class);
        instance = r1;     // Catch: Throwable -> L11
        monitor-exit(TransportRuntime.class);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        monitor-enter(TransportRuntime.class);
        instance = r1;     // Catch: Throwable -> L19
        throw th;
    L19:
        th = move-exception;
        throw th;
    L22:
        th = move-exception;
        throw th;
    }

    @RestrictTo
    public Uploader getUploader() {
        return this.uploader;
    }

    public TransportFactory newFactory(Destination r5) {
        return new TransportFactoryImpl(getSupportedEncodings(r5), TransportContext.builder().setBackendName(r5.getName()).setExtras(r5.getExtras()).build(), this);
    }

    @Deprecated
    public TransportFactory newFactory(String r4) {
        return new TransportFactoryImpl(getSupportedEncodings(null), TransportContext.builder().setBackendName(r4).build(), this);
    }

    @Override // com.google.android.datatransport.runtime.TransportInternal
    public void send(SendRequest r4, TransportScheduleCallback r5) {
        this.scheduler.schedule(r4.getTransportContext().withPriority(r4.getEvent().getPriority()), convert(r4), r5);
    }
}
