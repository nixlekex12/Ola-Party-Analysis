package com.yy.hiyo.relation.base.friend.data;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    public static final class a implements List<com.yy.hiyo.relation.base.friend.data.a>, kotlin.jvm.internal.markers.a {
        private final /* synthetic */ List<com.yy.hiyo.relation.base.friend.data.a> a;

        a(List<com.yy.hiyo.relation.base.friend.data.a> r1) {
            this.a = r1;
        }

        public boolean a(@NotNull com.yy.hiyo.relation.base.friend.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "element");
            return this.a.contains(r2);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int r1, com.yy.hiyo.relation.base.friend.data.a r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int r1, Collection<? extends com.yy.hiyo.relation.base.friend.data.a> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends com.yy.hiyo.relation.base.friend.data.a> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @NotNull
        public com.yy.hiyo.relation.base.friend.data.a b(int r2) {
            return this.a.get(r2);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object r2) {
            if ((r2 instanceof com.yy.hiyo.relation.base.friend.data.a) == true) goto L7;
            return false;
        L7:
            return a((com.yy.hiyo.relation.base.friend.data.a) r2);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            return this.a.containsAll(r2);
        }

        public int d() {
            return this.a.size();
        }

        public int e(@NotNull com.yy.hiyo.relation.base.friend.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "element");
            return this.a.indexOf(r2);
        }

        public int f(@NotNull com.yy.hiyo.relation.base.friend.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "element");
            return this.a.lastIndexOf(r2);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ com.yy.hiyo.relation.base.friend.data.a get(int r1) {
            return b(r1);
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object r2) {
            if ((r2 instanceof com.yy.hiyo.relation.base.friend.data.a) == true) goto L7;
            return -1;
        L7:
            return e((com.yy.hiyo.relation.base.friend.data.a) r2);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<com.yy.hiyo.relation.base.friend.data.a> iterator() {
            return this.a.iterator();
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object r2) {
            if ((r2 instanceof com.yy.hiyo.relation.base.friend.data.a) == true) goto L7;
            return -1;
        L7:
            return f((com.yy.hiyo.relation.base.friend.data.a) r2);
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<com.yy.hiyo.relation.base.friend.data.a> listIterator() {
            return this.a.listIterator();
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<com.yy.hiyo.relation.base.friend.data.a> listIterator(int r2) {
            return this.a.listIterator(r2);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ com.yy.hiyo.relation.base.friend.data.a remove(int r2) {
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
        public void replaceAll(UnaryOperator<com.yy.hiyo.relation.base.friend.data.a> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<? extends Object> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ com.yy.hiyo.relation.base.friend.data.a set(int r1, com.yy.hiyo.relation.base.friend.data.a r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return d();
        }

        @Override // java.util.List
        public void sort(Comparator<? super com.yy.hiyo.relation.base.friend.data.a> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public List<com.yy.hiyo.relation.base.friend.data.a> subList(int r2, int r3) {
            return this.a.subList(r2, r3);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return q.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            return (T[]) q.b(this, r2);
        }
    }

    @NotNull
    public static final List<com.yy.hiyo.relation.base.friend.data.a> a(@NotNull FriendInfoList r1, @NotNull List<com.yy.hiyo.relation.base.friend.data.a> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "list");
        return new a(r2);
    }
}
