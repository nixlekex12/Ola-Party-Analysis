package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Suppliers {

    @VisibleForTesting
    static class ExpiringMemoizingSupplier<T> implements s<T>, Serializable {
        private static final long serialVersionUID = 0;
        final s<T> delegate;
        final long durationNanos;
        volatile transient long expirationNanos;

        @CheckForNull
        volatile transient T value;

        ExpiringMemoizingSupplier(s<T> r3, long r4, TimeUnit r6) {
            this.delegate = (s) o.p(r3);
            this.durationNanos = r6.toNanos(r4);
            if (r4 <= 0) goto L5;
            boolean r5 = true;
        L6:
            o.j(r5, "duration (%s %s) must be > 0", r4, r6);
            return;
        L5:
            r5 = false;
            goto L6
        }

        @Override // com.google.common.base.s
        @ParametricNullness
        public T get() {
            long r0 = this.expirationNanos;
            long r2 = n.g();
            if (r0 != 0) goto L5;
        L6:
            monitor-enter(this);
        L18:
            th = move-exception;
            throw th;
        L8:
            if (r0 != this.expirationNanos) goto L15;
            T r1 = this.delegate.get();     // Catch: Throwable -> L18
            this.value = r1;     // Catch: Throwable -> L18
            long r3 = r2 + this.durationNanos;     // Catch: Throwable -> L18
            if (r3 != 0) goto L12;
            r3 = 1;
        L12:
            this.expirationNanos = r3;     // Catch: Throwable -> L18
            monitor-exit(this);     // Catch: Throwable -> L18
            return r1;
        L15:
            monitor-exit(this);     // Catch: Throwable -> L18
        L17:
            return (T) k.a(this.value);
        L5:
            if ((r2 - r0) < 0) goto L17;
            goto L6
        }

        public String toString() {
            String r0 = String.valueOf(this.delegate);
            long r1 = this.durationNanos;
            StringBuilder r4 = new StringBuilder(r0.length() + 62);
            r4.append("Suppliers.memoizeWithExpiration(");
            r4.append(r0);
            r4.append(", ");
            r4.append(r1);
            r4.append(", NANOS)");
            return r4.toString();
        }
    }

    @VisibleForTesting
    static class MemoizingSupplier<T> implements s<T>, Serializable {
        private static final long serialVersionUID = 0;
        final s<T> delegate;
        volatile transient boolean initialized;

        @CheckForNull
        transient T value;

        MemoizingSupplier(s<T> r1) {
            this.delegate = (s) o.p(r1);
        }

        @Override // com.google.common.base.s
        @ParametricNullness
        public T get() {
            if (this.initialized == true) goto L16;
            monitor-enter(this);
        L12:
            th = move-exception;
            throw th;
        L6:
            if (this.initialized == true) goto L10;
            T r0 = this.delegate.get();     // Catch: Throwable -> L12
            this.value = r0;     // Catch: Throwable -> L12
            this.initialized = true;     // Catch: Throwable -> L12
            monitor-exit(this);     // Catch: Throwable -> L12
            return r0;
        L10:
            monitor-exit(this);     // Catch: Throwable -> L12
        L16:
            return (T) k.a(this.value);
        }

        public String toString() {
            if (this.initialized == false) goto L5;
            String r0 = String.valueOf(this.value);
            StringBuilder r2 = new StringBuilder(r0.length() + 25);
            r2.append("<supplier that returned ");
            r2.append(r0);
            r2.append(">");
            Object r1 = r2.toString();
        L6:
            String r3 = String.valueOf(r1);
            StringBuilder r4 = new StringBuilder(r3.length() + 19);
            r4.append("Suppliers.memoize(");
            r4.append(r3);
            r4.append(")");
            return r4.toString();
        L5:
            r1 = this.delegate;
            goto L6
        }
    }

    private static class SupplierComposition<F, T> implements s<T>, Serializable {
        private static final long serialVersionUID = 0;
        final g<? super F, T> function;
        final s<F> supplier;

        SupplierComposition(g<? super F, T> r1, s<F> r2) {
            this.function = (g) o.p(r1);
            this.supplier = (s) o.p(r2);
        }

        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof SupplierComposition) == false) goto L10;
            SupplierComposition r5 = (SupplierComposition) r4;
            if (this.function.equals(r5.function) == true) goto L7;
            return false;
        L7:
            if (this.supplier.equals(r5.supplier) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // com.google.common.base.s
        @ParametricNullness
        public T get() {
            return this.function.apply(this.supplier.get());
        }

        public int hashCode() {
            return l.b(new Object[]{this.function, this.supplier});
        }

        public String toString() {
            String r0 = String.valueOf(this.function);
            String r1 = String.valueOf(this.supplier);
            StringBuilder r3 = new StringBuilder((r0.length() + 21) + r1.length());
            r3.append("Suppliers.compose(");
            r3.append(r0);
            r3.append(", ");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    private static final enum SupplierFunctionImpl extends Enum<SupplierFunctionImpl> implements g {
        private static final /* synthetic */ SupplierFunctionImpl[] $VALUES = null;
        public static final SupplierFunctionImpl INSTANCE = null;

        private static /* synthetic */ SupplierFunctionImpl[] $values() {
            return new SupplierFunctionImpl[]{INSTANCE};
        }

        static {
            INSTANCE = new SupplierFunctionImpl("INSTANCE", 0);
            $VALUES = $values();
        }

        private SupplierFunctionImpl(String r1, int r2) {
            super(r1, r2);
        }

        public static SupplierFunctionImpl valueOf(String r1) {
            return (SupplierFunctionImpl) Enum.valueOf(SupplierFunctionImpl.class, r1);
        }

        public static SupplierFunctionImpl[] values() {
            return (SupplierFunctionImpl[]) $VALUES.clone();
        }

        @CheckForNull
        public Object apply(s<Object> r1) {
            return r1.get();
        }

        @Override // com.google.common.base.g
        @CheckForNull
        public /* bridge */ /* synthetic */ Object apply(Object r1) {
            return apply((s) r1);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }

    private static class SupplierOfInstance<T> implements s<T>, Serializable {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        final T instance;

        SupplierOfInstance(@ParametricNullness T r1) {
            this.instance = r1;
        }

        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof SupplierOfInstance) == true) goto L5;
            return false;
        L5:
            return l.a(this.instance, ((SupplierOfInstance) r2).instance);
        }

        @Override // com.google.common.base.s
        @ParametricNullness
        public T get() {
            return this.instance;
        }

        public int hashCode() {
            return l.b(new Object[]{this.instance});
        }

        public String toString() {
            String r0 = String.valueOf(this.instance);
            StringBuilder r2 = new StringBuilder(r0.length() + 22);
            r2.append("Suppliers.ofInstance(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    private static class ThreadSafeSupplier<T> implements s<T>, Serializable {
        private static final long serialVersionUID = 0;
        final s<T> delegate;

        ThreadSafeSupplier(s<T> r1) {
            this.delegate = (s) o.p(r1);
        }

        @Override // com.google.common.base.s
        @ParametricNullness
        public T get() {
            s<T> r0 = this.delegate;
            monitor-enter(r0);
            T r1 = this.delegate.get();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public String toString() {
            String r0 = String.valueOf(this.delegate);
            StringBuilder r2 = new StringBuilder(r0.length() + 32);
            r2.append("Suppliers.synchronizedSupplier(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    public static <T> s<T> a(@ParametricNullness T r1) {
        return new SupplierOfInstance(r1);
    }
}
