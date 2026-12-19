package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes12.dex */
abstract class b extends c {
    final ArrayList<c> a;
    int b;

    static final class a extends b {
        a(Collection<c> r1) {
            super(r1);
        }

        a(c... r1) {
            this(Arrays.asList(r1));
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r4, Element r5) {
            int r1 = 0;
        L4:
            if (r1 >= this.b) goto L9;
            if (this.a.get(r1).a(r4, r5) == false) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return false;
        L9:
            return true;
        }

        public String toString() {
            return org.jsoup.internal.b.j(this.a, " ");
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.b$b, reason: collision with other inner class name */
    static final class C2829b extends b {
        C2829b() {
        }

        C2829b(Collection<c> r3) {
            if (this.b <= 1) goto L5;
            this.a.add(new a(r3));
        L6:
            d();
            return;
        L5:
            this.a.addAll(r3);
            goto L6
        }

        C2829b(c... r1) {
            this(Arrays.asList(r1));
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r4, Element r5) {
            int r1 = 0;
        L4:
            if (r1 >= this.b) goto L10;
            if (this.a.get(r1).a(r4, r5) == true) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        public void e(c r2) {
            this.a.add(r2);
            d();
        }

        public String toString() {
            return org.jsoup.internal.b.j(this.a, ", ");
        }
    }

    b() {
        this.a = new ArrayList();
    }

    b(Collection<c> r2) {
        this();
        this.a.addAll(r2);
        d();
    }

    void b(c r3) {
        this.a.set(this.b - 1, r3);
    }

    c c() {
        int r0 = this.b;
        if (r0 > 0) goto L7;
        return null;
    L7:
        return this.a.get(r0 - 1);
    }

    void d() {
        this.b = this.a.size();
    }
}
