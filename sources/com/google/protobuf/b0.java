package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class b0 extends c<String> implements c0, RandomAccess {
    public static final c0 EMPTY = null;
    private static final b0 EMPTY_LIST = null;
    private final List<Object> list;

    private static class a extends AbstractList<byte[]> implements RandomAccess {
        private final b0 list;

        a(b0 r1) {
            this.list = r1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
            add(r1, (byte[]) r2);
        }

        public void add(int r2, byte[] r3) {
            b0.access$200(this.list, r2, r3);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int r2) {
            return this.list.getByteArray(r2);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object remove(int r1) {
            return remove(r1);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int r2) {
            String r3 = this.list.remove(r2);
            ((AbstractList) this).modCount++;
            return b0.access$100(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
            return set(r1, (byte[]) r2);
        }

        public byte[] set(int r2, byte[] r3) {
            Object r4 = b0.access$000(this.list, r2, r3);
            ((AbstractList) this).modCount++;
            return b0.access$100(r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }
    }

    private static class b extends AbstractList<ByteString> implements RandomAccess {
        private final b0 list;

        b(b0 r1) {
            this.list = r1;
        }

        public void add(int r2, ByteString r3) {
            b0.access$500(this.list, r2, r3);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
            add(r1, (ByteString) r2);
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString get(int r2) {
            return this.list.getByteString(r2);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString remove(int r2) {
            String r3 = this.list.remove(r2);
            ((AbstractList) this).modCount++;
            return b0.access$400(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object remove(int r1) {
            return remove(r1);
        }

        public ByteString set(int r2, ByteString r3) {
            Object r4 = b0.access$300(this.list, r2, r3);
            ((AbstractList) this).modCount++;
            return b0.access$400(r4);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
            return set(r1, (ByteString) r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }
    }

    static {
        b0 r0 = new b0();
        EMPTY_LIST = r0;
        r0.makeImmutable();
        EMPTY = r0;
    }

    public b0() {
        this(10);
    }

    public b0(int r2) {
        this(new ArrayList(r2));
    }

    public b0(c0 r3) {
        this.list = new ArrayList(r3.size());
        addAll(r3);
    }

    private b0(ArrayList<Object> r1) {
        this.list = r1;
    }

    public b0(List<String> r2) {
        this(new ArrayList(r2));
    }

    static /* synthetic */ Object access$000(b0 r0, int r1, byte[] r2) {
        return r0.setAndReturn(r1, r2);
    }

    static /* synthetic */ byte[] access$100(Object r0) {
        return asByteArray(r0);
    }

    static /* synthetic */ void access$200(b0 r0, int r1, byte[] r2) {
        r0.add(r1, r2);
    }

    static /* synthetic */ Object access$300(b0 r0, int r1, ByteString r2) {
        return r0.setAndReturn(r1, r2);
    }

    static /* synthetic */ ByteString access$400(Object r0) {
        return asByteString(r0);
    }

    static /* synthetic */ void access$500(b0 r0, int r1, ByteString r2) {
        r0.add(r1, r2);
    }

    private void add(int r2, ByteString r3) {
        ensureIsMutable();
        this.list.add(r2, r3);
        ((AbstractList) this).modCount++;
    }

    private void add(int r2, byte[] r3) {
        ensureIsMutable();
        this.list.add(r2, r3);
        ((AbstractList) this).modCount++;
    }

    private static byte[] asByteArray(Object r1) {
        if ((r1 instanceof byte[]) == false) goto L7;
        return (byte[]) r1;
    L7:
        if ((r1 instanceof String) == false) goto L11;
        return x.toByteArray((String) r1);
    L11:
        return ((ByteString) r1).toByteArray();
    }

    private static ByteString asByteString(Object r1) {
        if ((r1 instanceof ByteString) == false) goto L7;
        return (ByteString) r1;
    L7:
        if ((r1 instanceof String) == false) goto L11;
        return ByteString.copyFromUtf8((String) r1);
    L11:
        return ByteString.copyFrom((byte[]) r1);
    }

    private static String asString(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        if ((r1 instanceof ByteString) == false) goto L11;
        return ((ByteString) r1).toStringUtf8();
    L11:
        return x.toStringUtf8((byte[]) r1);
    }

    static b0 emptyList() {
        return EMPTY_LIST;
    }

    private Object setAndReturn(int r2, ByteString r3) {
        ensureIsMutable();
        return this.list.set(r2, r3);
    }

    private Object setAndReturn(int r2, byte[] r3) {
        ensureIsMutable();
        return this.list.set(r2, r3);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
        add(r1, (String) r2);
    }

    public void add(int r2, String r3) {
        ensureIsMutable();
        this.list.add(r2, r3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c0
    public void add(ByteString r2) {
        ensureIsMutable();
        this.list.add(r2);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c0
    public void add(byte[] r2) {
        ensureIsMutable();
        this.list.add(r2);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return super.add(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int r2, Collection<? extends String> r3) {
        ensureIsMutable();
        if ((r3 instanceof c0) == false) goto L5;
        r3 = ((c0) r3).getUnderlyingElements();
    L5:
        boolean r4 = this.list.addAll(r2, r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> r2) {
        return addAll(size(), r2);
    }

    @Override // com.google.protobuf.c0
    public boolean addAllByteArray(Collection<byte[]> r2) {
        ensureIsMutable();
        boolean r3 = this.list.addAll(r2);
        ((AbstractList) this).modCount++;
        return r3;
    }

    @Override // com.google.protobuf.c0
    public boolean addAllByteString(Collection<? extends ByteString> r2) {
        ensureIsMutable();
        boolean r3 = this.list.addAll(r2);
        ((AbstractList) this).modCount++;
        return r3;
    }

    @Override // com.google.protobuf.c0
    public List<byte[]> asByteArrayList() {
        return new a(this);
    }

    @Override // com.google.protobuf.c0, com.google.protobuf.z0
    public List<ByteString> asByteStringList() {
        return new b(this);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ensureIsMutable();
        this.list.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object r1) {
        return super.equals(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int r3) {
        Object r0 = this.list.get(r3);
        if ((r0 instanceof String) == false) goto L7;
        return (String) r0;
    L7:
        if ((r0 instanceof ByteString) == false) goto L12;
        ByteString r1 = (ByteString) r0;
        String r2 = r1.toStringUtf8();
        if (r1.isValidUtf8() == false) goto L11;
        this.list.set(r3, r2);
    L11:
        return r2;
    L12:
        byte[] r4 = (byte[]) r0;
        String r5 = x.toStringUtf8(r4);
        if (x.isValidUtf8(r4) == false) goto L15;
        this.list.set(r3, r5);
    L15:
        return r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.c0
    public byte[] getByteArray(int r3) {
        Object r0 = this.list.get(r3);
        byte[] r1 = asByteArray(r0);
        if (r1 == r0) goto L5;
        this.list.set(r3, r1);
    L5:
        return r1;
    }

    @Override // com.google.protobuf.c0
    public ByteString getByteString(int r3) {
        Object r0 = this.list.get(r3);
        ByteString r1 = asByteString(r0);
        if (r1 == r0) goto L5;
        this.list.set(r3, r1);
    L5:
        return r1;
    }

    @Override // com.google.protobuf.c0
    public Object getRaw(int r2) {
        return this.list.get(r2);
    }

    @Override // com.google.protobuf.c0
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.list);
    }

    @Override // com.google.protobuf.c0
    public c0 getUnmodifiableView() {
        if (isModifiable() == true) goto L5;
        return this;
    L5:
        return new l1(this);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.protobuf.c0
    public void mergeFrom(c0 r4) {
        ensureIsMutable();
        Iterator<?> r5 = r4.getUnderlyingElements().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Object r0 = r5.next();
        if ((r0 instanceof byte[]) == true) goto L7;
        this.list.add(r0);
        goto L4
    L7:
        byte[] r1 = (byte[]) r0;
        this.list.add(Arrays.copyOf(r1, r1.length));
        goto L4
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public b0 mutableCopyWithCapacity(int r2) {
        if (r2 < size()) goto L7;
        ArrayList r0 = new ArrayList(r2);
        r0.addAll(this.list);
        return new b0(r0);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public /* bridge */ /* synthetic */ x.i mutableCopyWithCapacity(int r1) {
        return mutableCopyWithCapacity(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r1) {
        return remove(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public String remove(int r2) {
        ensureIsMutable();
        Object r3 = this.list.remove(r2);
        ((AbstractList) this).modCount++;
        return asString(r3);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object r1) {
        return super.remove(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection r1) {
        return super.removeAll(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection r1) {
        return super.retainAll(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
        return set(r1, (String) r2);
    }

    public String set(int r2, String r3) {
        ensureIsMutable();
        return asString(this.list.set(r2, r3));
    }

    @Override // com.google.protobuf.c0
    public void set(int r1, ByteString r2) {
        setAndReturn(r1, r2);
    }

    @Override // com.google.protobuf.c0
    public void set(int r1, byte[] r2) {
        setAndReturn(r1, r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }
}
