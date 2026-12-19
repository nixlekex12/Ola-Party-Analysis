package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class f {
    final io.objectbox.flatbuffers.b a;
    final List<Integer> b;
    long c;
    Integer d;
    Long e;
    Integer f;
    Long g;
    Integer h;
    Long i;

    public class a {
        final String a;
        final List<Integer> b;
        final List<Integer> c;
        Integer d;
        Long e;
        Integer f;
        Integer g;
        Long h;
        b i;
        boolean j;
        final /* synthetic */ f k;

        a(f r1, String r2) {
            this.k = r1;
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.a = r2;
        }

        private void b() {
            if (this.j == true) goto L6;
            return;
        L6:
            throw new IllegalStateException("Already finished");
        }

        void a() {
            b r0 = this.i;
            if (r0 == null) goto L6;
            this.b.add(Integer.valueOf(r0.b()));
            this.i = null;
            return;
        }

        public f c() {
            b();
            a();
            this.j = true;
            int r0 = this.k.a.n(this.a);
            int r1 = this.k.b(this.b);
            if (this.c.isEmpty() == false) goto L5;
            int r2 = 0;
        L6:
            io.objectbox.model.d.h(this.k.a);
            io.objectbox.model.d.d(this.k.a, r0);
            io.objectbox.model.d.e(this.k.a, r1);
            if (r2 == 0) goto L9;
            io.objectbox.model.d.f(this.k.a, r2);
        L9:
            Integer r3 = this.d;
            if (r3 != null) goto L12;
        L14:
            Integer r4 = this.g;
            if (r4 == null) goto L17;
            io.objectbox.model.d.c(this.k.a, io.objectbox.model.b.a(this.k.a, r4.intValue(), this.h.longValue()));
        L17:
            Integer r5 = this.f;
            if (r5 == null) goto L20;
            io.objectbox.model.d.a(this.k.a, r5.intValue());
        L20:
            f r6 = this.k;
            r6.b.add(Integer.valueOf(io.objectbox.model.d.g(r6.a)));
            return this.k;
        L12:
            if (this.e == null) goto L14;
            io.objectbox.model.d.b(this.k.a, io.objectbox.model.b.a(this.k.a, r3.intValue(), this.e.longValue()));
            goto L14
        L5:
            r2 = this.k.b(this.c);
            goto L6
        }

        public a d(int r1) {
            this.f = Integer.valueOf(r1);
            return this;
        }

        public a e(int r1, long r2) {
            b();
            this.d = Integer.valueOf(r1);
            this.e = Long.valueOf(r2);
            return this;
        }

        public a f(int r1, long r2) {
            b();
            this.g = Integer.valueOf(r1);
            this.h = Long.valueOf(r2);
            return this;
        }

        public b g(String r2, int r3) {
            return h(r2, null, r3);
        }

        public b h(String r2, @Nullable String r3, int r4) {
            return i(r2, r3, null, r4);
        }

        public b i(String r8, @Nullable String r9, @Nullable String r10, int r11) {
            b();
            a();
            b r6 = new b(this.k, r8, r9, r10, r11);
            this.i = r6;
            return r6;
        }
    }

    public class b {
        private final int a;
        private final int b;
        private final int c;
        private final int d;
        private int e;
        boolean f;
        private int g;
        private int h;
        private long i;
        private int j;
        private long k;
        private int l;
        final /* synthetic */ f m;

        b(f r1, @Nullable String r2, @Nullable String r3, String r4, int r5) {
            this.m = r1;
            this.a = r5;
            this.c = r1.a.n(r2);
            int r6 = 0;
            if (r3 == null) goto L5;
            int r7 = r1.a.n(r3);
        L6:
            this.d = r7;
            if (r4 == null) goto L9;
            r6 = r1.a.n(r4);
        L9:
            this.b = r6;
            return;
        L5:
            r7 = 0;
            goto L6
        }

        private void a() {
            if (this.f == true) goto L6;
            return;
        L6:
            throw new IllegalStateException("Already finished");
        }

        public int b() {
            a();
            this.f = true;
            io.objectbox.model.e.k(this.m.a);
            io.objectbox.model.e.e(this.m.a, this.c);
            int r0 = this.d;
            if (r0 == 0) goto L5;
            io.objectbox.model.e.g(this.m.a, r0);
        L5:
            int r1 = this.b;
            if (r1 == 0) goto L8;
            io.objectbox.model.e.i(this.m.a, r1);
        L8:
            int r2 = this.e;
            if (r2 == 0) goto L11;
            io.objectbox.model.e.f(this.m.a, r2);
        L11:
            int r3 = this.h;
            if (r3 == 0) goto L14;
            io.objectbox.model.e.b(this.m.a, io.objectbox.model.b.a(this.m.a, r3, this.i));
        L14:
            int r4 = this.j;
            if (r4 == 0) goto L17;
            io.objectbox.model.e.c(this.m.a, io.objectbox.model.b.a(this.m.a, r4, this.k));
        L17:
            int r5 = this.l;
            if (r5 <= 0) goto L20;
            io.objectbox.model.e.d(this.m.a, r5);
        L20:
            io.objectbox.model.e.h(this.m.a, this.a);
            int r6 = this.g;
            if (r6 == 0) goto L24;
            io.objectbox.model.e.a(this.m.a, r6);
        L24:
            return io.objectbox.model.e.j(this.m.a);
        }

        public b c(int r1) {
            a();
            this.g = r1;
            return this;
        }

        public b d(int r1, long r2) {
            a();
            this.h = r1;
            this.i = r2;
            return this;
        }

        public b e(int r1, long r2) {
            a();
            this.j = r1;
            this.k = r2;
            return this;
        }

        public b f(String r2) {
            a();
            this.e = this.m.a.n(r2);
            return this;
        }
    }

    public f() {
        this.a = new io.objectbox.flatbuffers.b();
        this.b = new ArrayList();
        this.c = 1;
    }

    public byte[] a() {
        int r0 = this.a.n("default");
        int r1 = b(this.b);
        io.objectbox.model.c.i(this.a);
        io.objectbox.model.c.f(this.a, r0);
        io.objectbox.model.c.e(this.a, 2);
        io.objectbox.model.c.g(this.a, 1);
        io.objectbox.model.c.a(this.a, r1);
        Integer r2 = this.d;
        if (r2 == null) goto L5;
        io.objectbox.model.c.b(this.a, io.objectbox.model.b.a(this.a, r2.intValue(), this.e.longValue()));
    L5:
        Integer r3 = this.f;
        if (r3 == null) goto L8;
        io.objectbox.model.c.c(this.a, io.objectbox.model.b.a(this.a, r3.intValue(), this.g.longValue()));
    L8:
        Integer r4 = this.h;
        if (r4 == null) goto L11;
        io.objectbox.model.c.d(this.a, io.objectbox.model.b.a(this.a, r4.intValue(), this.i.longValue()));
    L11:
        this.a.r(io.objectbox.model.c.h(this.a));
        return this.a.F();
    }

    int b(List<Integer> r4) {
        int[] r0 = new int[r4.size()];
        int r1 = 0;
    L4:
        if (r1 >= r4.size()) goto L7;
        r0[r1] = r4.get(r1).intValue();
        r1 = r1 + 1;
        goto L4
    L7:
        return this.a.o(r0);
    }

    public a c(String r2) {
        return new a(this, r2);
    }

    public f d(int r1, long r2) {
        this.d = Integer.valueOf(r1);
        this.e = Long.valueOf(r2);
        return this;
    }

    public f e(int r1, long r2) {
        this.f = Integer.valueOf(r1);
        this.g = Long.valueOf(r2);
        return this;
    }

    public f f(int r1, long r2) {
        this.h = Integer.valueOf(r1);
        this.i = Long.valueOf(r2);
        return this;
    }
}
