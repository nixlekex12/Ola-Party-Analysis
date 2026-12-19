package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.BuilderInference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {
    @Nullable
    public static final <T, C extends Collection<? super T>> Object A(@NotNull d<? extends T> r0, @NotNull C r1, @NotNull kotlin.coroutines.c<? super C> r2) {
        return FlowKt__CollectionKt.a(r0, r1, r2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> d<R> B(@NotNull d<? extends T> r0, @BuilderInference @NotNull kotlin.jvm.functions.n<? super e<? super R>, ? super T, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1) {
        return FlowKt__MergeKt.b(r0, r1);
    }

    @NotNull
    public static final <T> d<T> a(@NotNull d<? extends T> r0, int r1, @NotNull BufferOverflow r2) {
        return u.a(r0, r1, r2);
    }

    public static /* synthetic */ d b(d r0, int r1, BufferOverflow r2, int r3, Object r4) {
        return u.b(r0, r1, r2, r3, r4);
    }

    @Nullable
    public static final <T> Object c(@NotNull d<? extends T> r0, @NotNull e<? super T> r1, @NotNull kotlin.coroutines.c<? super Throwable> r2) {
        return FlowKt__ErrorsKt.a(r0, r1, r2);
    }

    @Nullable
    public static final Object d(@NotNull d<?> r0, @NotNull kotlin.coroutines.c<? super Unit> r1) {
        return t.a(r0, r1);
    }

    @Nullable
    public static final <T> Object e(@NotNull d<? extends T> r0, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return t.b(r0, r1, r2);
    }

    @Nullable
    public static final <T> Object f(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super Integer> r1) {
        return FlowKt__CountKt.a(r0, r1);
    }

    @Nullable
    public static final <T> Object g(@NotNull d<? extends T> r0, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r1, @NotNull kotlin.coroutines.c<? super Integer> r2) {
        return FlowKt__CountKt.b(r0, r1, r2);
    }

    @NotNull
    public static final <T> d<T> h(@NotNull d<? extends T> r0) {
        return FlowKt__DistinctKt.a(r0);
    }

    @Nullable
    public static final <T> Object i(@NotNull e<? super T> r0, @NotNull ReceiveChannel<? extends T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return FlowKt__ChannelsKt.b(r0, r1, r2);
    }

    @Nullable
    public static final <T> Object j(@NotNull e<? super T> r0, @NotNull d<? extends T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return t.c(r0, r1, r2);
    }

    public static final void k(@NotNull e<?> r0) {
        FlowKt__EmittersKt.b(r0);
    }

    @Nullable
    public static final <T> Object l(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        return FlowKt__ReduceKt.a(r0, r1);
    }

    @Nullable
    public static final <T> Object m(@NotNull d<? extends T> r0, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r1, @NotNull kotlin.coroutines.c<? super T> r2) {
        return FlowKt__ReduceKt.b(r0, r1, r2);
    }

    @Nullable
    public static final <T> Object n(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        return FlowKt__ReduceKt.c(r0, r1);
    }

    @Nullable
    public static final <T> Object o(@NotNull d<? extends T> r0, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r1, @NotNull kotlin.coroutines.c<? super T> r2) {
        return FlowKt__ReduceKt.d(r0, r1, r2);
    }

    @NotNull
    public static final ReceiveChannel<Unit> p(@NotNull kotlinx.coroutines.g0 r0, long r1, long r3) {
        return FlowKt__DelayKt.a(r0, r1, r3);
    }

    public static /* synthetic */ ReceiveChannel q(kotlinx.coroutines.g0 r0, long r1, long r3, int r5, Object r6) {
        return FlowKt__DelayKt.b(r0, r1, r3, r5, r6);
    }

    @NotNull
    public static final <T> d<T> r(@BuilderInference @NotNull Function2<? super e<? super T>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r0) {
        return q.a(r0);
    }

    @NotNull
    public static final <T> d<T> s(T r0) {
        return q.b(r0);
    }

    @Nullable
    public static final <T> Object t(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        return FlowKt__ReduceKt.f(r0, r1);
    }

    @Nullable
    public static final <T> Object u(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        return FlowKt__ReduceKt.g(r0, r1);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> d<R> v(@NotNull d<? extends T> r0, @BuilderInference @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r1) {
        return FlowKt__MergeKt.a(r0, r1);
    }

    @NotNull
    public static final <T> ReceiveChannel<T> w(@NotNull d<? extends T> r0, @NotNull kotlinx.coroutines.g0 r1) {
        return FlowKt__ChannelsKt.d(r0, r1);
    }

    @Nullable
    public static final <S, T extends S> Object x(@NotNull d<? extends T> r0, @NotNull kotlin.jvm.functions.n<? super S, ? super T, ? super kotlin.coroutines.c<? super S>, ? extends Object> r1, @NotNull kotlin.coroutines.c<? super S> r2) {
        return FlowKt__ReduceKt.h(r0, r1, r2);
    }

    @Nullable
    public static final <T> Object y(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        return FlowKt__ReduceKt.i(r0, r1);
    }

    @Nullable
    public static final <T> Object z(@NotNull d<? extends T> r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        return FlowKt__ReduceKt.j(r0, r1);
    }
}
