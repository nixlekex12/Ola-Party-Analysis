package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class u {
    @NotNull
    public static final <T> d<T> a(@NotNull d<? extends T> r9, int r10, @NotNull BufferOverflow r11) {
        boolean r0 = true;
        if (r10 < 0) goto L5;
    L9:
        boolean r3 = true;
    L10:
        if (r3 == false) goto L28;
        if (r10 == (-1)) goto L13;
    L16:
        if (r0 == false) goto L26;
        if (r10 != (-1)) goto L19;
        BufferOverflow r6 = BufferOverflow.DROP_OLDEST;
        int r5 = 0;
    L21:
        if ((r9 instanceof kotlinx.coroutines.flow.internal.k) == false) goto L24;
        return kotlinx.coroutines.flow.internal.k.a.a((kotlinx.coroutines.flow.internal.k) r9, null, r5, r6, 1, null);
    L24:
        return new kotlinx.coroutines.flow.internal.f(r9, null, r5, r6, 2, null);
    L19:
        r5 = r10;
        r6 = r11;
        goto L21
    L26:
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    L13:
        if (r11 == BufferOverflow.SUSPEND) goto L16;
        r0 = false;
        goto L16
    L28:
        throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + r10).toString());
    L5:
        if (r10 == (-2)) goto L9;
        if (r10 == (-1)) goto L9;
        r3 = false;
        goto L10
    }

    public static /* synthetic */ d b(d r0, int r1, BufferOverflow r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = -2;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = BufferOverflow.SUSPEND;
    L9:
        return f.a(r0, r1, r2);
    }
}
