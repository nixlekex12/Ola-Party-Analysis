package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class z extends a0 {
    private final m0 defaultInstance;

    static /* synthetic */ class a {
    }

    static class b<K> implements Map.Entry<K, Object> {
        private Map.Entry<K, z> entry;

        private b(Map.Entry<K, z> r1) {
            this.entry = r1;
        }

        /* synthetic */ b(Map.Entry r1, a r2) {
            this(r1);
        }

        public z getField() {
            return this.entry.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.entry.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            z r0 = this.entry.getValue();
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r2) {
            if ((r2 instanceof m0) == false) goto L7;
            return this.entry.getValue().setValue((m0) r2);
        L7:
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    static class c<K> implements Iterator<Map.Entry<K, Object>> {
        private Iterator<Map.Entry<K, Object>> iterator;

        public c(Iterator<Map.Entry<K, Object>> r1) {
            this.iterator = r1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> r0 = this.iterator.next();
            if ((r0.getValue() instanceof z) == true) goto L5;
            return r0;
        L5:
            return new b(r0, null);
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }
    }

    public z(m0 r1, o r2, ByteString r3) {
        super(r2, r3);
        this.defaultInstance = r1;
    }

    @Override // com.google.protobuf.a0
    public boolean containsDefaultInstance() {
        if (super.containsDefaultInstance() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.value == this.defaultInstance) goto L8;
        return false;
    }

    @Override // com.google.protobuf.a0
    public boolean equals(Object r2) {
        return getValue().equals(r2);
    }

    public m0 getValue() {
        return getValue(this.defaultInstance);
    }

    @Override // com.google.protobuf.a0
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
