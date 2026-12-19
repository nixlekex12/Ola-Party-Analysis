package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class c implements Sequence<IntRange> {

    @NotNull
    private final CharSequence a;
    private final int b;
    private final int c;

    @NotNull
    private final Function2<CharSequence, Integer, Pair<Integer, Integer>> d;

    public static final class a implements Iterator<IntRange>, kotlin.jvm.internal.markers.a {
        private int a;
        private int b;
        private int c;

        @Nullable
        private IntRange d;
        private int f;
        final /* synthetic */ c g;

        a(c r3) {
            this.g = r3;
            this.a = -1;
            int r4 = kotlin.ranges.l.i(c.e(r3), 0, c.c(r3).length());
            this.b = r4;
            this.c = r4;
        }

        private final void a() {
            int r1 = 0;
            if (this.c >= 0) goto L5;
            this.a = 0;
            this.d = null;
            return;
        L5:
            int r2 = -1;
            if (c.d(this.g) <= 0) goto L10;
            int r0 = this.f + 1;
            this.f = r0;
            if (r0 < c.d(this.g)) goto L10;
        L11:
            IntRange r3 = new IntRange(this.b, h.b0(c.c(this.g)));
        L12:
            this.d = r3;
        L13:
            this.c = r2;
            this.a = 1;
            return;
        L10:
            if (this.c > c.c(this.g).length()) goto L11;
            Pair r4 = (Pair) c.b(this.g).invoke(c.c(this.g), Integer.valueOf(this.c));
            if (r4 != null) goto L17;
            r3 = new IntRange(this.b, h.b0(c.c(this.g)));
            goto L12
        L17:
            int r5 = ((Number) r4.component1()).intValue();
            int r6 = ((Number) r4.component2()).intValue();
            this.d = kotlin.ranges.l.o(this.b, r5);
            int r7 = r5 + r6;
            this.b = r7;
            if (r6 != 0) goto L20;
            r1 = 1;
        L20:
            r2 = r7 + r1;
            goto L13
        }

        @NotNull
        public IntRange b() {
            if (this.a != (-1)) goto L6;
            a();
        L6:
            if (this.a == 0) goto L10;
            IntRange r0 = this.d;
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return r0;
        L10:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a != (-1)) goto L6;
            a();
        L6:
            if (this.a == 1) goto L10;
            return false;
        L10:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ IntRange next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull CharSequence r2, int r3, int r4, @NotNull Function2<? super CharSequence, ? super Integer, Pair<Integer, Integer>> r5) {
        Intrinsics.checkNotNullParameter(r2, "input");
        Intrinsics.checkNotNullParameter(r5, "getNextMatch");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public static final /* synthetic */ Function2 b(c r0) {
        return r0.d;
    }

    public static final /* synthetic */ CharSequence c(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ int d(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ int e(c r0) {
        return r0.b;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<IntRange> iterator() {
        return new a(this);
    }
}
