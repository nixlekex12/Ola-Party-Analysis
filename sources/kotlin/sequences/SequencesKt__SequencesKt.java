package kotlin.sequences;

import java.util.Iterator;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class SequencesKt__SequencesKt extends m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements Sequence<T> {
        final /* synthetic */ Iterator a;

        public a(Iterator r1) {
            this.a = r1;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<T> iterator() {
            return this.a;
        }
    }

    public SequencesKt__SequencesKt() {
    }

    @NotNull
    public static <T> Sequence<T> c(@NotNull Iterator<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return k.d(new a(r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> Sequence<T> d(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof kotlin.sequences.a) == false) goto L6;
        return r1;
    L6:
        return new kotlin.sequences.a(r1);
    }

    @NotNull
    public static <T> Sequence<T> e() {
        return d.a;
    }

    @NotNull
    public static <T> Sequence<T> f(@NotNull Sequence<? extends Sequence<? extends T>> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return g(r1, SequencesKt__SequencesKt$flatten$1.INSTANCE);
    }

    private static final <T, R> Sequence<R> g(Sequence<? extends T> r2, Function1<? super T, ? extends Iterator<? extends R>> r3) {
        if ((r2 instanceof o) == false) goto L7;
        return ((o) r2).d(r3);
    L7:
        return new f(r2, SequencesKt__SequencesKt$flatten$3.INSTANCE, r3);
    }

    @LowPriorityInOverloadResolution
    @NotNull
    public static <T> Sequence<T> h(@Nullable final T r2, @NotNull Function1<? super T, ? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "nextFunction");
        if (r2 != null) goto L6;
        return d.a;
    L6:
        return new g(new SequencesKt__SequencesKt$generateSequence$2(r2), r3);
    }

    @NotNull
    public static <T> Sequence<T> i(@NotNull final Function0<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "nextFunction");
        return k.d(new g(r2, new SequencesKt__SequencesKt$generateSequence$1(r2)));
    }

    @NotNull
    public static <T> Sequence<T> j(@NotNull Function0<? extends T> r1, @NotNull Function1<? super T, ? extends T> r2) {
        Intrinsics.checkNotNullParameter(r1, "seedFunction");
        Intrinsics.checkNotNullParameter(r2, "nextFunction");
        return new g(r1, r2);
    }

    @NotNull
    public static <T> Sequence<T> k(@NotNull T... r1) {
        Intrinsics.checkNotNullParameter(r1, "elements");
        if (r1.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return k.e();
    L9:
        return kotlin.collections.j.w(r1);
    L5:
        r0 = false;
        goto L6
    }
}
