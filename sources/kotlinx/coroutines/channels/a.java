package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class a<E> extends e<E> implements ReceiveChannel {
    @Override // kotlinx.coroutines.r1
    protected void F0(@Nullable Throwable r4) {
        d<E> r0 = c1();
        CancellationException r1 = null;
        if (r4 != null) goto L5;
    L9:
        r0.b(r1);
        return;
    L5:
        if ((r4 instanceof CancellationException) == false) goto L7;
        r1 = (CancellationException) r4;
    L7:
        if (r1 != null) goto L9;
        r1 = c1.a(i0.a(this) + " was cancelled", r4);
        goto L9
    }

    @Override // kotlinx.coroutines.r1
    protected boolean q0(@NotNull Throwable r2) {
        d0.a(getContext(), r2);
        return true;
    }
}
