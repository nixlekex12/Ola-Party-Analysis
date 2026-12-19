package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public interface CoroutineContext {

    public static final class DefaultImpls {
        @NotNull
        public static CoroutineContext a(@NotNull CoroutineContext r1, @NotNull CoroutineContext r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            if (r2 != EmptyCoroutineContext.INSTANCE) goto L6;
            return r1;
        L6:
            return (CoroutineContext) r2.fold(r1, AnonymousClass1.INSTANCE);
        }
    }

    public interface Element extends CoroutineContext {

        public static final class a {
            public static <R> R a(@NotNull Element r1, R r2, @NotNull Function2<? super R, ? super Element, ? extends R> r3) {
                Intrinsics.checkNotNullParameter(r3, "operation");
                return r3.invoke(r2, r1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Nullable
            public static <E extends Element> E b(@NotNull Element r1, @NotNull a<E> r2) {
                Intrinsics.checkNotNullParameter(r2, "key");
                if (Intrinsics.c(r1.getKey(), r2) == false) goto L5;
                Intrinsics.f(r1, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return r1;
            L5:
                return null;
            }

            @NotNull
            public static CoroutineContext c(@NotNull Element r1, @NotNull a<?> r2) {
                Intrinsics.checkNotNullParameter(r2, "key");
                if (Intrinsics.c(r1.getKey(), r2) == true) goto L5;
                return r1;
            L5:
                return EmptyCoroutineContext.INSTANCE;
            }

            @NotNull
            public static CoroutineContext d(@NotNull Element r1, @NotNull CoroutineContext r2) {
                Intrinsics.checkNotNullParameter(r2, "context");
                return DefaultImpls.a(r1, r2);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        @Nullable
        <E extends Element> E get(@NotNull a<E> r1);

        @NotNull
        a<?> getKey();
    }

    public interface a<E extends Element> {
    }

    <R> R fold(R r1, @NotNull Function2<? super R, ? super Element, ? extends R> r2);

    @Nullable
    <E extends Element> E get(@NotNull a<E> r1);

    @NotNull
    CoroutineContext minusKey(@NotNull a<?> r1);

    @NotNull
    CoroutineContext plus(@NotNull CoroutineContext r1);
}
