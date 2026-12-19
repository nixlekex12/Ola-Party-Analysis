package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
@DoNotMock
public abstract class Traverser<N> {

    private static abstract enum InsertionOrder extends Enum<InsertionOrder> {
        private static final /* synthetic */ InsertionOrder[] $VALUES = null;
        public static final InsertionOrder BACK = null;
        public static final InsertionOrder FRONT = null;

        private static /* synthetic */ InsertionOrder[] $values() {
            return new InsertionOrder[]{FRONT, BACK};
        }

        static {
            final String r1 = "FRONT";
            final int r2 = 0;
            FRONT = new AnonymousClass1(r1, r2);
            final String r3 = "BACK";
            final int r4 = 1;
            BACK = new AnonymousClass2(r3, r4);
            $VALUES = $values();
        }

        private InsertionOrder(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ InsertionOrder(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static InsertionOrder valueOf(String r1) {
            return (InsertionOrder) Enum.valueOf(InsertionOrder.class, r1);
        }

        public static InsertionOrder[] values() {
            return (InsertionOrder[]) $VALUES.clone();
        }

        abstract <T> void insertInto(Deque<T> r1, T r2);
    }
}
