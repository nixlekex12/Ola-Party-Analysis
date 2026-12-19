package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class MoreObjects {

    public static final class ToStringHelper {
        private final String className;
        private final a holderHead;
        private a holderTail;
        private boolean omitNullValues;

        private static final class a {
            String a;
            Object b;
            a c;

            private a() {
            }

            /* synthetic */ a(a r1) {
                this();
            }
        }

        private ToStringHelper(String r3) {
            a r0 = new a(null);
            this.holderHead = r0;
            this.holderTail = r0;
            this.omitNullValues = false;
            this.className = (String) Preconditions.checkNotNull(r3);
        }

        /* synthetic */ ToStringHelper(String r1, a r2) {
            this(r1);
        }

        private a addHolder() {
            a r0 = new a(null);
            this.holderTail.c = r0;
            this.holderTail = r0;
            return r0;
        }

        private ToStringHelper addHolder(@NullableDecl Object r2) {
            addHolder().b = r2;
            return this;
        }

        private ToStringHelper addHolder(String r2, @NullableDecl Object r3) {
            a r0 = addHolder();
            r0.b = r3;
            r0.a = (String) Preconditions.checkNotNull(r2);
            return this;
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, char r2) {
            return addHolder(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, double r2) {
            return addHolder(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, float r2) {
            return addHolder(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, int r2) {
            return addHolder(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, long r2) {
            return addHolder(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, @NullableDecl Object r2) {
            return addHolder(r1, r2);
        }

        @CanIgnoreReturnValue
        public ToStringHelper add(String r1, boolean r2) {
            return addHolder(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(char r1) {
            return addHolder(String.valueOf(r1));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(double r1) {
            return addHolder(String.valueOf(r1));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(float r1) {
            return addHolder(String.valueOf(r1));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(int r1) {
            return addHolder(String.valueOf(r1));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(long r1) {
            return addHolder(String.valueOf(r1));
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(@NullableDecl Object r1) {
            return addHolder(r1);
        }

        @CanIgnoreReturnValue
        public ToStringHelper addValue(boolean r1) {
            return addHolder(String.valueOf(r1));
        }

        @CanIgnoreReturnValue
        public ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        public String toString() {
            boolean r0 = this.omitNullValues;
            StringBuilder r1 = new StringBuilder(32);
            r1.append(this.className);
            r1.append('{');
            a r2 = this.holderHead.c;
            String r3 = "";
        L3:
            if (r2 == null) goto L17;
            Object r4 = r2.b;
            if (r0 == false) goto L7;
            if (r4 != null) goto L7;
        L16:
            r2 = r2.c;
        L7:
            r1.append(r3);
            String r5 = r2.a;
            if (r5 == null) goto L10;
            r1.append(r5);
            r1.append('=');
        L10:
            if (r4 != null) goto L12;
        L14:
            r1.append(r4);
        L15:
            r3 = ", ";
            goto L16
        L12:
            if (r4.getClass().isArray() == false) goto L14;
            String r6 = Arrays.deepToString(new Object[]{r4});
            r1.append(r6, 1, r6.length() - 1);
            goto L15
        L17:
            r1.append('}');
            return r1.toString();
        }
    }

    static /* synthetic */ class a {
    }

    private MoreObjects() {
    }

    public static <T> T firstNonNull(@NullableDecl T r0, @NullableDecl T r1) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        if (r1 == null) goto L7;
        return r1;
    L7:
        throw new NullPointerException("Both parameters are null");
    }

    public static ToStringHelper toStringHelper(Class<?> r2) {
        return new ToStringHelper(r2.getSimpleName(), null);
    }

    public static ToStringHelper toStringHelper(Object r2) {
        return new ToStringHelper(r2.getClass().getSimpleName(), null);
    }

    public static ToStringHelper toStringHelper(String r2) {
        return new ToStringHelper(r2, null);
    }
}
