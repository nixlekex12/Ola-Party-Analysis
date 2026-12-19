package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a<T> implements Iterator<T>, kotlin.jvm.internal.markers.a {

    @NotNull
    private State a;

    @Nullable
    private T b;

    /* JADX INFO: renamed from: kotlin.collections.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C2787a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[State.values().length];
            r0[State.Done.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[State.Ready.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public a() {
        this.a = State.NotReady;
    }

    private final boolean e() {
        this.a = State.Failed;
        a();
        if (this.a != State.Ready) goto L5;
        return true;
    L5:
        return false;
    }

    protected abstract void a();

    protected final void b() {
        this.a = State.Done;
    }

    protected final void d(T r1) {
        this.b = r1;
        this.a = State.Ready;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        State r0 = this.a;
        if (r0 == State.Failed) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L15;
        int r2 = C2787a.a[r0.ordinal()];
        if (r2 != 1) goto L10;
        return false;
    L10:
        if (r2 != 2) goto L17;
        return true;
    L17:
        return e();
    L15:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r1 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext() == false) goto L7;
        this.a = State.NotReady;
        return this.b;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
