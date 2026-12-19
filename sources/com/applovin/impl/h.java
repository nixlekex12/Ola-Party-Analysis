package com.applovin.impl;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class h implements pf {
    private transient Set a;
    private transient Collection b;
    private transient Map c;

    class a extends AbstractCollection {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            return this.a.a(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.a.f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }
    }

    h() {
    }

    @Override // com.applovin.impl.pf
    public Map a() {
        Map r0 = this.c;
        if (r0 != null) goto L6;
        Map r1 = b();
        this.c = r1;
        return r1;
    L6:
        return r0;
    }

    public boolean a(Object r3) {
        Iterator r0 = a().values().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (((Collection) r0.next()).contains(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    abstract Map b();

    abstract Set c();

    abstract Collection d();

    public Set e() {
        Set r0 = this.a;
        if (r0 != null) goto L6;
        Set r1 = c();
        this.a = r1;
        return r1;
    L6:
        return r0;
    }

    public boolean equals(Object r1) {
        return sf.a(this, r1);
    }

    abstract Iterator f();

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a().toString();
    }

    @Override // com.applovin.impl.pf
    public Collection values() {
        Collection r0 = this.b;
        if (r0 != null) goto L6;
        Collection r1 = d();
        this.b = r1;
        return r1;
    L6:
        return r0;
    }
}
