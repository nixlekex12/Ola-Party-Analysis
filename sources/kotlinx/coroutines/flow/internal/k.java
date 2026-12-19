package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public interface k<T> extends kotlinx.coroutines.flow.d<T> {

    public static final class a {
        public static /* synthetic */ kotlinx.coroutines.flow.d a(k r0, CoroutineContext r1, int r2, BufferOverflow r3, int r4, Object r5) {
            if (r5 != null) goto L15;
            if ((r4 & 1) == 0) goto L7;
            r1 = EmptyCoroutineContext.INSTANCE;
        L7:
            if ((r4 & 2) == 0) goto L10;
            r2 = -3;
        L10:
            if ((r4 & 4) == 0) goto L13;
            r3 = BufferOverflow.SUSPEND;
        L13:
            return r0.e(r1, r2, r3);
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
        }
    }

    @NotNull
    kotlinx.coroutines.flow.d<T> e(@NotNull CoroutineContext r1, int r2, @NotNull BufferOverflow r3);
}
