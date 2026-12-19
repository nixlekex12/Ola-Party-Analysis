package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
abstract class d0 {
    private static final d0 FULL_INSTANCE = null;
    private static final d0 LITE_INSTANCE = null;

    static /* synthetic */ class a {
    }

    private static final class b extends d0 {
        private static final Class<?> UNMODIFIABLE_LIST_CLASS = null;

        static {
            UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();
        }

        private b() {
            super(null);
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static <E> List<E> getList(Object r0, long r1) {
            return (List) m1.getObject(r0, r1);
        }

        private static <L> List<L> mutableListAt(Object r3, long r4, int r6) {
            List<L> r0 = getList(r3, r4);
            if (r0.isEmpty() == false) goto L15;
            if ((r0 instanceof c0) == false) goto L8;
            List<L> r1 = new b0(r6);
        L13:
            m1.putObject(r3, r4, r1);
            return r1;
        L8:
            if ((r0 instanceof w0) == true) goto L10;
        L12:
            r1 = new ArrayList(r6);
            goto L13
        L10:
            if ((r0 instanceof x.i) == false) goto L12;
            r1 = ((x.i) r0).mutableCopyWithCapacity(r6);
            goto L13
        L15:
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(r0.getClass()) == false) goto L19;
            ArrayList r2 = new ArrayList(r0.size() + r6);
            r2.addAll(r0);
            Object r5 = r2;
        L17:
            m1.putObject(r3, r4, r5);
            return (List<L>) r5;
        L19:
            if ((r0 instanceof l1) == false) goto L22;
            b0 r7 = new b0(r0.size() + r6);
            r7.addAll((l1) r0);
            r5 = r7;
            goto L17
        L22:
            if ((r0 instanceof w0) == true) goto L24;
            return r0;
        L24:
            if ((r0 instanceof x.i) == false) goto L31;
            x.i r8 = (x.i) r0;
            if (r8.isModifiable() == true) goto L32;
            r1 = r8.mutableCopyWithCapacity(r0.size() + r6);
            goto L13
        L32:
            return r0;
        L31:
            return r0;
        }

        @Override // com.google.protobuf.d0
        void makeImmutableListAt(Object r4, long r5) {
            List r0 = (List) m1.getObject(r4, r5);
            if ((r0 instanceof c0) == false) goto L6;
            Object r1 = ((c0) r0).getUnmodifiableView();
        L17:
            m1.putObject(r4, r5, r1);
            return;
        L6:
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(r0.getClass()) == false) goto L9;
            return;
        L9:
            if ((r0 instanceof w0) == true) goto L11;
        L16:
            r1 = Collections.unmodifiableList(r0);
            goto L17
        L11:
            if ((r0 instanceof x.i) == false) goto L16;
            x.i r2 = (x.i) r0;
            if (r2.isModifiable() == false) goto L19;
            r2.makeImmutable();
            return;
        }

        @Override // com.google.protobuf.d0
        <E> void mergeListsAt(Object r4, Object r5, long r6) {
            List r7 = getList(r5, r6);
            List r0 = mutableListAt(r4, r6, r7.size());
            int r1 = r0.size();
            int r2 = r7.size();
            if (r1 <= 0) goto L6;
            if (r2 <= 0) goto L6;
            r0.addAll(r7);
        L6:
            if (r1 <= 0) goto L8;
            r7 = r0;
        L8:
            m1.putObject(r4, r6, r7);
        }

        @Override // com.google.protobuf.d0
        <L> List<L> mutableListAt(Object r2, long r3) {
            return mutableListAt(r2, r3, 10);
        }
    }

    private static final class c extends d0 {
        private c() {
            super(null);
        }

        /* synthetic */ c(a r1) {
            this();
        }

        static <E> x.i<E> getProtobufList(Object r0, long r1) {
            return (x.i) m1.getObject(r0, r1);
        }

        @Override // com.google.protobuf.d0
        void makeImmutableListAt(Object r1, long r2) {
            getProtobufList(r1, r2).makeImmutable();
        }

        @Override // com.google.protobuf.d0
        <E> void mergeListsAt(Object r5, Object r6, long r7) {
            x.i r0 = getProtobufList(r5, r7);
            x.i r8 = getProtobufList(r6, r7);
            int r1 = r0.size();
            int r2 = r8.size();
            if (r1 <= 0) goto L9;
            if (r2 <= 0) goto L9;
            if (r0.isModifiable() == true) goto L8;
            r0 = r0.mutableCopyWithCapacity(r2 + r1);
        L8:
            r0.addAll(r8);
        L9:
            if (r1 <= 0) goto L11;
            r8 = r0;
        L11:
            m1.putObject(r5, r7, r8);
        }

        @Override // com.google.protobuf.d0
        <L> List<L> mutableListAt(Object r3, long r4) {
            x.i r0 = getProtobufList(r3, r4);
            if (r0.isModifiable() == true) goto L10;
            int r1 = r0.size();
            if (r1 != 0) goto L7;
            int r2 = 10;
        L8:
            x.i r5 = r0.mutableCopyWithCapacity(r2);
            m1.putObject(r3, r4, r5);
            return r5;
        L7:
            r2 = r1 * 2;
            goto L8
        L10:
            return r0;
        }
    }

    static {
        a r1 = null;
        FULL_INSTANCE = new b(r1);
        LITE_INSTANCE = new c(r1);
    }

    private d0() {
    }

    /* synthetic */ d0(a r1) {
        this();
    }

    static d0 full() {
        return FULL_INSTANCE;
    }

    static d0 lite() {
        return LITE_INSTANCE;
    }

    abstract void makeImmutableListAt(Object r1, long r2);

    abstract <L> void mergeListsAt(Object r1, Object r2, long r3);

    abstract <L> List<L> mutableListAt(Object r1, long r2);
}
