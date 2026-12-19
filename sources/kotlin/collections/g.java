package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class g<E> extends AbstractCollection<E> implements Set<E> {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(@NotNull Set<?> r3, @NotNull Set<?> r4) {
            Intrinsics.checkNotNullParameter(r3, "c");
            Intrinsics.checkNotNullParameter(r4, "other");
            if (r3.size() == r4.size()) goto L7;
            return false;
        L7:
            return r3.containsAll(r4);
        }

        public final int b(@NotNull Collection<?> r4) {
            Intrinsics.checkNotNullParameter(r4, "c");
            Iterator<?> r5 = r4.iterator();
            int r1 = 0;
        L4:
            if (r5.hasNext() == false) goto L10;
            Object r2 = r5.next();
            if (r2 == null) goto L8;
            int r3 = r2.hashCode();
        L9:
            r1 = r1 + r3;
            goto L4
        L8:
            r3 = 0;
            goto L9
        L10:
            return r1;
        }
    }

    static {
        a = new a(null);
    }

    protected g() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof Set) == true) goto L10;
        return false;
    L10:
        return a.a(this, (Set) r2);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return a.b(this);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
