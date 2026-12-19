package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public interface d extends CoroutineContext.Element {

    @NotNull
    public static final b b8 = null;

    public static final class a {
        @Nullable
        public static <E extends CoroutineContext.Element> E a(@NotNull d r2, @NotNull CoroutineContext.a<E> r3) {
            Intrinsics.checkNotNullParameter(r3, "key");
            if ((r3 instanceof kotlin.coroutines.b) == false) goto L11;
            kotlin.coroutines.b r4 = (kotlin.coroutines.b) r3;
            if (r4.a(r2.getKey()) == false) goto L15;
            E r5 = (E) r4.b(r2);
            if ((r5 instanceof CoroutineContext.Element) == true) goto L9;
            return null;
        L9:
            return r5;
        L15:
            return null;
        L11:
            if (d.b8 != r3) goto L14;
            Intrinsics.f(r2, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return r2;
        L14:
            return null;
        }

        @NotNull
        public static CoroutineContext b(@NotNull d r1, @NotNull CoroutineContext.a<?> r2) {
            Intrinsics.checkNotNullParameter(r2, "key");
            if ((r2 instanceof kotlin.coroutines.b) == false) goto L11;
            kotlin.coroutines.b r3 = (kotlin.coroutines.b) r2;
            if (r3.a(r1.getKey()) == true) goto L7;
            return r1;
        L7:
            if (r3.b(r1) != null) goto L9;
            return r1;
        L9:
            return EmptyCoroutineContext.INSTANCE;
        L11:
            if (d.b8 == r2) goto L13;
            return r1;
        L13:
            return EmptyCoroutineContext.INSTANCE;
        }
    }

    public static final class b implements CoroutineContext.a<d> {
        static final /* synthetic */ b a = null;

        static {
            a = new b();
        }

        private b() {
        }
    }

    static {
        b8 = b.a;
    }

    @NotNull
    <T> c<T> B(@NotNull c<? super T> r1);

    void c(@NotNull c<?> r1);
}
