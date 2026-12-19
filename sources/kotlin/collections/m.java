package kotlin.collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class m extends l {

    public static final class a extends b<Byte> implements RandomAccess {
        final /* synthetic */ byte[] a;

        a(byte[] r1) {
            this.a = r1;
        }

        public boolean a(byte r2) {
            return j.x(this.a, r2);
        }

        @NotNull
        public Byte b(int r2) {
            return Byte.valueOf(this.a[r2]);
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final /* bridge */ boolean contains(Object r2) {
            if ((r2 instanceof Byte) == true) goto L7;
            return false;
        L7:
            return a(((Number) r2).byteValue());
        }

        public int d(byte r2) {
            return ArraysKt___ArraysKt.M(this.a, r2);
        }

        public int e(byte r2) {
            return ArraysKt___ArraysKt.V(this.a, r2);
        }

        @Override // kotlin.collections.b, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return b(r1);
        }

        @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.a.length;
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int indexOf(Object r2) {
            if ((r2 instanceof Byte) == true) goto L7;
            return -1;
        L7:
            return d(((Number) r2).byteValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            if (this.a.length != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int lastIndexOf(Object r2) {
            if ((r2 instanceof Byte) == true) goto L7;
            return -1;
        L7:
            return e(((Number) r2).byteValue());
        }
    }

    public m() {
    }

    @NotNull
    public static final List<Byte> c(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new a(r1);
    }

    @NotNull
    public static <T> List<T> d(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        List<T> r2 = n.a(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "asList(this)");
        return r2;
    }

    public static final int e(@NotNull int[] r1, int r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Arrays.binarySearch(r1, r3, r4, r2);
    }

    public static /* synthetic */ int f(int[] r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = r0.length;
    L9:
        return e(r0, r1, r2, r3);
    }

    @SinceKotlin
    @NotNull
    public static byte[] g(@NotNull byte[] r1, @NotNull byte[] r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        System.arraycopy(r1, r4, r2, r3, r5 - r4);
        return r2;
    }

    @SinceKotlin
    @NotNull
    public static <T> T[] h(@NotNull T[] r1, @NotNull T[] r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        System.arraycopy(r1, r4, r2, r3, r5 - r4);
        return r2;
    }

    public static /* synthetic */ byte[] i(byte[] r1, byte[] r2, int r3, int r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        if ((r6 & 8) == 0) goto L12;
        r5 = r1.length;
    L12:
        return j.g(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Object[] j(Object[] r1, Object[] r2, int r3, int r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        if ((r6 & 8) == 0) goto L12;
        r5 = r1.length;
    L12:
        return j.h(r1, r2, r3, r4, r5);
    }

    @SinceKotlin
    @JvmName
    @NotNull
    @PublishedApi
    public static byte[] k(@NotNull byte[] r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        k.b(r3, r1.length);
        byte[] r4 = Arrays.copyOfRange(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOfRange(this, fromIndex, toIndex)");
        return r4;
    }

    @SinceKotlin
    @JvmName
    @NotNull
    @PublishedApi
    public static char[] l(@NotNull char[] r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        k.b(r3, r1.length);
        char[] r4 = Arrays.copyOfRange(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOfRange(this, fromIndex, toIndex)");
        return r4;
    }

    @SinceKotlin
    @JvmName
    @NotNull
    @PublishedApi
    public static <T> T[] m(@NotNull T[] r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        k.b(r3, r1.length);
        T[] r4 = (T[]) Arrays.copyOfRange(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOfRange(this, fromIndex, toIndex)");
        return r4;
    }

    public static void n(@NotNull int[] r1, int r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Arrays.fill(r1, r3, r4, r2);
    }

    public static <T> void o(@NotNull T[] r1, T r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Arrays.fill(r1, r3, r4, r2);
    }

    public static /* synthetic */ void p(int[] r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = r0.length;
    L8:
        j.n(r0, r1, r2, r3);
    }

    public static /* synthetic */ void q(Object[] r0, Object r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = r0.length;
    L8:
        j.o(r0, r1, r2, r3);
    }

    @NotNull
    public static byte[] r(@NotNull byte[] r3, @NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r3.length;
        int r1 = r4.length;
        byte[] r5 = Arrays.copyOf(r3, r0 + r1);
        System.arraycopy(r4, 0, r5, r0, r1);
        Intrinsics.checkNotNullExpressionValue(r5, "result");
        return r5;
    }

    public static <T> void s(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.length <= 1) goto L6;
        Arrays.sort(r2);
        return;
    }

    public static <T> void t(@NotNull T[] r2, @NotNull Comparator<? super T> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "comparator");
        if (r2.length <= 1) goto L6;
        Arrays.sort(r2, r3);
        return;
    }

    @NotNull
    public static Integer[] u(@NotNull int[] r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Integer[] r0 = new Integer[r4.length];
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2] = Integer.valueOf(r4[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }
}
