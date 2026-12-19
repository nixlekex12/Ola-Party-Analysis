package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface l1 extends CoroutineContext.Element {

    @NotNull
    public static final b d8 = null;

    public static final class a {
        public static /* synthetic */ void a(l1 r0, CancellationException r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.b(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        public static <R> R b(@NotNull l1 r0, R r1, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> r2) {
            return (R) CoroutineContext.Element.a.a(r0, r1, r2);
        }

        @Nullable
        public static <E extends CoroutineContext.Element> E c(@NotNull l1 r0, @NotNull CoroutineContext.a<E> r1) {
            return (E) CoroutineContext.Element.a.b(r0, r1);
        }

        public static /* synthetic */ t0 d(l1 r0, boolean r1, boolean r2, Function1 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r1 = false;
        L7:
            if ((r4 & 2) == 0) goto L10;
            r2 = true;
        L10:
            return r0.C(r1, r2, r3);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        @NotNull
        public static CoroutineContext e(@NotNull l1 r0, @NotNull CoroutineContext.a<?> r1) {
            return CoroutineContext.Element.a.c(r0, r1);
        }

        @NotNull
        public static CoroutineContext f(@NotNull l1 r0, @NotNull CoroutineContext r1) {
            return CoroutineContext.Element.a.d(r0, r1);
        }
    }

    public static final class b implements CoroutineContext.a<l1> {
        static final /* synthetic */ b a = null;

        static {
            a = new b();
        }

        private b() {
        }
    }

    static {
        d8 = b.a;
    }

    @InternalCoroutinesApi
    @NotNull
    t0 C(boolean r1, boolean r2, @NotNull Function1<? super Throwable, Unit> r3);

    @InternalCoroutinesApi
    @NotNull
    CancellationException K();

    boolean R();

    @Nullable
    Object V(@NotNull kotlin.coroutines.c<? super Unit> r1);

    boolean a();

    void b(@Nullable CancellationException r1);

    @Nullable
    l1 getParent();

    boolean isCancelled();

    @NotNull
    t0 j(@NotNull Function1<? super Throwable, Unit> r1);

    boolean start();

    @InternalCoroutinesApi
    @NotNull
    r w(@NotNull t r1);
}
