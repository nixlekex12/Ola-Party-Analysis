package kotlin.sequences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class SequencesKt___SequencesKt extends n {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements Iterable<T>, kotlin.jvm.internal.markers.a {
        final /* synthetic */ Sequence a;

        public a(Sequence r1) {
            this.a = r1;
        }

        @Override // java.lang.Iterable
        @NotNull
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements Sequence<T> {
        final /* synthetic */ Sequence<T> a;
        final /* synthetic */ Comparator<? super T> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Sequence<? extends T> r1, Comparator<? super T> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<T> iterator() {
            List r0 = k.D(this.a);
            r.z(r0, this.b);
            return r0.iterator();
        }
    }

    public SequencesKt___SequencesKt() {
    }

    @NotNull
    public static <T> Sequence<T> A(@NotNull Sequence<? extends T> r1, @NotNull Comparator<? super T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "comparator");
        return new b(r1, r2);
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C B(@NotNull Sequence<? extends T> r1, @NotNull C r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(r3.next());
        goto L4
    L6:
        return r2;
    }

    @NotNull
    public static <T> List<T> C(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r.s(k.D(r1));
    }

    @NotNull
    public static <T> List<T> D(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return (List) B(r1, new ArrayList());
    }

    @NotNull
    public static <T> Set<T> E(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return s0.g((Set) B(r1, new LinkedHashSet()));
    }

    @NotNull
    public static <T> Iterable<T> l(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new a(r1);
    }

    public static <T> int m(@NotNull Sequence<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L8;
        r3.next();
        r0 = r0 + 1;
        if (r0 >= 0) goto L4;
        r.u();
        goto L4
    L8:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> Sequence<T> n(@NotNull Sequence<? extends T> r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L15;
        if (r2 != 0) goto L10;
        return r1;
    L10:
        if ((r1 instanceof c) == false) goto L13;
        return ((c) r1).a(r2);
    L13:
        return new kotlin.sequences.b(r1, r2);
    L15:
        throw new IllegalArgumentException(("Requested element count " + r2 + " is less than zero.").toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static <T> Sequence<T> o(@NotNull Sequence<? extends T> r2, @NotNull Function1<? super T, Boolean> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "predicate");
        return new e(r2, true, r3);
    }

    @NotNull
    public static <T> Sequence<T> p(@NotNull Sequence<? extends T> r3, @NotNull final Function2<? super Integer, ? super T, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "predicate");
        return new o(new e(new h(r3), true, new SequencesKt___SequencesKt$filterIndexed$1(r4)), SequencesKt___SequencesKt$filterIndexed$2.INSTANCE);
    }

    @NotNull
    public static <T> Sequence<T> q(@NotNull Sequence<? extends T> r2, @NotNull Function1<? super T, Boolean> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "predicate");
        return new e(r2, false, r3);
    }

    @NotNull
    public static final <T> Sequence<T> r(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Sequence<T> r2 = k.q(r1, SequencesKt___SequencesKt$filterNotNull$1.INSTANCE);
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return r2;
    }

    @Nullable
    public static <T> T s(@NotNull Sequence<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Iterator<? extends T> r2 = r1.iterator();
        if (r2.hasNext() == true) goto L7;
        return null;
    L7:
        return r2.next();
    }

    @NotNull
    public static final <T, A extends Appendable> A t(@NotNull Sequence<? extends T> r2, @NotNull A r3, @NotNull CharSequence r4, @NotNull CharSequence r5, @NotNull CharSequence r6, int r7, @NotNull CharSequence r8, @Nullable Function1<? super T, ? extends CharSequence> r9) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "buffer");
        Intrinsics.checkNotNullParameter(r4, "separator");
        Intrinsics.checkNotNullParameter(r5, "prefix");
        Intrinsics.checkNotNullParameter(r6, "postfix");
        Intrinsics.checkNotNullParameter(r8, "truncated");
        r3.append(r5);
        Iterator<? extends T> r10 = r2.iterator();
        int r11 = 0;
    L4:
        if (r10.hasNext() == false) goto L11;
        T r0 = r10.next();
        r11 = r11 + 1;
        if (r11 <= 1) goto L8;
        r3.append(r4);
    L8:
        if (r7 < 0) goto L10;
        if (r11 > r7) goto L11;
    L10:
        kotlin.text.h.a(r3, r0, r9);
    L11:
        if (r7 < 0) goto L14;
        if (r11 <= r7) goto L14;
        r3.append(r8);
    L14:
        r3.append(r6);
        return r3;
    }

    @NotNull
    public static final <T> String u(@NotNull Sequence<? extends T> r9, @NotNull CharSequence r10, @NotNull CharSequence r11, @NotNull CharSequence r12, int r13, @NotNull CharSequence r14, @Nullable Function1<? super T, ? extends CharSequence> r15) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "separator");
        Intrinsics.checkNotNullParameter(r11, "prefix");
        Intrinsics.checkNotNullParameter(r12, "postfix");
        Intrinsics.checkNotNullParameter(r14, "truncated");
        String r16 = ((StringBuilder) t(r9, new StringBuilder(), r10, r11, r12, r13, r14, r15)).toString();
        Intrinsics.checkNotNullExpressionValue(r16, "joinTo(StringBuilder(), …ed, transform).toString()");
        return r16;
    }

    public static /* synthetic */ String v(Sequence r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, Function1 r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L5;
        r5 = ", ";
    L5:
        CharSequence r0 = "";
        if ((r11 & 2) == 0) goto L8;
        CharSequence r13 = "";
    L10:
        if ((r11 & 4) != 0) goto L14;
        r0 = r7;
    L14:
        if ((r11 & 8) == 0) goto L16;
        int r1 = -1;
    L18:
        if ((r11 & 16) == 0) goto L20;
        r9 = "...";
    L20:
        CharSequence r2 = r9;
        if ((r11 & 32) == 0) goto L23;
        r10 = null;
    L23:
        Function1 r3 = r10;
        return u(r4, r5, r13, r0, r1, r2, r3);
    L16:
        r1 = r8;
        goto L18
    L8:
        r13 = r6;
        goto L10
    }

    public static <T> T w(@NotNull Sequence<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L9;
    L4:
        T r0 = r3.next();
        if (r3.hasNext() == true) goto L4;
        return r0;
    L9:
        throw new NoSuchElementException("Sequence is empty.");
    }

    @NotNull
    public static <T, R> Sequence<R> x(@NotNull Sequence<? extends T> r1, @NotNull Function1<? super T, ? extends R> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "transform");
        return new o(r1, r2);
    }

    @NotNull
    public static <T, R> Sequence<R> y(@NotNull Sequence<? extends T> r1, @NotNull Function1<? super T, ? extends R> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "transform");
        return r(new o(r1, r2));
    }

    @NotNull
    public static <T> Sequence<T> z(@NotNull Sequence<? extends T> r2, @NotNull Sequence<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "elements");
        return k.f(k.k(new Sequence[]{r2, r3}));
    }
}
