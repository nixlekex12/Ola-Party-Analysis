package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.PublishedApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    @Deprecated
    public static final /* synthetic */ Object a(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.a(r0, r1);
    }

    @PublishedApi
    public static final void b(@NotNull ReceiveChannel<?> r0, @Nullable Throwable r1) {
        ChannelsKt__Channels_commonKt.a(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object c(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.b(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object d(ReceiveChannel r0, int r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.c(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object e(ReceiveChannel r0, int r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.d(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object f(ReceiveChannel r0, Collection r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.e(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object g(ReceiveChannel r0, o r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.f(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object h(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.g(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object i(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.h(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object j(ReceiveChannel r0, Object r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.i(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object k(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.j(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object l(ReceiveChannel r0, Object r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.k(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object m(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.l(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object n(ReceiveChannel r0, Comparator r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.m(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object o(ReceiveChannel r0, Comparator r1, kotlin.coroutines.c r2) {
        return ChannelsKt__DeprecatedKt.n(r0, r1, r2);
    }

    @Deprecated
    public static final /* synthetic */ Object p(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.o(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object q(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.p(r0, r1);
    }

    @Deprecated
    public static final /* synthetic */ Object r(ReceiveChannel r0, kotlin.coroutines.c r1) {
        return ChannelsKt__DeprecatedKt.q(r0, r1);
    }

    @PublishedApi
    @Nullable
    public static final <E, C extends o<? super E>> Object s(@NotNull ReceiveChannel<? extends E> r0, @NotNull C r1, @NotNull kotlin.coroutines.c<? super C> r2) {
        return ChannelsKt__DeprecatedKt.r(r0, r1, r2);
    }

    @PublishedApi
    @Nullable
    public static final <E, C extends Collection<? super E>> Object t(@NotNull ReceiveChannel<? extends E> r0, @NotNull C r1, @NotNull kotlin.coroutines.c<? super C> r2) {
        return ChannelsKt__DeprecatedKt.s(r0, r1, r2);
    }

    @Nullable
    public static final <E> Object u(@NotNull ReceiveChannel<? extends E> r0, @NotNull kotlin.coroutines.c<? super List<? extends E>> r1) {
        return ChannelsKt__Channels_commonKt.d(r0, r1);
    }

    @PublishedApi
    @Nullable
    public static final <K, V, M extends Map<? super K, ? super V>> Object v(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> r0, @NotNull M r1, @NotNull kotlin.coroutines.c<? super M> r2) {
        return ChannelsKt__DeprecatedKt.t(r0, r1, r2);
    }

    @NotNull
    public static final <E> Object w(@NotNull o<? super E> r0, E r1) {
        return ChannelsKt__ChannelsKt.a(r0, r1);
    }
}
