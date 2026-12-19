package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {
    @NotNull
    public static final <E> d<E> a(int r3, @NotNull BufferOverflow r4, @Nullable Function1<? super E, Unit> r5) {
        if (r3 == (-2)) goto L27;
        boolean r2 = false;
        if (r3 == (-1)) goto L20;
        if (r3 == 0) goto L15;
        if (r3 == Integer.MAX_VALUE) goto L32;
        if (r4 != BufferOverflow.SUSPEND) goto L31;
        return new BufferedChannel(r3, r5);
    L31:
        return new k(r3, r4, r5);
    L32:
        return new BufferedChannel(Integer.MAX_VALUE, r5);
    L15:
        if (r4 != BufferOverflow.SUSPEND) goto L17;
        d<E> r6 = new BufferedChannel(0, r5);
    L33:
        return r6;
    L17:
        r6 = new k(1, r4, r5);
        goto L33
    L20:
        if (r4 != BufferOverflow.SUSPEND) goto L22;
        r2 = true;
    L22:
        if (r2 == false) goto L25;
        return new k(1, BufferOverflow.DROP_OLDEST, r5);
    L25:
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    L27:
        if (r4 != BufferOverflow.SUSPEND) goto L29;
        r6 = new BufferedChannel(d.e8.a(), r5);
        goto L33
    L29:
        r6 = new k(1, r4, r5);
        goto L33
    }

    public static /* synthetic */ d b(int r0, BufferOverflow r1, Function1 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r0 = 0;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r1 = BufferOverflow.SUSPEND;
    L9:
        if ((r3 & 4) == 0) goto L12;
        r2 = null;
    L12:
        return a(r0, r1, r2);
    }
}
