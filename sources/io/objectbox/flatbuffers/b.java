package io.objectbox.flatbuffers;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    ByteBuffer a;
    int b;
    int c;
    int[] d;
    int e;
    boolean f;
    boolean g;
    int h;
    int[] i;
    int j;
    int k;
    boolean l;
    a m;
    final Utf8 n;

    public static abstract class a {
        public a() {
        }

        public abstract ByteBuffer a(int r1);

        public void b(ByteBuffer r1) {
        }
    }

    /* JADX INFO: renamed from: io.objectbox.flatbuffers.b$b, reason: collision with other inner class name */
    public static final class C2743b extends a {
        public static final C2743b a = null;

        static {
            a = new C2743b();
        }

        public C2743b() {
        }

        @Override // io.objectbox.flatbuffers.b.a
        public ByteBuffer a(int r2) {
            return ByteBuffer.allocate(r2).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    static {
    }

    public b() {
        this(Segment.SHARE_MINIMUM);
    }

    public b(int r4) {
        this(r4, C2743b.a, null, Utf8.c());
    }

    public b(int r2, a r3, ByteBuffer r4, Utf8 r5) {
        this.c = 1;
        this.i = new int[16];
        if (r2 > 0) goto L5;
        r2 = Segment.SHARE_MINIMUM;
    L5:
        this.m = r3;
        if (r4 == null) goto L8;
        this.a = r4;
        r4.clear();
        this.a.order(ByteOrder.LITTLE_ENDIAN);
    L9:
        this.n = r5;
        this.b = this.a.capacity();
        return;
    L8:
        this.a = r3.a(r2);
        goto L9
    }

    static ByteBuffer v(ByteBuffer r3, a r4) {
        int r0 = r3.capacity();
        if (r0 != 0) goto L5;
        int r1 = Segment.SHARE_MINIMUM;
    L11:
        r3.position(0);
        ByteBuffer r5 = r4.a(r1);
        r5.position(r5.clear().capacity() - r0);
        r5.put(r3);
        return r5;
    L5:
        r1 = 2147483639;
        if (r0 == 2147483639) goto L14;
        if (((-1073741824) & r0) != 0) goto L11;
        r1 = r0 << 1;
        goto L11
    L14:
        throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
    }

    public void A(boolean r3) {
        ByteBuffer r0 = this.a;
        int r1 = this.b - 1;
        this.b = r1;
        r0.put(r1, r3 ? 1 : 0);
    }

    public void B(byte r3) {
        ByteBuffer r0 = this.a;
        int r1 = this.b - 1;
        this.b = r1;
        r0.put(r1, r3);
    }

    public void C(int r3) {
        ByteBuffer r0 = this.a;
        int r1 = this.b - 4;
        this.b = r1;
        r0.putInt(r1, r3);
    }

    public void D(long r3) {
        ByteBuffer r0 = this.a;
        int r1 = this.b - 8;
        this.b = r1;
        r0.putLong(r1, r3);
    }

    public void E(short r3) {
        ByteBuffer r0 = this.a;
        int r1 = this.b - 2;
        this.b = r1;
        r0.putShort(r1, r3);
    }

    public byte[] F() {
        return G(this.b, this.a.capacity() - this.b);
    }

    public byte[] G(int r2, int r3) {
        t();
        byte[] r4 = new byte[r3];
        this.a.position(r2);
        this.a.get(r4);
        return r4;
    }

    public void H(int r3) {
        this.d[r3] = x();
    }

    public void I(int r3) {
        w();
        int[] r0 = this.d;
        if (r0 != null) goto L5;
    L6:
        this.d = new int[r3];
    L7:
        this.e = r3;
        Arrays.fill(this.d, 0, r3, 0);
        this.f = true;
        this.h = x();
        return;
    L5:
        if (r0.length >= r3) goto L7;
        goto L6
    }

    public void J(int r1, int r2, int r3) {
        w();
        this.k = r2;
        int r4 = r1 * r2;
        z(4, r4);
        z(r3, r4);
        this.f = true;
    }

    public void a(int r2) {
        if (r2 != x()) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: struct must be serialized inline.");
    }

    public void b(int r2, boolean r3, boolean r4) {
        if (this.l == true) goto L5;
        if (r3 != r4) goto L5;
        return;
    L5:
        c(r3);
        H(r2);
    }

    public void c(boolean r3) {
        z(1, 0);
        A(r3);
    }

    public void d(byte r3) {
        z(1, 0);
        B(r3);
    }

    public void e(int r3) {
        z(4, 0);
        C(r3);
    }

    public void f(int r2, int r3, int r4) {
        if (this.l == true) goto L5;
        if (r3 != r4) goto L5;
        return;
    L5:
        e(r3);
        H(r2);
    }

    public void g(int r2, long r3, long r5) {
        if (this.l == false) goto L5;
    L6:
        h(r3);
        H(r2);
        return;
    L5:
        if (r3 != r5) goto L6;
    }

    public void h(long r3) {
        z(8, 0);
        D(r3);
    }

    public void i(int r3) {
        z(4, 0);
        C((x() - r3) + 4);
    }

    public void j(int r2, int r3, int r4) {
        if (this.l == true) goto L5;
        if (r3 != r4) goto L5;
        return;
    L5:
        i(r3);
        H(r2);
    }

    public void k(int r2, short r3, int r4) {
        if (this.l == true) goto L5;
        if (r3 != r4) goto L5;
        return;
    L5:
        l(r3);
        H(r2);
    }

    public void l(short r3) {
        z(2, 0);
        E(r3);
    }

    public void m(int r1, int r2, int r3) {
        if (r2 == r3) goto L5;
        a(r2);
        H(r1);
        return;
    }

    public int n(CharSequence r4) {
        int r0 = this.n.b(r4);
        d((byte) 0);
        J(1, r0, 1);
        ByteBuffer r1 = this.a;
        int r2 = this.b - r0;
        this.b = r2;
        r1.position(r2);
        this.n.a(r4, this.a);
        return q();
    }

    public int o(int[] r3) {
        w();
        J(4, r3.length, 4);
        int r0 = r3.length - 1;
    L3:
        if (r0 < 0) goto L6;
        i(r3[r0]);
        r0 = r0 - 1;
        goto L3
    L6:
        return q();
    }

    public int p() {
        if (this.d == null) goto L41;
        if (this.f == false) goto L41;
        e(0);
        int r1 = x();
        int r2 = this.e - 1;
    L7:
        if (r2 < 0) goto L11;
        if (this.d[r2] != 0) goto L11;
        r2 = r2 - 1;
    L11:
        int r3 = r2 + 1;
    L12:
        if (r2 < 0) goto L18;
        int r4 = this.d[r2];
        if (r4 == 0) goto L16;
        int r5 = r1 - r4;
    L17:
        l((short) r5);
        r2 = r2 - 1;
        goto L12
    L16:
        r5 = 0;
        goto L17
    L18:
        l((short) (r1 - this.h));
        l((short) ((r3 + 2) * 2));
        int r6 = 0;
    L20:
        if (r6 >= this.j) goto L31;
        int r7 = this.a.capacity() - this.i[r6];
        int r8 = this.b;
        short r9 = this.a.getShort(r7);
        if (r9 != this.a.getShort(r8)) goto L30;
        int r10 = 2;
    L24:
        if (r10 >= r9) goto L29;
        if (this.a.getShort(r7 + r10) != this.a.getShort(r8 + r10)) goto L30;
        r10 = r10 + 2;
        goto L24
    L29:
        int r11 = this.i[r6];
    L32:
        if (r11 == 0) goto L34;
        int r12 = this.a.capacity() - r1;
        this.b = r12;
        this.a.putInt(r12, r11 - r1);
    L38:
        this.f = false;
        return r1;
    L34:
        int r13 = this.j;
        int[] r14 = this.i;
        if (r13 != r14.length) goto L37;
        this.i = Arrays.copyOf(r14, r13 * 2);
    L37:
        int[] r15 = this.i;
        int r16 = this.j;
        this.j = r16 + 1;
        r15[r16] = x();
        ByteBuffer r17 = this.a;
        r17.putInt(r17.capacity() - r1, x() - r1);
    L30:
        r6 = r6 + 1;
        goto L20
    L31:
        r11 = 0;
    L41:
        throw new AssertionError("FlatBuffers: endTable called without startTable");
    }

    public int q() {
        if (this.f == false) goto L7;
        this.f = false;
        C(this.k);
        return x();
    L7:
        throw new AssertionError("FlatBuffers: endVector called without startVector");
    }

    public void r(int r2) {
        s(r2, false);
    }

    protected void s(int r4, boolean r5) {
        int r0 = this.c;
        if (r5 == false) goto L5;
        int r2 = 4;
    L6:
        z(r0, r2 + 4);
        i(r4);
        if (r5 == false) goto L9;
        e(this.a.capacity() - this.b);
    L9:
        this.a.position(this.b);
        this.g = true;
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public void t() {
        if (this.g == false) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
    }

    public b u(boolean r1) {
        this.l = r1;
        return this;
    }

    public void w() {
        if (this.f == true) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: object serialization must not be nested.");
    }

    public int x() {
        return this.a.capacity() - this.b;
    }

    public void y(int r5) {
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        ByteBuffer r2 = this.a;
        int r3 = this.b - 1;
        this.b = r3;
        r2.put(r3, (byte) 0);
        r1 = r1 + 1;
        goto L3
    }

    public void z(int r5, int r6) {
        if (r5 <= this.c) goto L5;
        this.c = r5;
    L5:
        int r0 = ((~((this.a.capacity() - this.b) + r6)) + 1) & (r5 - 1);
    L7:
        if (this.b >= ((r0 + r5) + r6)) goto L12;
        int r1 = this.a.capacity();
        ByteBuffer r2 = this.a;
        ByteBuffer r3 = v(r2, this.m);
        this.a = r3;
        if (r2 == r3) goto L11;
        this.m.b(r2);
    L11:
        this.b += this.a.capacity() - r1;
        goto L7
    L12:
        y(r0);
    }
}
