package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.internal.LowPriorityInOverloadResolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ReceiveChannel<E> {

    public static final class DefaultImpls {
        public static /* synthetic */ void a(ReceiveChannel r0, CancellationException r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.b(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        @Deprecated
        @LowPriorityInOverloadResolution
        @Nullable
        public static <E> Object b(@NotNull ReceiveChannel<? extends E> r4, @NotNull kotlin.coroutines.c<? super E> r5) {
            if ((r5 instanceof ReceiveChannel$receiveOrNull$1) == false) goto L7;
            ReceiveChannel$receiveOrNull$1 r0 = (ReceiveChannel$receiveOrNull$1) r5;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r6 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            kotlin.n.b(r6);
            Object r7 = ((g) r6).k();
        L18:
            return g.f(r7);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            kotlin.n.b(r6);
            r0.label = 1;
            r7 = r4.v(r0);
            if (r7 != r2) goto L18;
            return r2;
        L7:
            r0 = new ReceiveChannel$receiveOrNull$1(r5);
            goto L8
        }
    }

    void b(@Nullable CancellationException r1);

    @NotNull
    ChannelIterator<E> iterator();

    @NotNull
    kotlinx.coroutines.selects.f<g<E>> t();

    @NotNull
    Object u();

    @Nullable
    Object v(@NotNull kotlin.coroutines.c<? super g<? extends E>> r1);

    @NotNull
    kotlinx.coroutines.selects.f<E> z();
}
