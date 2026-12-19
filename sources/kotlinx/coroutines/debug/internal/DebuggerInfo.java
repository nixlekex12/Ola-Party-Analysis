package kotlinx.coroutines.debug.internal;

import java.io.Serializable;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
public final class DebuggerInfo implements Serializable {

    @Nullable
    private final Long coroutineId;

    @Nullable
    private final String dispatcher;

    @NotNull
    private final List<StackTraceElement> lastObservedStackTrace;

    @Nullable
    private final String lastObservedThreadName;

    @Nullable
    private final String lastObservedThreadState;

    @Nullable
    private final String name;
    private final long sequenceNumber;

    @NotNull
    private final String state;

    public DebuggerInfo(@NotNull DebugCoroutineInfoImpl r5, @NotNull CoroutineContext r6) {
        e0 r0 = (e0) r6.get(e0.c);
        String r1 = null;
        if (r0 == null) goto L5;
        Long r2 = Long.valueOf(r0.b0());
    L6:
        this.coroutineId = r2;
        kotlin.coroutines.d r3 = (kotlin.coroutines.d) r6.get(kotlin.coroutines.d.b8);
        if (r3 == null) goto L9;
        String r4 = r3.toString();
    L10:
        this.dispatcher = r4;
        f0 r7 = (f0) r6.get(f0.c);
        if (r7 == null) goto L13;
        String r8 = r7.b0();
    L14:
        this.name = r8;
        this.state = r5.g();
        Thread r9 = r5.lastObservedThread;
        if (r9 == null) goto L19;
        Thread.State r10 = r9.getState();
        if (r10 == null) goto L19;
        String r11 = r10.toString();
    L20:
        this.lastObservedThreadState = r11;
        Thread r12 = r5.lastObservedThread;
        if (r12 == null) goto L23;
        r1 = r12.getName();
    L23:
        this.lastObservedThreadName = r1;
        this.lastObservedStackTrace = r5.h();
        this.sequenceNumber = r5.a;
        return;
    L19:
        r11 = null;
        goto L20
    L13:
        r8 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Nullable
    public final Long getCoroutineId() {
        return this.coroutineId;
    }

    @Nullable
    public final String getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public final List<StackTraceElement> getLastObservedStackTrace() {
        return this.lastObservedStackTrace;
    }

    @Nullable
    public final String getLastObservedThreadName() {
        return this.lastObservedThreadName;
    }

    @Nullable
    public final String getLastObservedThreadState() {
        return this.lastObservedThreadState;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final long getSequenceNumber() {
        return this.sequenceNumber;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }
}
