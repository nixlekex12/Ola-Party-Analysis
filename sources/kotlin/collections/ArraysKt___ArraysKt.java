package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class ArraysKt___ArraysKt extends m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements Sequence<T> {
        final /* synthetic */ Object[] a;

        public a(Object[] r1) {
            this.a = r1;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<T> iterator() {
            return kotlin.jvm.internal.h.a(this.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Sequence<Long> {
        final /* synthetic */ long[] a;

        public b(long[] r1) {
            this.a = r1;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<Long> iterator() {
            return kotlin.jvm.internal.i.g(this.a);
        }
    }

    public ArraysKt___ArraysKt() {
    }

    public static boolean A(@NotNull long[] r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (P(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static <T> boolean B(@NotNull T[] r1, T r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (j.Q(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean C(@NotNull short[] r1, short r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (R(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static <T> List<T> D(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r.U0(j.m0(r1));
    }

    @NotNull
    public static <T> List<T> E(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return (List) F(r1, new ArrayList());
    }

    @NotNull
    public static final <C extends Collection<? super T>, T> C F(@NotNull T[] r3, @NotNull C r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "destination");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        T r2 = r3[r1];
        if (r2 == null) goto L7;
        r4.add(r2);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return r4;
    }

    public static <T> T G(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L10;
        return r2[0];
    L10:
        throw new NoSuchElementException("Array is empty.");
    L5:
        r0 = false;
        goto L6
    }

    @Nullable
    public static <T> T H(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return null;
    L9:
        return r2[0];
    L5:
        r0 = false;
        goto L6
    }

    public static int I(@NotNull int[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.length - 1;
    }

    public static int J(@NotNull long[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.length - 1;
    }

    public static <T> int K(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.length - 1;
    }

    @Nullable
    public static <T> T L(@NotNull T[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 >= 0) goto L5;
    L7:
        return null;
    L5:
        if (r2 > j.K(r1)) goto L7;
        return r1[r2];
    }

    public static final int M(@NotNull byte[] r3, byte r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r4 == r3[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public static final int N(@NotNull char[] r3, char r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r4 == r3[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public static int O(@NotNull int[] r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r4 == r3[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public static final int P(@NotNull long[] r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r6 == r5[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public static <T> int Q(@NotNull T[] r3, T r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = 0;
        if (r4 != null) goto L10;
        int r5 = r3.length;
    L5:
        if (r0 >= r5) goto L16;
        if (r3[r0] == null) goto L8;
        r0 = r0 + 1;
        goto L5
    L8:
        return r0;
    L16:
        return -1;
    L10:
        int r1 = r3.length;
    L11:
        if (r0 >= r1) goto L22;
        if (Intrinsics.c(r4, r3[r0]) == true) goto L14;
        r0 = r0 + 1;
        goto L11
    L14:
        return r0;
    L22:
        return -1;
    }

    public static final int R(@NotNull short[] r3, short r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r4 == r3[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    @NotNull
    public static final <T, A extends Appendable> A S(@NotNull T[] r4, @NotNull A r5, @NotNull CharSequence r6, @NotNull CharSequence r7, @NotNull CharSequence r8, int r9, @NotNull CharSequence r10, @Nullable Function1<? super T, ? extends CharSequence> r11) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "buffer");
        Intrinsics.checkNotNullParameter(r6, "separator");
        Intrinsics.checkNotNullParameter(r7, "prefix");
        Intrinsics.checkNotNullParameter(r8, "postfix");
        Intrinsics.checkNotNullParameter(r10, "truncated");
        r5.append(r7);
        int r12 = r4.length;
        int r0 = 0;
        int r1 = 0;
    L3:
        if (r0 >= r12) goto L10;
        T r2 = r4[r0];
        r1 = r1 + 1;
        if (r1 <= 1) goto L7;
        r5.append(r6);
    L7:
        if (r9 < 0) goto L9;
        if (r1 > r9) goto L10;
    L9:
        kotlin.text.h.a(r5, r2, r11);
        r0 = r0 + 1;
    L10:
        if (r9 < 0) goto L13;
        if (r1 <= r9) goto L13;
        r5.append(r10);
    L13:
        r5.append(r8);
        return r5;
    }

    @NotNull
    public static final <T> String T(@NotNull T[] r9, @NotNull CharSequence r10, @NotNull CharSequence r11, @NotNull CharSequence r12, int r13, @NotNull CharSequence r14, @Nullable Function1<? super T, ? extends CharSequence> r15) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "separator");
        Intrinsics.checkNotNullParameter(r11, "prefix");
        Intrinsics.checkNotNullParameter(r12, "postfix");
        Intrinsics.checkNotNullParameter(r14, "truncated");
        String r16 = ((StringBuilder) S(r9, new StringBuilder(), r10, r11, r12, r13, r14, r15)).toString();
        Intrinsics.checkNotNullExpressionValue(r16, "joinTo(StringBuilder(), …ed, transform).toString()");
        return r16;
    }

    public static /* synthetic */ String U(Object[] r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, Function1 r10, int r11, Object r12) {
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
        return T(r4, r5, r13, r0, r1, r2, r3);
    L16:
        r1 = r8;
        goto L18
    L8:
        r13 = r6;
        goto L10
    }

    public static final int V(@NotNull byte[] r4, byte r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int r0 = r4.length - 1;
        if (r0 < 0) goto L10;
    L4:
        int r2 = r0 - 1;
        if (r5 == r4[r0]) goto L6;
        if (r2 < 0) goto L10;
        r0 = r2;
        goto L4
    L6:
        return r0;
    L10:
        return -1;
    }

    public static boolean W(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static List<Integer> X(@NotNull int[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        List<Integer> r2 = j0(r1);
        r.V(r2);
        return r2;
    L8:
        return r.m();
    L5:
        r0 = false;
        goto L6
    }

    public static char Y(@NotNull char[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L11;
        if (r0 != 1) goto L9;
        return r2[0];
    L9:
        throw new IllegalArgumentException("Array has more than one element.");
    L11:
        throw new NoSuchElementException("Array is empty.");
    }

    @Nullable
    public static <T> T Z(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.length == 1) goto L7;
        return null;
    L7:
        return r2[0];
    }

    @NotNull
    public static List<Byte> a0(@NotNull byte[] r1, @NotNull IntRange r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "indices");
        if (r2.isEmpty() == false) goto L7;
        return r.m();
    L7:
        return m.c(j.k(r1, r2.k().intValue(), r2.j().intValue() + 1));
    }

    @NotNull
    public static <C extends Collection<? super Integer>> C b0(@NotNull int[] r3, @NotNull C r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "destination");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r4.add(Integer.valueOf(r3[r1]));
        r1 = r1 + 1;
        goto L3
    L5:
        return r4;
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C c0(@NotNull T[] r3, @NotNull C r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "destination");
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r4.add(r3[r1]);
        r1 = r1 + 1;
        goto L3
    L5:
        return r4;
    }

    @NotNull
    public static <T> HashSet<T> d0(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return (HashSet) c0(r2, new HashSet(j0.d(r2.length)));
    }

    @NotNull
    public static List<Float> e0(@NotNull float[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return i0(r2);
    L11:
        return r.e(Float.valueOf(r2[0]));
    L9:
        return r.m();
    }

    @NotNull
    public static List<Integer> f0(@NotNull int[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return j0(r2);
    L11:
        return r.e(Integer.valueOf(r2[0]));
    L9:
        return r.m();
    }

    @NotNull
    public static List<Long> g0(@NotNull long[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return k0(r2);
    L11:
        return r.e(Long.valueOf(r2[0]));
    L9:
        return r.m();
    }

    @NotNull
    public static <T> List<T> h0(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return j.l0(r2);
    L11:
        return r.e(r2[0]);
    L9:
        return r.m();
    }

    @NotNull
    public static final List<Float> i0(@NotNull float[] r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        ArrayList r0 = new ArrayList(r4.length);
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(Float.valueOf(r4[r2]));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public static final List<Integer> j0(@NotNull int[] r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        ArrayList r0 = new ArrayList(r4.length);
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(Integer.valueOf(r4[r2]));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public static final List<Long> k0(@NotNull long[] r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        ArrayList r0 = new ArrayList(r5.length);
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(Long.valueOf(r5[r2]));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public static <T> List<T> l0(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new ArrayList(t.h(r1));
    }

    @NotNull
    public static <T> Set<T> m0(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return (Set) c0(r2, new LinkedHashSet(j0.d(r2.length)));
    }

    @NotNull
    public static final <T> Set<T> n0(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return (Set) c0(r2, new LinkedHashSet(j0.d(r2.length)));
    L11:
        return s0.c(r2[0]);
    L9:
        return s0.d();
    }

    @NotNull
    public static <T> Iterable<IndexedValue<T>> o0(@NotNull final T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new e0(new ArraysKt___ArraysKt$withIndex$1(r2));
    }

    @NotNull
    public static Sequence<Long> v(@NotNull long[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return kotlin.sequences.k.e();
    L10:
        return new b(r1);
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static <T> Sequence<T> w(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return kotlin.sequences.k.e();
    L10:
        return new a(r1);
    L5:
        r0 = false;
        goto L6
    }

    public static boolean x(@NotNull byte[] r1, byte r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (M(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean y(@NotNull char[] r1, char r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (N(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean z(@NotNull int[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (j.O(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }
}
