package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractIterator<T> implements Iterator<T> {
    private State a;

    @CheckForNull
    private T b;

    private static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State DONE = null;
        public static final State FAILED = null;
        public static final State NOT_READY = null;
        public static final State READY = null;

        private static /* synthetic */ State[] $values() {
            return new State[]{READY, NOT_READY, DONE, FAILED};
        }

        static {
            READY = new State("READY", 0);
            NOT_READY = new State("NOT_READY", 1);
            DONE = new State("DONE", 2);
            FAILED = new State("FAILED", 3);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[State.values().length];
            a = r0;
            r0[State.DONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[State.READY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    protected AbstractIterator() {
        this.a = State.NOT_READY;
    }

    private boolean c() {
        this.a = State.FAILED;
        this.b = a();
        if (this.a == State.DONE) goto L6;
        this.a = State.READY;
        return true;
    L6:
        return false;
    }

    @CheckForNull
    protected abstract T a();

    @CanIgnoreReturnValue
    @CheckForNull
    protected final T b() {
        this.a = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == State.FAILED) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        int r1 = a.a[this.a.ordinal()];
        if (r1 != 1) goto L9;
        return false;
    L9:
        if (r1 != 2) goto L11;
        return true;
    L11:
        return c();
    L5:
        r0 = false;
        goto L6
    }

    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        if (hasNext() == false) goto L7;
        this.a = State.NOT_READY;
        T r0 = (T) k.a(this.b);
        this.b = null;
        return r0;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
