package kotlinx.coroutines.flow;

import kotlin.BuilderInference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__MergeKt {
    private static final int a = 0;

    static {
        a = kotlinx.coroutines.internal.e0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> d<R> a(@NotNull d<? extends T> r2, @BuilderInference @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r3) {
        return f.B(r2, new FlowKt__MergeKt$mapLatest$1(r3, null));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> d<R> b(@NotNull d<? extends T> r9, @BuilderInference @NotNull kotlin.jvm.functions.n<? super e<? super R>, ? super T, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r10) {
        return new ChannelFlowTransformLatest(r10, r9, null, 0, null, 28, null);
    }
}
