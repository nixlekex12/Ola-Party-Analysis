package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends k implements Iterable<k> {
    private final List<k> a;

    public h() {
        this.a = new ArrayList();
    }

    @Override // com.google.gson.k
    public boolean a() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).a();
    L7:
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public float b() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).b();
    L7:
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public int c() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).c();
    L7:
        throw new IllegalStateException();
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r2 instanceof h) == true) goto L6;
    L8:
        return false;
    L6:
        if (((h) r2).a.equals(this.a) == false) goto L8;
        goto L8
    }

    @Override // com.google.gson.k
    public String g() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).g();
    L7:
        throw new IllegalStateException();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<k> iterator() {
        return this.a.iterator();
    }

    public void l(k r2) {
        if (r2 != null) goto L4;
        r2 = l.a;
    L4:
        this.a.add(r2);
    }

    public k m(int r2) {
        return this.a.get(r2);
    }

    public int size() {
        return this.a.size();
    }
}
