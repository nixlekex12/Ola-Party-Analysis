package kotlinx.serialization.json;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable(with = c.class)
public final class b extends g implements List<g>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final List<g> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<b> serializer() {
            return c.a;
        }
    }

    static {
        Companion = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends g> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        super(null);
        this.a = r2;
    }

    public boolean a(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return this.a.contains(r2);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, g r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int r1, Collection<? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof g) == true) goto L7;
        return false;
    L7:
        return a((g) r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return this.a.containsAll(r2);
    }

    @NotNull
    public g d(int r2) {
        return this.a.get(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(@Nullable Object r2) {
        return Intrinsics.c(this.a, r2);
    }

    public int f() {
        return this.a.size();
    }

    public int g(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return this.a.indexOf(r2);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ g get(int r1) {
        return d(r1);
    }

    public int h(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return this.a.lastIndexOf(r2);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object r2) {
        if ((r2 instanceof g) == true) goto L7;
        return -1;
    L7:
        return g((g) r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<g> iterator() {
        return this.a.iterator();
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object r2) {
        if ((r2 instanceof g) == true) goto L7;
        return -1;
    L7:
        return h((g) r2);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<g> listIterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<g> listIterator(int r2) {
        return this.a.listIterator(r2);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ g remove(int r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ g set(int r1, g r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return f();
    }

    @Override // java.util.List
    public void sort(Comparator<? super g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<g> subList(int r2, int r3) {
        return this.a.subList(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.q.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) kotlin.jvm.internal.q.b(this, r2);
    }

    @NotNull
    public String toString() {
        return kotlin.collections.r.r0(this.a, ",", "[", "]", 0, null, null, 56, null);
    }
}
