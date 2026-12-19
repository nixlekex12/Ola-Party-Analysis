package io.objectbox.flatbuffers;

import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class FlexBuffers {
    private static final io.objectbox.flatbuffers.d a = null;

    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String r1) {
            super(r1);
        }
    }

    public static class a extends g {
        static final a e = null;

        static {
            e = new a(FlexBuffers.a(), 1, 1);
        }

        a(io.objectbox.flatbuffers.d r1, int r2, int r3) {
            super(r1, r2, r3);
        }

        public static a c() {
            return e;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public StringBuilder a(StringBuilder r5) {
            r5.append('\"');
            r5.append(this.a.i(this.b, b()));
            r5.append('\"');
            return r5;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.g
        public /* bridge */ /* synthetic */ int b() {
            return super.b();
        }

        public byte[] d() {
            int r0 = b();
            byte[] r1 = new byte[r0];
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L5;
            r1[r2] = this.a.get(this.b + r2);
            r2 = r2 + 1;
            goto L3
        L5:
            return r1;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public String toString() {
            return this.a.i(this.b, b());
        }
    }

    public static class b extends e {
        private static final b d = null;

        static {
            d = new b(FlexBuffers.a(), 0, 0);
        }

        b(io.objectbox.flatbuffers.d r1, int r2, int r3) {
            super(r1, r2, r3);
        }

        static /* synthetic */ b b() {
            return d;
        }

        public static b c() {
            return d;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public StringBuilder a(StringBuilder r2) {
            r2.append(toString());
            return r2;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof b) == true) goto L5;
            return false;
        L5:
            b r5 = (b) r4;
            if (r5.b == this.b) goto L8;
            return false;
        L8:
            if (r5.c != this.c) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return this.b ^ this.c;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public String toString() {
            int r0 = this.b;
        L4:
            if (this.a.get(r0) == 0) goto L5;
            r0 = r0 + 1;
            goto L4
        L5:
            int r1 = this.b;
            io.objectbox.flatbuffers.d r2 = this.a;
            return r2.i(r1, r0 - r1);
        }
    }

    public static class c {
        private final h a;

        c(h r1) {
            this.a = r1;
        }

        public b a(int r4) {
            if (r4 >= b()) goto L5;
            h r0 = this.a;
            int r1 = r0.b + (r4 * r0.c);
            h r2 = this.a;
            io.objectbox.flatbuffers.d r3 = r2.a;
            return new b(r3, FlexBuffers.c(r3, r1, r2.c), 1);
        L5:
            return b.b();
        }

        public int b() {
            return this.a.b();
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append('[');
            int r1 = 0;
        L4:
            if (r1 >= this.a.b()) goto L9;
            this.a.d(r1).u(r0);
            if (r1 == (this.a.b() - 1)) goto L8;
            r0.append(", ");
        L8:
            r1 = r1 + 1;
            goto L4
        L9:
            r0.append("]");
            return r0.toString();
        }
    }

    public static class d extends j {
        private static final d g = null;
        private final byte[] f;

        static {
            g = new d(FlexBuffers.a(), 1, 1);
        }

        d(io.objectbox.flatbuffers.d r1, int r2, int r3) {
            super(r1, r2, r3);
            this.f = new byte[4];
        }

        public static d e() {
            return g;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.j, io.objectbox.flatbuffers.FlexBuffers.e
        public StringBuilder a(StringBuilder r6) {
            r6.append("{ ");
            c r0 = f();
            int r1 = b();
            j r2 = g();
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L8;
            r6.append('\"');
            r6.append(r0.a(r3).toString());
            r6.append("\" : ");
            r6.append(r2.d(r3).toString());
            if (r3 == (r1 - 1)) goto L7;
            r6.append(", ");
        L7:
            r3 = r3 + 1;
            goto L3
        L8:
            r6.append(" }");
            return r6;
        }

        public c f() {
            int r0 = this.b - (this.c * 3);
            io.objectbox.flatbuffers.d r3 = this.a;
            int r4 = FlexBuffers.c(r3, r0, this.c);
            io.objectbox.flatbuffers.d r5 = this.a;
            int r6 = this.c;
            return new c(new h(r3, r4, FlexBuffers.b(r5, r0 + r6, r6), 4));
        }

        public j g() {
            return new j(this.a, this.b, this.c);
        }
    }

    private static abstract class e {
        io.objectbox.flatbuffers.d a;
        int b;
        int c;

        e(io.objectbox.flatbuffers.d r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public abstract StringBuilder a(StringBuilder r1);

        public String toString() {
            return a(new StringBuilder(TJ.FLAG_FORCESSE3)).toString();
        }
    }

    public static class f {
        private static final f f = null;
        private io.objectbox.flatbuffers.d a;
        private int b;
        private int c;
        private int d;
        private int e;

        static {
            f = new f(FlexBuffers.a(), 0, 1, 0);
        }

        f(io.objectbox.flatbuffers.d r9, int r10, int r11, int r12) {
            this(r9, r10, r11, 1 << (r12 & 3), r12 >> 2);
        }

        f(io.objectbox.flatbuffers.d r1, int r2, int r3, int r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        static /* synthetic */ f a() {
            return f;
        }

        public a b() {
            if (m() == false) goto L5;
        L9:
            io.objectbox.flatbuffers.d r1 = this.a;
            return new a(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L5:
            if (s() == true) goto L9;
            return a.c();
        }

        public boolean c() {
            if (n() == false) goto L10;
            if (this.a.get(this.b) != 0) goto L14;
            return false;
        L14:
            return true;
        L10:
            if (j() != 0) goto L15;
            return false;
        L15:
            return true;
        }

        public double d() {
            int r0 = this.e;
            if (r0 != 3) goto L7;
            return FlexBuffers.e(this.a, this.b, this.c);
        L7:
            if (r0 == 1) goto L37;
            if (r0 == 2) goto L35;
            if (r0 == 5) goto L33;
            if (r0 != 6) goto L15;
            io.objectbox.flatbuffers.d r1 = this.a;
            return FlexBuffers.b(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L15:
            if (r0 != 7) goto L17;
            io.objectbox.flatbuffers.d r2 = this.a;
            return FlexBuffers.d(r2, FlexBuffers.c(r2, this.b, this.c), this.d);
        L17:
            if (r0 != 8) goto L19;
            io.objectbox.flatbuffers.d r3 = this.a;
            return FlexBuffers.e(r3, FlexBuffers.c(r3, this.b, this.c), this.d);
        L19:
            if (r0 == 10) goto L25;
            if (r0 == 26) goto L35;
            return 0.0d;
        L25:
            return k().b();
        L33:
            return Double.parseDouble(i());
        L35:
            return FlexBuffers.d(this.a, this.b, this.c);
        L37:
            return FlexBuffers.b(this.a, this.b, this.c);
        }

        public int e() {
            int r0 = this.e;
            if (r0 != 1) goto L7;
            return FlexBuffers.b(this.a, this.b, this.c);
        L7:
            if (r0 != 2) goto L9;
            io.objectbox.flatbuffers.d r1 = this.a;
            int r2 = this.b;
        L32:
            return (int) FlexBuffers.d(r1, r2, this.c);
        L9:
            if (r0 == 3) goto L38;
            if (r0 == 5) goto L36;
            if (r0 != 6) goto L15;
            io.objectbox.flatbuffers.d r3 = this.a;
            return FlexBuffers.b(r3, FlexBuffers.c(r3, this.b, this.c), this.d);
        L15:
            if (r0 != 7) goto L17;
            r1 = this.a;
            r2 = FlexBuffers.c(r1, this.b, this.c);
            goto L32
        L17:
            if (r0 != 8) goto L19;
            io.objectbox.flatbuffers.d r4 = this.a;
            return (int) FlexBuffers.e(r4, FlexBuffers.c(r4, this.b, this.c), this.d);
        L19:
            if (r0 == 10) goto L27;
            if (r0 == 26) goto L25;
            return 0;
        L25:
            return FlexBuffers.b(this.a, this.b, this.c);
        L27:
            return k().b();
        L36:
            return Integer.parseInt(i());
        L38:
            return (int) FlexBuffers.e(this.a, this.b, this.c);
        }

        public b f() {
            if (q() == false) goto L7;
            io.objectbox.flatbuffers.d r1 = this.a;
            return new b(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L7:
            return b.c();
        }

        public long g() {
            int r0 = this.e;
            if (r0 != 1) goto L7;
            return FlexBuffers.f(this.a, this.b, this.c);
        L7:
            if (r0 == 2) goto L39;
            if (r0 == 3) goto L37;
            if (r0 != 5) goto L13;
            return Long.parseLong(i());
        L35:
            return 0;
        L13:
            if (r0 != 6) goto L15;
            io.objectbox.flatbuffers.d r1 = this.a;
            return FlexBuffers.f(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L15:
            if (r0 != 7) goto L17;
            io.objectbox.flatbuffers.d r2 = this.a;
            return FlexBuffers.d(r2, FlexBuffers.c(r2, this.b, this.c), this.c);
        L17:
            if (r0 != 8) goto L19;
            io.objectbox.flatbuffers.d r3 = this.a;
            return (long) FlexBuffers.e(r3, FlexBuffers.c(r3, this.b, this.c), this.d);
        L19:
            if (r0 == 10) goto L26;
            if (r0 == 26) goto L24;
            return 0;
        L24:
            return FlexBuffers.b(this.a, this.b, this.c);
        L26:
            return k().b();
        L37:
            return (long) FlexBuffers.e(this.a, this.b, this.c);
        L39:
            return FlexBuffers.d(this.a, this.b, this.c);
        }

        public d h() {
            if (r() == false) goto L7;
            io.objectbox.flatbuffers.d r1 = this.a;
            return new d(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L7:
            return d.e();
        }

        public String i() {
            if (s() == false) goto L7;
            int r0 = FlexBuffers.c(this.a, this.b, this.c);
            io.objectbox.flatbuffers.d r1 = this.a;
            int r2 = this.d;
            int r3 = (int) FlexBuffers.d(r1, r0 - r2, r2);
            return this.a.i(r0, r3);
        L7:
            if (q() == false) goto L14;
            int r4 = FlexBuffers.c(this.a, this.b, this.d);
            int r5 = r4;
        L10:
            if (this.a.get(r5) == 0) goto L12;
            r5 = r5 + 1;
            goto L10
        L12:
            return this.a.i(r4, r5 - r4);
        L14:
            return "";
        }

        public long j() {
            int r0 = this.e;
            if (r0 != 2) goto L7;
            return FlexBuffers.d(this.a, this.b, this.c);
        L7:
            if (r0 == 1) goto L39;
            if (r0 == 3) goto L37;
            if (r0 == 10) goto L35;
            if (r0 == 26) goto L33;
            if (r0 == 5) goto L31;
            if (r0 != 6) goto L19;
            io.objectbox.flatbuffers.d r1 = this.a;
            return FlexBuffers.f(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L19:
            if (r0 != 7) goto L21;
            io.objectbox.flatbuffers.d r2 = this.a;
            return FlexBuffers.d(r2, FlexBuffers.c(r2, this.b, this.c), this.d);
        L21:
            if (r0 == 8) goto L24;
            return 0;
        L24:
            io.objectbox.flatbuffers.d r3 = this.a;
            return (long) FlexBuffers.e(r3, FlexBuffers.c(r3, this.b, this.c), this.c);
        L31:
            return Long.parseLong(i());
        L33:
            return FlexBuffers.b(this.a, this.b, this.c);
        L35:
            return k().b();
        L37:
            return (long) FlexBuffers.e(this.a, this.b, this.c);
        L39:
            return FlexBuffers.f(this.a, this.b, this.c);
        }

        public j k() {
            if (t() == false) goto L6;
            io.objectbox.flatbuffers.d r1 = this.a;
            return new j(r1, FlexBuffers.c(r1, this.b, this.c), this.d);
        L6:
            int r0 = this.e;
            if (r0 != 15) goto L11;
            io.objectbox.flatbuffers.d r2 = this.a;
            return new h(r2, FlexBuffers.c(r2, this.b, this.c), this.d, 4);
        L11:
            if (FlexBuffers.j(r0) == false) goto L15;
            io.objectbox.flatbuffers.d r3 = this.a;
            return new h(r3, FlexBuffers.c(r3, this.b, this.c), this.d, FlexBuffers.q(this.e));
        L15:
            return j.c();
        }

        public int l() {
            return this.e;
        }

        public boolean m() {
            if (this.e != 25) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean n() {
            if (this.e != 26) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean o() {
            int r0 = this.e;
            if (r0 != 3) goto L5;
        L8:
            return true;
        L5:
            if (r0 == 8) goto L8;
            return false;
        }

        public boolean p() {
            int r0 = this.e;
            if (r0 != 1) goto L5;
            return true;
        L5:
            if (r0 == 6) goto L10;
            return false;
        L10:
            return true;
        }

        public boolean q() {
            if (this.e != 4) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean r() {
            if (this.e != 9) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean s() {
            if (this.e != 5) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean t() {
            int r0 = this.e;
            if (r0 != 10) goto L5;
        L8:
            return true;
        L5:
            if (r0 == 9) goto L8;
            return false;
        }

        public String toString() {
            return u(new StringBuilder(TJ.FLAG_FORCESSE3)).toString();
        }

        StringBuilder u(StringBuilder r3) {
            int r0 = this.e;
            if (r0 != 36) goto L5;
        L29:
            r3.append(k());
            return r3;
        L5:
            switch(r0) {
                case 0: goto L27;
                case 1: goto L25;
                case 2: goto L23;
                case 3: goto L21;
                case 4: goto L19;
                case 5: goto L17;
                case 6: goto L25;
                case 7: goto L23;
                case 8: goto L21;
                case 9: goto L16;
                case 10: goto L14;
                case 11: goto L29;
                case 12: goto L29;
                case 13: goto L29;
                case 14: goto L29;
                case 15: goto L29;
                case 16: goto L12;
                case 17: goto L12;
                case 18: goto L12;
                case 19: goto L12;
                case 20: goto L12;
                case 21: goto L12;
                case 22: goto L12;
                case 23: goto L12;
                case 24: goto L12;
                case 25: goto L10;
                case 26: goto L7;
                default: goto L6;
            };
        L6:
            return r3;
        L7:
            r3.append(c());
            return r3;
        L17:
            r3.append('\"');
            r3.append(i());
            r3.append('\"');
            return r3;
        L19:
            b r1 = f();
            r3.append('\"');
            StringBuilder r4 = r1.a(r3);
            r4.append('\"');
            return r4;
        L21:
            r3.append(d());
            return r3;
        L23:
            r3.append(j());
            return r3;
        L25:
            r3.append(g());
            return r3;
        L27:
            r3.append("null");
            return r3;
        L10:
            return b().a(r3);
        L12:
            throw new FlexBufferException("not_implemented:" + this.e);
        L14:
            return k().a(r3);
        L16:
            return h().a(r3);
        }
    }

    private static abstract class g extends e {
        protected final int d;

        g(io.objectbox.flatbuffers.d r1, int r2, int r3) {
            super(r1, r2, r3);
            this.d = (int) FlexBuffers.d(this.a, r2 - r3, r3);
        }

        public int b() {
            return this.d;
        }
    }

    public static class h extends j {
        private static final h g = null;
        private final int f;

        static {
            g = new h(FlexBuffers.a(), 1, 1, 1);
        }

        h(io.objectbox.flatbuffers.d r1, int r2, int r3, int r4) {
            super(r1, r2, r3);
            this.f = r4;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.j
        public f d(int r8) {
            if (r8 >= b()) goto L5;
            int r3 = this.b + (r8 * this.c);
            return new f(this.a, r3, this.c, 1, this.f);
        L5:
            return f.a();
        }
    }

    static class i {
        static int a(byte r0) {
            return r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        static long b(int r4) {
            return ((long) r4) & 4294967295L;
        }

        static int c(short r1) {
            return r1 & 65535;
        }
    }

    public static class j extends g {
        private static final j e = null;

        static {
            e = new j(FlexBuffers.a(), 1, 1);
        }

        j(io.objectbox.flatbuffers.d r1, int r2, int r3) {
            super(r1, r2, r3);
        }

        public static j c() {
            return e;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public StringBuilder a(StringBuilder r4) {
            r4.append("[ ");
            int r0 = b();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            d(r1).u(r4);
            if (r1 == (r0 - 1)) goto L7;
            r4.append(", ");
        L7:
            r1 = r1 + 1;
            goto L3
        L8:
            r4.append(" ]");
            return r4;
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.g
        public /* bridge */ /* synthetic */ int b() {
            return super.b();
        }

        public f d(int r10) {
            long r0 = b();
            long r2 = r10;
            if (r2 >= r0) goto L5;
            int r1 = i.a(this.a.get((int) ((((long) this.b) + (r0 * ((long) this.c))) + r2)));
            return new f(this.a, this.b + (r10 * this.c), this.c, r1);
        L5:
            return f.a();
        }

        @Override // io.objectbox.flatbuffers.FlexBuffers.e
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    static {
        a = new io.objectbox.flatbuffers.a(new byte[]{0}, 1);
    }

    static /* synthetic */ io.objectbox.flatbuffers.d a() {
        return a;
    }

    static /* synthetic */ int b(io.objectbox.flatbuffers.d r0, int r1, int r2) {
        return m(r0, r1, r2);
    }

    static /* synthetic */ int c(io.objectbox.flatbuffers.d r0, int r1, int r2) {
        return h(r0, r1, r2);
    }

    static /* synthetic */ long d(io.objectbox.flatbuffers.d r0, int r1, int r2) {
        return o(r0, r1, r2);
    }

    static /* synthetic */ double e(io.objectbox.flatbuffers.d r0, int r1, int r2) {
        return l(r0, r1, r2);
    }

    static /* synthetic */ long f(io.objectbox.flatbuffers.d r0, int r1, int r2) {
        return n(r0, r1, r2);
    }

    public static f g(io.objectbox.flatbuffers.d r4) {
        int r0 = r4.d() - 1;
        byte r1 = r4.get(r0);
        int r2 = r0 - 1;
        return new f(r4, r2 - r1, r1, i.a(r4.get(r2)));
    }

    private static int h(io.objectbox.flatbuffers.d r2, int r3, int r4) {
        return (int) (((long) r3) - o(r2, r3, r4));
    }

    static boolean i(int r1) {
        if (r1 > 3) goto L5;
    L8:
        return true;
    L5:
        if (r1 == 26) goto L8;
        return false;
    }

    static boolean j(int r1) {
        if (r1 < 11) goto L7;
        if (r1 > 15) goto L7;
    L8:
        return true;
    L7:
        if (r1 == 36) goto L8;
        return false;
    }

    static boolean k(int r2) {
        if (r2 < 1) goto L7;
        if (r2 > 4) goto L7;
        return true;
    L7:
        if (r2 == 26) goto L12;
        return false;
    L12:
        return true;
    }

    private static double l(io.objectbox.flatbuffers.d r1, int r2, int r3) {
        if (r3 == 4) goto L11;
        if (r3 == 8) goto L9;
        return -1.0d;
    L9:
        return r1.getDouble(r2);
    L11:
        return r1.getFloat(r2);
    }

    private static int m(io.objectbox.flatbuffers.d r0, int r1, int r2) {
        return (int) n(r0, r1, r2);
    }

    private static long n(io.objectbox.flatbuffers.d r1, int r2, int r3) {
        if (r3 != 1) goto L5;
        int r4 = r1.get(r2);
    L16:
        return r4;
    L5:
        if (r3 != 2) goto L7;
        r4 = r1.getShort(r2);
        goto L16
    L7:
        if (r3 != 4) goto L9;
        r4 = r1.getInt(r2);
        goto L16
    L9:
        if (r3 == 8) goto L13;
        return -1;
    L13:
        return r1.getLong(r2);
    }

    private static long o(io.objectbox.flatbuffers.d r1, int r2, int r3) {
        if (r3 == 1) goto L19;
        if (r3 == 2) goto L17;
        if (r3 == 4) goto L15;
        if (r3 == 8) goto L13;
        return -1;
    L13:
        return r1.getLong(r2);
    L15:
        return i.b(r1.getInt(r2));
    L17:
        return i.c(r1.getShort(r2));
    L19:
        return i.a(r1.get(r2));
    }

    static int p(int r1, int r2) {
        if (r2 == 0) goto L18;
        if (r2 == 2) goto L16;
        if (r2 == 3) goto L14;
        if (r2 == 4) goto L12;
        return 0;
    L12:
        return (r1 - 1) + 22;
    L14:
        return (r1 - 1) + 19;
    L16:
        return (r1 - 1) + 16;
    L18:
        return (r1 - 1) + 11;
    }

    static int q(int r0) {
        return (r0 - 11) + 1;
    }
}
