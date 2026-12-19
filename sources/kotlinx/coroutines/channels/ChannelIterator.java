package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ChannelIterator<E> {

    public static final class DefaultImpls {
        @Deprecated
        @JvmName
        public static /* synthetic */ Object a(ChannelIterator r4, kotlin.coroutines.c r5) {
            if ((r5 instanceof ChannelIterator$next0$1) == false) goto L7;
            ChannelIterator$next0$1 r0 = (ChannelIterator$next0$1) r5;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r6 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            r4 = (ChannelIterator) r0.L$0;
            kotlin.n.b(r6);
        L18:
            if (((Boolean) r6).booleanValue() == false) goto L22;
            return r4.next();
        L22:
            throw new ClosedReceiveChannelException("Channel was closed");
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            kotlin.n.b(r6);
            r0.L$0 = r4;
            r0.label = 1;
            r6 = r4.a(r0);
            if (r6 != r2) goto L18;
            return r2;
        L7:
            r0 = new ChannelIterator$next0$1(r5);
            goto L8
        }
    }

    @Nullable
    Object a(@NotNull kotlin.coroutines.c<? super Boolean> r1);

    E next();
}
