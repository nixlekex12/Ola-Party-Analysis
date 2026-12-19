package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class ChannelsKt__ChannelsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <E> Object a(@NotNull o<? super E> r2, E r3) {
        Object r0 = r2.r(r3);
        if ((r0 instanceof g.c) == true) goto L7;
        Unit r1 = (Unit) r0;
        return g.b.c(Unit.a);
    L7:
        return ((g) kotlinx.coroutines.g.f(null, new ChannelsKt__ChannelsKt$trySendBlocking$2(r2, r3, null), 1, null)).k();
    }
}
