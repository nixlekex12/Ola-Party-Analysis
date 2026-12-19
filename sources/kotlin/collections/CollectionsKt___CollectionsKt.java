package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class CollectionsKt___CollectionsKt extends a0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements Sequence<T> {
        final /* synthetic */ Iterable a;

        public a(Iterable r1) {
            this.a = r1;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    public CollectionsKt___CollectionsKt() {
    }

    @NotNull
    public static <T> List<T> A0(@NotNull Collection<? extends T> r3, @NotNull Iterable<? extends T> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "elements");
        if ((r4 instanceof Collection) == false) goto L6;
        Collection r5 = (Collection) r4;
        ArrayList r0 = new ArrayList(r3.size() + r5.size());
        r0.addAll(r3);
        r0.addAll(r5);
        return r0;
    L6:
        ArrayList r1 = new ArrayList(r3);
        r.A(r1, r4);
        return r1;
    }

    @NotNull
    public static <T> List<T> B0(@NotNull Collection<? extends T> r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        ArrayList r0 = new ArrayList(r2.size() + 1);
        r0.addAll(r2);
        r0.add(r3);
        return r0;
    }

    @SinceKotlin
    public static <T> T C0(@NotNull Collection<? extends T> r1, @NotNull Random r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "random");
        if (r1.isEmpty() == true) goto L7;
        return (T) r.c0(r1, r2.nextInt(r1.size()));
    L7:
        throw new NoSuchElementException("Collection is empty.");
    }

    @NotNull
    public static <T> List<T> D0(@NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof Collection) == true) goto L5;
    L8:
        List<T> r3 = W0(r2);
        r.V(r3);
        return r3;
    L5:
        if (((Collection) r2).size() > 1) goto L8;
        return r.U0(r2);
    }

    public static <T> T E0(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof List) == true) goto L5;
        Iterator<? extends T> r2 = r1.iterator();
        if (r2.hasNext() == false) goto L14;
        T r0 = r2.next();
        if (r2.hasNext() == true) goto L12;
        return r0;
    L12:
        throw new IllegalArgumentException("Collection has more than one element.");
    L14:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return (T) F0((List) r1);
    }

    public static final <T> T F0(@NotNull List<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.size();
        if (r0 == 0) goto L11;
        if (r0 != 1) goto L9;
        return r2.get(0);
    L9:
        throw new IllegalArgumentException("List has more than one element.");
    L11:
        throw new NoSuchElementException("List is empty.");
    }

    @Nullable
    public static <T> T G0(@NotNull List<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.size() == 1) goto L7;
        return null;
    L7:
        return r2.get(0);
    }

    @NotNull
    public static <T> List<T> H0(@NotNull List<? extends T> r1, @NotNull IntRange r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "indices");
        if (r2.isEmpty() == false) goto L7;
        return r.m();
    L7:
        return r.U0(r1.subList(r2.k().intValue(), r2.j().intValue() + 1));
    }

    @NotNull
    public static <T extends Comparable<? super T>> List<T> I0(@NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L10;
        Collection r0 = (Collection) r3;
        if (r0.size() <= 1) goto L7;
        Object[] r4 = r0.toArray(new Comparable[0]);
        j.s((Comparable[]) r4);
        return j.d(r4);
    L7:
        return r.U0(r3);
    L10:
        List<T> r5 = W0(r3);
        r.y(r5);
        return r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> List<T> J0(@NotNull Iterable<? extends T> r3, @NotNull Comparator<? super T> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "comparator");
        if ((r3 instanceof Collection) == false) goto L10;
        Collection r0 = (Collection) r3;
        if (r0.size() <= 1) goto L7;
        Object[] r5 = r0.toArray(new Object[0]);
        j.t(r5, r4);
        return j.d(r5);
    L7:
        return r.U0(r3);
    L10:
        List<T> r6 = W0(r3);
        r.z(r6, r4);
        return r6;
    }

    @NotNull
    public static <T> Set<T> K0(@NotNull Iterable<? extends T> r1, @NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "other");
        Set<T> r3 = r.Y0(r1);
        y.G(r3, r2);
        return r3;
    }

    @JvmName
    public static int L0(@NotNull Iterable<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Iterator<Integer> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 + r3.next().intValue();
        goto L4
    L6:
        return r0;
    }

    @JvmName
    public static long M0(@NotNull Iterable<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Iterator<Long> r5 = r4.iterator();
        long r0 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r0 = r0 + r5.next().longValue();
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static <T> List<T> N0(@NotNull Iterable<? extends T> r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int r0 = 0;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L27;
        if (r5 != 0) goto L11;
        return r.m();
    L11:
        if ((r4 instanceof Collection) == true) goto L13;
    L19:
        ArrayList r3 = new ArrayList(r5);
        Iterator<? extends T> r6 = r4.iterator();
    L21:
        if (r6.hasNext() == false) goto L25;
        r3.add(r6.next());
        r0 = r0 + 1;
        if (r0 != r5) goto L21;
    L25:
        return r.s(r3);
    L13:
        if (r5 >= ((Collection) r4).size()) goto L15;
        if (r5 != 1) goto L19;
        return r.e(r.g0(r4));
    L15:
        return r.U0(r4);
    L27:
        throw new IllegalArgumentException(("Requested element count " + r5 + " is less than zero.").toString());
    L5:
        r2 = false;
        goto L6
    }

    @NotNull
    public static <T> List<T> O0(@NotNull List<? extends T> r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r4 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L28;
        if (r4 == 0) goto L9;
        int r2 = r3.size();
        if (r4 >= r2) goto L13;
        if (r4 == 1) goto L16;
        ArrayList r0 = new ArrayList(r4);
        if ((r3 instanceof RandomAccess) == false) goto L22;
        int r5 = r2 - r4;
    L20:
        if (r5 >= r2) goto L26;
        r0.add(r3.get(r5));
        r5 = r5 + 1;
    L26:
        return r0;
    L22:
        ListIterator<? extends T> r6 = r3.listIterator(r2 - r4);
    L24:
        if (r6.hasNext() == false) goto L26;
        r0.add(r6.next());
        goto L24
    L16:
        return r.e(r.t0(r3));
    L13:
        return r.U0(r3);
    L9:
        return r.m();
    L28:
        throw new IllegalArgumentException(("Requested element count " + r4 + " is less than zero.").toString());
    L5:
        r1 = false;
        goto L6
    }

    @NotNull
    public static boolean[] P0(@NotNull Collection<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        boolean[] r0 = new boolean[r4.size()];
        Iterator<Boolean> r5 = r4.iterator();
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r0[r1] = r5.next().booleanValue();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static <T, C extends Collection<? super T>> C Q0(@NotNull Iterable<? extends T> r1, @NotNull C r2) {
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
    public static float[] R0(@NotNull Collection<Float> r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        float[] r0 = new float[r4.size()];
        Iterator<Float> r5 = r4.iterator();
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r0[r1] = r5.next().floatValue();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static <T> HashSet<T> S0(@NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return (HashSet) r.Q0(r2, new HashSet(j0.d(r.w(r2, 12))));
    }

    @NotNull
    public static int[] T0(@NotNull Collection<Integer> r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int[] r0 = new int[r4.size()];
        Iterator<Integer> r5 = r4.iterator();
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r0[r1] = r5.next().intValue();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static <T> List<T> U0(@NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L17;
        Collection r0 = (Collection) r3;
        int r1 = r0.size();
        if (r1 == 0) goto L15;
        if (r1 == 1) goto L10;
        return r.X0(r0);
    L10:
        if ((r3 instanceof List) == false) goto L12;
        Object r4 = ((List) r3).get(0);
    L19:
        return r.e(r4);
    L12:
        r4 = r3.iterator().next();
        goto L19
    L15:
        return r.m();
    L17:
        return r.s(W0(r3));
    }

    @NotNull
    public static long[] V0(@NotNull Collection<Long> r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        long[] r0 = new long[r5.size()];
        Iterator<Long> r6 = r5.iterator();
        int r1 = 0;
    L4:
        if (r6.hasNext() == false) goto L6;
        r0[r1] = r6.next().longValue();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static <T> Sequence<T> W(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new a(r1);
    }

    @NotNull
    public static final <T> List<T> W0(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof Collection) == false) goto L7;
        return r.X0((Collection) r1);
    L7:
        return (List) r.Q0(r1, new ArrayList());
    }

    @JvmName
    public static double X(@NotNull Iterable<Long> r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Iterator<Long> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + r6.next().longValue();
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        r.u();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @NotNull
    public static <T> List<T> X0(@NotNull Collection<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new ArrayList(r1);
    }

    public static <T> boolean Y(@NotNull Iterable<? extends T> r1, T r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof Collection) == false) goto L7;
        return ((Collection) r1).contains(r2);
    L7:
        if (r.l0(r1, r2) < 0) goto L9;
        return true;
    L9:
        return false;
    }

    @NotNull
    public static <T> Set<T> Y0(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof Collection) == false) goto L6;
        return new LinkedHashSet((Collection) r1);
    L6:
        return (Set) r.Q0(r1, new LinkedHashSet());
    }

    @NotNull
    public static <T> List<T> Z(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r.U0(r.Y0(r1));
    }

    @NotNull
    public static <T> Set<T> Z0(@NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L17;
        Collection r0 = (Collection) r3;
        int r1 = r0.size();
        if (r1 == 0) goto L15;
        if (r1 == 1) goto L10;
        return (Set) r.Q0(r3, new LinkedHashSet(j0.d(r0.size())));
    L10:
        if ((r3 instanceof List) == false) goto L12;
        Object r4 = ((List) r3).get(0);
    L19:
        return s0.c(r4);
    L12:
        r4 = r3.iterator().next();
        goto L19
    L15:
        return s0.d();
    L17:
        return s0.g((Set) r.Q0(r3, new LinkedHashSet()));
    }

    @NotNull
    public static <T> List<T> a0(@NotNull Iterable<? extends T> r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int r0 = 0;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L42;
        if (r5 != 0) goto L11;
        return r.U0(r4);
    L11:
        if ((r4 instanceof Collection) == false) goto L31;
        Collection r3 = (Collection) r4;
        int r6 = r3.size() - r5;
        if (r6 <= 0) goto L15;
        if (r6 == 1) goto L18;
        ArrayList r1 = new ArrayList(r6);
        if ((r4 instanceof List) == true) goto L22;
    L32:
        Iterator<? extends T> r7 = r4.iterator();
    L34:
        if (r7.hasNext() == false) goto L40;
        T r8 = r7.next();
        if (r0 >= r5) goto L37;
        r0 = r0 + 1;
        goto L34
    L37:
        r1.add(r8);
        goto L34
    L40:
        return r.s(r1);
    L22:
        if ((r4 instanceof RandomAccess) == false) goto L26;
        int r9 = r3.size();
    L24:
        if (r5 >= r9) goto L30;
        r1.add(((List) r4).get(r5));
        r5 = r5 + 1;
    L30:
        return r1;
    L26:
        ListIterator r10 = ((List) r4).listIterator(r5);
    L28:
        if (r10.hasNext() == false) goto L30;
        r1.add(r10.next());
        goto L28
    L18:
        return r.e(s0(r4));
    L15:
        return r.m();
    L31:
        r1 = new ArrayList();
        goto L32
    L42:
        throw new IllegalArgumentException(("Requested element count " + r5 + " is less than zero.").toString());
    L5:
        r2 = false;
        goto L6
    }

    @NotNull
    public static <T> Iterable<IndexedValue<T>> a1(@NotNull final Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new e0(new CollectionsKt___CollectionsKt$withIndex$1(r2));
    }

    @NotNull
    public static <T> List<T> b0(@NotNull List<? extends T> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r3 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        return r.N0(r2, kotlin.ranges.l.c(r2.size() - r3, 0));
    L10:
        throw new IllegalArgumentException(("Requested element count " + r3 + " is less than zero.").toString());
    L5:
        r1 = false;
        goto L6
    }

    @NotNull
    public static <T, R> List<Pair<T, R>> b1(@NotNull Iterable<? extends T> r4, @NotNull Iterable<? extends R> r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "other");
        Iterator<? extends T> r0 = r4.iterator();
        Iterator<? extends R> r1 = r5.iterator();
        ArrayList r2 = new ArrayList(Math.min(r.w(r4, 10), r.w(r5, 10)));
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r1.hasNext() == false) goto L8;
        r2.add(kotlin.o.a(r0.next(), r1.next()));
    L8:
        return r2;
    }

    public static <T> T c0(@NotNull Iterable<? extends T> r1, final int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof List) == false) goto L7;
        return (T) ((List) r1).get(r2);
    L7:
        return (T) d0(r1, r2, new CollectionsKt___CollectionsKt$elementAt$1(r2));
    }

    public static final <T> T d0(@NotNull Iterable<? extends T> r3, int r4, @NotNull Function1<? super Integer, ? extends T> r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r5, "defaultValue");
        if ((r3 instanceof List) == false) goto L11;
        List r6 = (List) r3;
        if (r4 < 0) goto L10;
        if (r4 > r.o(r6)) goto L10;
        return (T) r6.get(r4);
    L10:
        return r5.invoke(Integer.valueOf(r4));
    L11:
        if (r4 < 0) goto L13;
        Iterator<? extends T> r7 = r3.iterator();
        int r0 = 0;
    L16:
        if (r7.hasNext() == false) goto L13;
        T r1 = r7.next();
        int r2 = r0 + 1;
        if (r4 == r0) goto L19;
        r0 = r2;
        goto L16
    L19:
        return r1;
    L13:
        return r5.invoke(Integer.valueOf(r4));
    }

    @NotNull
    public static <T> List<T> e0(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return (List) f0(r1, new ArrayList());
    }

    @NotNull
    public static final <C extends Collection<? super T>, T> C f0(@NotNull Iterable<? extends T> r1, @NotNull C r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        T r0 = r3.next();
        if (r0 == null) goto L4;
        r2.add(r0);
        goto L4
    L8:
        return r2;
    }

    public static <T> T g0(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof List) == true) goto L5;
        Iterator<? extends T> r2 = r1.iterator();
        if (r2.hasNext() == false) goto L11;
        return r2.next();
    L11:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return (T) r.h0((List) r1);
    }

    public static <T> T h0(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == true) goto L7;
        return r1.get(0);
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    @Nullable
    public static <T> T i0(@NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof List) == false) goto L9;
        List r3 = (List) r2;
        if (r3.isEmpty() == false) goto L8;
        return null;
    L8:
        return (T) r3.get(0);
    L9:
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == true) goto L13;
        return null;
    L13:
        return r4.next();
    }

    @Nullable
    public static <T> T j0(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == false) goto L6;
        return null;
    L6:
        return r1.get(0);
    }

    @Nullable
    public static <T> T k0(@NotNull List<? extends T> r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 >= 0) goto L5;
    L7:
        return null;
    L5:
        if (r2 > r.o(r1)) goto L7;
        return r1.get(r2);
    }

    public static <T> int l0(@NotNull Iterable<? extends T> r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof List) == true) goto L5;
        int r0 = 0;
        Iterator<? extends T> r4 = r2.iterator();
    L8:
        if (r4.hasNext() == false) goto L16;
        T r1 = r4.next();
        if (r0 >= 0) goto L13;
        r.v();
    L13:
        if (Intrinsics.c(r3, r1) == true) goto L14;
        r0 = r0 + 1;
        goto L8
    L14:
        return r0;
    L16:
        return -1;
    L5:
        return ((List) r2).indexOf(r3);
    }

    public static <T> int m0(@NotNull List<? extends T> r1, T r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.indexOf(r2);
    }

    @NotNull
    public static <T> Set<T> n0(@NotNull Iterable<? extends T> r1, @NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "other");
        Set<T> r3 = r.Y0(r1);
        y.M(r3, r2);
        return r3;
    }

    @NotNull
    public static final <T, A extends Appendable> A o0(@NotNull Iterable<? extends T> r2, @NotNull A r3, @NotNull CharSequence r4, @NotNull CharSequence r5, @NotNull CharSequence r6, int r7, @NotNull CharSequence r8, @Nullable Function1<? super T, ? extends CharSequence> r9) {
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

    public static /* synthetic */ Appendable p0(Iterable r6, Appendable r7, CharSequence r8, CharSequence r9, CharSequence r10, int r11, CharSequence r12, Function1 r13, int r14, Object r15) {
        if ((r14 & 2) == 0) goto L5;
        CharSequence r0 = ", ";
    L6:
        CharSequence r2 = "";
        if ((r14 & 4) == 0) goto L9;
        CharSequence r1 = "";
    L11:
        if ((r14 & 8) != 0) goto L15;
        r2 = r10;
    L15:
        if ((r14 & 16) == 0) goto L17;
        int r3 = -1;
    L19:
        if ((r14 & 32) == 0) goto L21;
        CharSequence r4 = "...";
    L23:
        if ((r14 & 64) == 0) goto L25;
        Function1 r5 = null;
    L27:
        return o0(r6, r7, r0, r1, r2, r3, r4, r5);
    L25:
        r5 = r13;
        goto L27
    L21:
        r4 = r12;
        goto L23
    L17:
        r3 = r11;
        goto L19
    L9:
        r1 = r9;
        goto L11
    L5:
        r0 = r8;
        goto L6
    }

    @NotNull
    public static final <T> String q0(@NotNull Iterable<? extends T> r9, @NotNull CharSequence r10, @NotNull CharSequence r11, @NotNull CharSequence r12, int r13, @NotNull CharSequence r14, @Nullable Function1<? super T, ? extends CharSequence> r15) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "separator");
        Intrinsics.checkNotNullParameter(r11, "prefix");
        Intrinsics.checkNotNullParameter(r12, "postfix");
        Intrinsics.checkNotNullParameter(r14, "truncated");
        String r16 = ((StringBuilder) o0(r9, new StringBuilder(), r10, r11, r12, r13, r14, r15)).toString();
        Intrinsics.checkNotNullExpressionValue(r16, "joinTo(StringBuilder(), …ed, transform).toString()");
        return r16;
    }

    public static /* synthetic */ String r0(Iterable r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, Function1 r10, int r11, Object r12) {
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
        return q0(r4, r5, r13, r0, r1, r2, r3);
    L16:
        r1 = r8;
        goto L18
    L8:
        r13 = r6;
        goto L10
    }

    public static final <T> T s0(@NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof List) == true) goto L5;
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L13;
    L8:
        T r0 = r3.next();
        if (r3.hasNext() == true) goto L8;
        return r0;
    L13:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return (T) r.t0((List) r2);
    }

    public static <T> T t0(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == true) goto L7;
        return r1.get(r.o(r1));
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    @Nullable
    public static <T> T u0(@NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof List) == false) goto L9;
        List r3 = (List) r2;
        if (r3.isEmpty() == false) goto L8;
        return null;
    L8:
        return (T) r3.get(r3.size() - 1);
    L9:
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == true) goto L12;
        return null;
    L12:
        T r0 = r4.next();
        if (r4.hasNext() == true) goto L12;
        return r0;
    }

    @Nullable
    public static <T> T v0(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == false) goto L6;
        return null;
    L6:
        return r1.get(r1.size() - 1);
    }

    @SinceKotlin
    @Nullable
    public static <T extends Comparable<? super T>> T w0(@NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Iterator<? extends T> r4 = r3.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r4.next();
    L8:
        if (r4.hasNext() == false) goto L12;
        T r1 = r4.next();
        if (r0.compareTo(r1) >= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @SinceKotlin
    @Nullable
    public static <T extends Comparable<? super T>> T x0(@NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Iterator<? extends T> r4 = r3.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r4.next();
    L8:
        if (r4.hasNext() == false) goto L12;
        T r1 = r4.next();
        if (r0.compareTo(r1) <= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @NotNull
    public static <T> List<T> y0(@NotNull Iterable<? extends T> r3, @NotNull Iterable<? extends T> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "elements");
        Collection r5 = y.C(r4);
        if (r5.isEmpty() == true) goto L5;
        ArrayList r0 = new ArrayList();
        Iterator<? extends T> r6 = r3.iterator();
    L8:
        if (r6.hasNext() == false) goto L12;
        T r1 = r6.next();
        if (r5.contains(r1) == true) goto L8;
        r0.add(r1);
        goto L8
    L12:
        return r0;
    L5:
        return r.U0(r3);
    }

    @NotNull
    public static <T> List<T> z0(@NotNull Iterable<? extends T> r1, @NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "elements");
        if ((r1 instanceof Collection) == true) goto L5;
        ArrayList r0 = new ArrayList();
        r.A(r0, r1);
        r.A(r0, r2);
        return r0;
    L5:
        return r.A0((Collection) r1, r2);
    }
}
