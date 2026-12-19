package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class l1 extends AbstractList<String> implements c0, RandomAccess {
    private final c0 list;

    class a implements ListIterator<String> {
        ListIterator<String> iter;
        final /* synthetic */ l1 this$0;
        final /* synthetic */ int val$index;

        a(l1 r1, int r2) {
            this.this$0 = r1;
            this.val$index = r2;
            this.iter = l1.access$000(r1).listIterator(r2);
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(String r1) {
            add2(r1);
        }

        /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
        public void add2(String r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.iter.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public String next() {
            return this.iter.next();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.iter.nextIndex();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ String previous() {
            return previous2();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: previous, reason: avoid collision after fix types in other method */
        public String previous2() {
            return this.iter.previous();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.iter.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(String r1) {
            set2(r1);
        }

        /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
        public void set2(String r1) {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {
        Iterator<String> iter;
        final /* synthetic */ l1 this$0;

        b(l1 r1) {
            this.this$0 = r1;
            this.iter = l1.access$000(r1).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ String next() {
            return next2();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
        public String next2() {
            return this.iter.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public l1(c0 r1) {
        this.list = r1;
    }

    static /* synthetic */ c0 access$000(l1 r0) {
        return r0.list;
    }

    @Override // com.google.protobuf.c0
    public void add(ByteString r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.c0
    public void add(byte[] r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.c0
    public boolean addAllByteArray(Collection<byte[]> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.c0
    public boolean addAllByteString(Collection<? extends ByteString> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.c0
    public List<byte[]> asByteArrayList() {
        return Collections.unmodifiableList(this.list.asByteArrayList());
    }

    @Override // com.google.protobuf.c0, com.google.protobuf.z0
    public List<ByteString> asByteStringList() {
        return Collections.unmodifiableList(this.list.asByteStringList());
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int r2) {
        return this.list.get(r2);
    }

    @Override // com.google.protobuf.c0
    public byte[] getByteArray(int r2) {
        return this.list.getByteArray(r2);
    }

    @Override // com.google.protobuf.c0
    public ByteString getByteString(int r2) {
        return this.list.getByteString(r2);
    }

    @Override // com.google.protobuf.c0
    public Object getRaw(int r2) {
        return this.list.getRaw(r2);
    }

    @Override // com.google.protobuf.c0
    public List<?> getUnderlyingElements() {
        return this.list.getUnderlyingElements();
    }

    @Override // com.google.protobuf.c0
    public c0 getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int r2) {
        return new a(this, r2);
    }

    @Override // com.google.protobuf.c0
    public void mergeFrom(c0 r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.c0
    public void set(int r1, ByteString r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.c0
    public void set(int r1, byte[] r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }
}
