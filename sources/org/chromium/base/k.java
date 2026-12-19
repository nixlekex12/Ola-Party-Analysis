package org.chromium.base;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes10.dex */
@NotThreadSafe
public class k<E> implements Iterable<E> {
    public final List<E> a;
    private int b;
    private int c;
    private boolean d;

    static /* synthetic */ class a {
    }

    private class b implements Iterator {
        private int a;
        private int b;
        private boolean c;
        final /* synthetic */ k d;

        private b(k r1) {
            this.d = r1;
            k.a(r1);
            this.a = k.b(r1);
        }

        /* synthetic */ b(k r1, a r2) {
            this(r1);
        }

        private void a() {
            if (this.c == true) goto L6;
            this.c = true;
            k.d(this.d);
            return;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int r0 = this.b;
        L4:
            if (r0 >= this.a) goto L9;
            if (k.c(this.d, r0) != null) goto L9;
            r0 = r0 + 1;
        L9:
            if (r0 >= this.a) goto L12;
            return true;
        L12:
            a();
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
        L2:
            int r0 = this.b;
            if (r0 >= this.a) goto L7;
            if (k.c(this.d, r0) != null) goto L7;
            this.b++;
        L7:
            int r1 = this.b;
            if (r1 >= this.a) goto L11;
            k r2 = this.d;
            this.b = r1 + 1;
            return (E) k.c(r2, r1);
        L11:
            a();
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
    }

    public k() {
        this.a = new ArrayList();
    }

    static /* synthetic */ void a(k r0) {
        r0.j();
    }

    static /* synthetic */ int b(k r0) {
        return r0.f();
    }

    static /* synthetic */ Object c(k r0, int r1) {
        return r0.i(r1);
    }

    static /* synthetic */ void d(k r0) {
        r0.h();
    }

    private int f() {
        return this.a.size();
    }

    private void g() {
        int r0 = this.a.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (this.a.get(r0) != null) goto L7;
        this.a.remove(r0);
    L7:
        r0 = r0 - 1;
        goto L3
    }

    private void h() {
        int r0 = this.b - 1;
        this.b = r0;
        if (r0 <= 0) goto L6;
        return;
    L6:
        if (this.d == true) goto L8;
        return;
    L8:
        this.d = false;
        g();
    }

    private E i(int r2) {
        return this.a.get(r2);
    }

    private void j() {
        this.b++;
    }

    public void clear() {
        int r0 = 0;
        this.c = 0;
        if (this.b != 0) goto L6;
        this.a.clear();
        return;
    L6:
        int r1 = this.a.size();
        boolean r2 = this.d;
        if (r1 == 0) goto L9;
        boolean r3 = true;
    L10:
        this.d = r2 | r3;
    L11:
        if (r0 >= r1) goto L13;
        this.a.set(r0, null);
        r0 = r0 + 1;
        goto L11
    L13:
        return;
    L9:
        r3 = false;
        goto L10
    }

    public boolean e(E r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (this.a.contains(r2) == true) goto L10;
        this.a.add(r2);
        this.c++;
        return true;
    L10:
        return false;
    }

    public boolean isEmpty() {
        if (this.c != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        return new b(this, null);
    }

    public boolean k(E r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        int r5 = this.a.indexOf(r4);
        if (r5 != (-1)) goto L9;
        return false;
    L9:
        if (this.b != 0) goto L11;
        this.a.remove(r5);
    L12:
        this.c--;
        return true;
    L11:
        this.d = true;
        this.a.set(r5, null);
        goto L12
    }
}
