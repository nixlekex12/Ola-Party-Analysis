package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    class a implements Iterable<T> {
        final /* synthetic */ Iterable a;

        /* JADX INFO: renamed from: com.google.common.base.Optional$a$a, reason: collision with other inner class name */
        class C0361a extends AbstractIterator<T> {
            private final Iterator<? extends Optional<? extends T>> c;
            final /* synthetic */ a d;

            C0361a(a r1) {
                this.d = r1;
                this.c = (Iterator) o.p(r1.a.iterator());
            }

            @Override // com.google.common.base.AbstractIterator
            @CheckForNull
            protected T a() {
            L3:
                if (this.c.hasNext() == false) goto L9;
                Optional<? extends T> r0 = this.c.next();
                if (r0.isPresent() == false) goto L3;
                return r0.get();
            L9:
                return b();
            }
        }

        a(Iterable r1) {
            this.a = r1;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0361a(this);
        }
    }

    Optional() {
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(@CheckForNull T r1) {
        if (r1 != null) goto L5;
        return absent();
    L5:
        return new Present(r1);
    }

    public static <T> Optional<T> of(T r1) {
        return new Present(o.p(r1));
    }

    @Beta
    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> r1) {
        o.p(r1);
        return new a(r1);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(@CheckForNull Object r1);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> r1);

    @Beta
    public abstract T or(s<? extends T> r1);

    public abstract T or(T r1);

    @CheckForNull
    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(g<? super T, V> r1);
}
