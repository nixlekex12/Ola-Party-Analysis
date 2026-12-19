package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public interface ej {

    public static final class a {
        public final gj a;
        public final gj b;

        public a(gj r1) {
            this(r1, r1);
        }

        public a(gj r1, gj r2) {
            this.a = (gj) a1.a(r1);
            this.b = (gj) a1.a(r2);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (a.class != r5.getClass()) goto L17;
            a r6 = (a) r5;
            if (this.a.equals(r6.a) == true) goto L13;
        L15:
            return false;
        L13:
            if (this.b.equals(r6.b) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append("[");
            r0.append(this.a);
            if (this.a.equals(this.b) == false) goto L5;
            String r1 = "";
        L6:
            r0.append(r1);
            r0.append("]");
            return r0.toString();
        L5:
            r1 = ", " + this.b;
            goto L6
        }
    }

    public static class b implements ej {
        private final long a;
        private final a b;

        public b(long r3) {
            this(r3, 0);
        }

        public b(long r3, long r5) {
            this.a = r3;
            if (r5 != 0) goto L5;
            gj r4 = gj.c;
        L6:
            this.b = new a(r4);
            return;
        L5:
            r4 = new gj(0, r5);
            goto L6
        }

        @Override // com.applovin.impl.ej
        public a b(long r1) {
            return this.b;
        }

        @Override // com.applovin.impl.ej
        public boolean b() {
            return false;
        }

        @Override // com.applovin.impl.ej
        public long d() {
            return this.a;
        }
    }

    a b(long r1);

    boolean b();

    long d();
}
