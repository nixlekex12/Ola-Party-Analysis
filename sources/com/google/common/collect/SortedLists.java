package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SortedLists {

    static abstract enum KeyAbsentBehavior extends Enum<KeyAbsentBehavior> {
        private static final /* synthetic */ KeyAbsentBehavior[] $VALUES = null;
        public static final KeyAbsentBehavior INVERTED_INSERTION_INDEX = null;
        public static final KeyAbsentBehavior NEXT_HIGHER = null;
        public static final KeyAbsentBehavior NEXT_LOWER = null;

        private static /* synthetic */ KeyAbsentBehavior[] $values() {
            return new KeyAbsentBehavior[]{NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX};
        }

        static {
            final String r1 = "NEXT_LOWER";
            final int r2 = 0;
            NEXT_LOWER = new AnonymousClass1(r1, r2);
            final String r3 = "NEXT_HIGHER";
            final int r4 = 1;
            NEXT_HIGHER = new AnonymousClass2(r3, r4);
            final String r5 = "INVERTED_INSERTION_INDEX";
            final int r6 = 2;
            INVERTED_INSERTION_INDEX = new AnonymousClass3(r5, r6);
            $VALUES = $values();
        }

        private KeyAbsentBehavior(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ KeyAbsentBehavior(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static KeyAbsentBehavior valueOf(String r1) {
            return (KeyAbsentBehavior) Enum.valueOf(KeyAbsentBehavior.class, r1);
        }

        public static KeyAbsentBehavior[] values() {
            return (KeyAbsentBehavior[]) $VALUES.clone();
        }

        abstract int resultIndex(int r1);
    }

    static abstract enum KeyPresentBehavior extends Enum<KeyPresentBehavior> {
        private static final /* synthetic */ KeyPresentBehavior[] $VALUES = null;
        public static final KeyPresentBehavior ANY_PRESENT = null;
        public static final KeyPresentBehavior FIRST_AFTER = null;
        public static final KeyPresentBehavior FIRST_PRESENT = null;
        public static final KeyPresentBehavior LAST_BEFORE = null;
        public static final KeyPresentBehavior LAST_PRESENT = null;

        private static /* synthetic */ KeyPresentBehavior[] $values() {
            return new KeyPresentBehavior[]{ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE};
        }

        static {
            final String r1 = "ANY_PRESENT";
            final int r2 = 0;
            ANY_PRESENT = new AnonymousClass1(r1, r2);
            final String r3 = "LAST_PRESENT";
            final int r4 = 1;
            LAST_PRESENT = new AnonymousClass2(r3, r4);
            final String r5 = "FIRST_PRESENT";
            final int r6 = 2;
            FIRST_PRESENT = new AnonymousClass3(r5, r6);
            final String r7 = "FIRST_AFTER";
            final int r8 = 3;
            FIRST_AFTER = new AnonymousClass4(r7, r8);
            final String r9 = "LAST_BEFORE";
            final int r10 = 4;
            LAST_BEFORE = new AnonymousClass5(r9, r10);
            $VALUES = $values();
        }

        private KeyPresentBehavior(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ KeyPresentBehavior(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static KeyPresentBehavior valueOf(String r1) {
            return (KeyPresentBehavior) Enum.valueOf(KeyPresentBehavior.class, r1);
        }

        public static KeyPresentBehavior[] values() {
            return (KeyPresentBehavior[]) $VALUES.clone();
        }

        abstract <E> int resultIndex(Comparator<? super E> r1, @ParametricNullness E r2, List<? extends E> r3, int r4);
    }

    static /* synthetic */ class a {
    }

    public static <E, K extends Comparable> int a(List<E> r6, com.google.common.base.g<? super E, K> r7, K r8, KeyPresentBehavior r9, KeyAbsentBehavior r10) {
        com.google.common.base.o.p(r8);
        return b(r6, r7, r8, Ordering.natural(), r9, r10);
    }

    public static <E, K> int b(List<E> r0, com.google.common.base.g<? super E, K> r1, @ParametricNullness K r2, Comparator<? super K> r3, KeyPresentBehavior r4, KeyAbsentBehavior r5) {
        return c(Lists.n(r0, r1), r2, r3, r4, r5);
    }

    public static <E> int c(List<? extends E> r4, @ParametricNullness E r5, Comparator<? super E> r6, KeyPresentBehavior r7, KeyAbsentBehavior r8) {
        com.google.common.base.o.p(r6);
        com.google.common.base.o.p(r4);
        com.google.common.base.o.p(r7);
        com.google.common.base.o.p(r8);
        if ((r4 instanceof RandomAccess) == true) goto L5;
        r4 = Lists.j(r4);
    L5:
        int r0 = 0;
        int r1 = r4.size() - 1;
    L6:
        if (r0 > r1) goto L15;
        int r2 = (r0 + r1) >>> 1;
        int r3 = r6.compare(r5, r4.get(r2));
        if (r3 < 0) goto L9;
        if (r3 <= 0) goto L13;
        r0 = r2 + 1;
        goto L6
    L13:
        return r0 + r7.resultIndex(r6, r5, r4.subList(r0, r1 + 1), r2 - r0);
    L9:
        r1 = r2 - 1;
        goto L6
    L15:
        return r8.resultIndex(r0);
    }
}
