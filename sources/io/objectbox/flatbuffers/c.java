package io.objectbox.flatbuffers;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private final e a;
    private final ArrayList<b> b;
    private final HashMap<String, Integer> c;
    private final HashMap<String, Integer> d;
    private final int e;
    private boolean f;
    private Comparator<b> g;

    class a implements Comparator<b> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public int a(b r3, b r4) {
            int r5 = r3.e;
            int r6 = r4.e;
        L3:
            byte r0 = c.a(this.a).get(r5);
            byte r1 = c.a(this.a).get(r6);
            if (r0 == 0) goto L6;
            r5 = r5 + 1;
            r6 = r6 + 1;
            if (r0 == r1) goto L3;
            return r0 - r1;
        L6:
            return r0 - r1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(b r1, b r2) {
            return a(r1, r2);
        }
    }

    private static class b {
        final int a;
        final int b;
        final double c;
        long d;
        int e;

        static {
        }

        b(int r1, int r2, int r3, double r4) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = Long.MIN_VALUE;
        }

        b(int r1, int r2, int r3, long r4) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.d = r4;
            this.c = Double.MIN_VALUE;
        }

        static /* synthetic */ int a(int r0, int r1) {
            return q(r0, r1);
        }

        static /* synthetic */ int b(b r0, int r1, int r2) {
            return r0.h(r1, r2);
        }

        static /* synthetic */ byte c(b r0) {
            return r0.r();
        }

        static /* synthetic */ byte d(b r0, int r1) {
            return r0.s(r1);
        }

        static /* synthetic */ int e(int r0, int r1, long r2, int r4, int r5) {
            return i(r0, r1, r2, r4, r5);
        }

        static b f(int r7, int r8, int r9, int r10) {
            return new b(r7, r9, r10, r8);
        }

        static b g(int r7, boolean r8) {
            if (r8 == false) goto L5;
            long r0 = 1;
        L7:
            return new b(r7, 26, 0, r0);
        L5:
            r0 = 0;
            goto L7
        }

        private int h(int r7, int r8) {
            return i(this.a, this.b, this.d, r7, r8);
        }

        private static int i(int r5, int r6, long r7, int r9, int r10) {
            if (FlexBuffers.i(r5) == false) goto L5;
            return r6;
        L5:
            int r8 = 1;
        L7:
            if (r8 > 32) goto L12;
            int r11 = c.z(((long) ((q(r9, r8) + r9) + (r10 * r8))) - r7);
            if ((1 << r11) == r8) goto L10;
            r8 = r8 * 2;
            goto L7
        L10:
            return r11;
        L12:
            return 3;
        }

        static b j(int r7, float r8) {
            return new b(r7, 3, 2, r8);
        }

        static b k(int r7, double r8) {
            return new b(r7, 3, 3, r8);
        }

        static b l(int r7, int r8) {
            return new b(r7, 1, 1, r8);
        }

        static b m(int r7, int r8) {
            return new b(r7, 1, 2, r8);
        }

        static b n(int r7, long r8) {
            return new b(r7, 1, 3, r8);
        }

        static b o(int r7, int r8) {
            return new b(r7, 1, 0, r8);
        }

        private static byte p(int r0, int r1) {
            return (byte) (r0 | (r1 << 2));
        }

        private static int q(int r0, int r1) {
            return ((~r0) + 1) & (r1 - 1);
        }

        private byte r() {
            return s(0);
        }

        private byte s(int r2) {
            return p(t(r2), this.a);
        }

        private int t(int r2) {
            if (FlexBuffers.i(this.a) == false) goto L7;
            return Math.max(this.b, r2);
        L7:
            return this.b;
        }
    }

    static {
    }

    public c() {
        this(256);
    }

    public c(int r2) {
        this(new io.objectbox.flatbuffers.a(r2), 1);
    }

    public c(e r2, int r3) {
        this.b = new ArrayList();
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = false;
        this.g = new a(this);
        this.a = r2;
        this.e = r3;
    }

    private void A(b r3, int r4) {
        int r0 = r3.a;
        if (r0 != 0) goto L5;
    L14:
        D(r3.d, r4);
        return;
    L5:
        if (r0 == 1) goto L14;
        if (r0 == 2) goto L14;
        if (r0 != 3) goto L11;
        C(r3.c, r4);
        return;
    L11:
        if (r0 == 26) goto L14;
        E(r3.d, r4);
    }

    private b B(int r6, byte[] r7, int r8, boolean r9) {
        int r0 = z(r7.length);
        D(r7.length, b(r0));
        int r1 = this.a.e();
        this.a.k(r7, 0, r7.length);
        if (r9 == false) goto L6;
        this.a.g((byte) 0);
    L6:
        return b.f(r6, r1, r8, r0);
    }

    private void C(double r2, int r4) {
        if (r4 != 4) goto L6;
        this.a.f((float) r2);
        return;
    L6:
        if (r4 != 8) goto L10;
        this.a.h(r2);
        return;
    }

    private void D(long r2, int r4) {
        if (r4 != 1) goto L5;
        this.a.g((byte) r2);
        return;
    L5:
        if (r4 != 2) goto L7;
        this.a.j((short) r2);
        return;
    L7:
        if (r4 != 4) goto L9;
        this.a.b((int) r2);
        return;
    L9:
        if (r4 != 8) goto L19;
        this.a.c(r2);
        return;
    }

    private void E(long r3, int r5) {
        D((int) (((long) this.a.e()) - r3), r5);
    }

    private b F(int r3, String r4) {
        return B(r3, r4.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    static /* synthetic */ e a(c r0) {
        return r0.a;
    }

    private int b(int r4) {
        int r5 = 1 << r4;
        int r0 = b.a(this.a.e(), r5);
    L3:
        int r1 = r0 - 1;
        if (r0 == 0) goto L6;
        this.a.g((byte) 0);
        r0 = r1;
        goto L3
    L6:
        return r5;
    }

    private b d(int r14, int r15) {
        long r0 = r15;
        int r6 = Math.max(0, z(r0));
        int r16 = r14;
    L4:
        if (r16 >= this.b.size()) goto L6;
        r16 = r16 + 1;
        r6 = Math.max(r6, b.e(4, 0, this.b.get(r16).e, this.a.e(), r16));
        goto L4
    L6:
        int r17 = b(r6);
        D(r0, r17);
        int r1 = this.a.e();
    L8:
        if (r14 >= this.b.size()) goto L11;
        int r2 = this.b.get(r14).e;
        E(this.b.get(r14).e, r17);
        r14 = r14 + 1;
        goto L8
    L11:
        return new b(-1, FlexBuffers.p(4, 0), r6, r1);
    }

    private b e(int r16, int r17, int r18, boolean r19, boolean r20, b r21) {
        int r2 = r18;
        long r3 = r2;
        int r5 = Math.max(0, z(r3));
        if (r21 == null) goto L5;
        r5 = Math.max(r5, b.b(r21, this.a.e(), 0));
        int r7 = 3;
    L6:
        int r8 = 4;
        int r12 = r5;
        int r6 = r17;
    L8:
        if (r6 >= this.b.size()) goto L18;
        r12 = Math.max(r12, b.b(this.b.get(r6), this.a.e(), r6 + r7));
        if (r19 == false) goto L17;
        if (r6 != r17) goto L17;
        r8 = this.b.get(r6).a;
        if (FlexBuffers.k(r8) == true) goto L17;
        throw new FlexBuffers.FlexBufferException("TypedVector does not support this element type");
    L17:
        r6 = r6 + 1;
        goto L8
    L18:
        int r9 = r17;
        int r10 = b(r12);
        if (r21 == null) goto L21;
        E(r21.d, r10);
        D(1 << r21.b, r10);
    L21:
        if (r20 == true) goto L23;
        D(r3, r10);
    L23:
        int r4 = this.a.e();
        int r11 = r9;
    L25:
        if (r11 >= this.b.size()) goto L27;
        A(this.b.get(r11), r10);
        r11 = r11 + 1;
        goto L25
    L27:
        if (r19 == true) goto L32;
    L29:
        if (r9 >= this.b.size()) goto L32;
        this.a.g(b.d(this.b.get(r9), r12));
        r9 = r9 + 1;
    L32:
        if (r21 == null) goto L34;
        int r13 = 9;
    L41:
        return new b(r16, r13, r12, r4);
    L34:
        if (r19 == false) goto L39;
        if (r20 == true) goto L38;
        r2 = 0;
    L38:
        r13 = FlexBuffers.p(r8, r2);
        goto L41
    L39:
        r13 = 10;
        goto L41
    L5:
        r7 = 1;
        goto L6
    }

    private int u(String r6) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        int r0 = this.a.e();
        if ((this.e & 1) == 0) goto L11;
        Integer r1 = this.c.get(r6);
        if (r1 != null) goto L14;
        byte[] r2 = r6.getBytes(StandardCharsets.UTF_8);
        this.a.k(r2, 0, r2.length);
    L12:
        this.a.g((byte) 0);
        this.c.put(r6, Integer.valueOf(r0));
        return r0;
    L14:
        return r1.intValue();
    L11:
        byte[] r3 = r6.getBytes(StandardCharsets.UTF_8);
        this.a.k(r3, 0, r3.length);
        goto L12
    }

    static int z(long r4) {
        if (r4 > FlexBuffers.i.a((byte) -1)) goto L7;
        return 0;
    L7:
        if (r4 > FlexBuffers.i.c(-1)) goto L11;
        return 1;
    L11:
        if (r4 > FlexBuffers.i.b(-1)) goto L14;
        return 2;
    L14:
        return 3;
    }

    public void c() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.f = false;
    }

    public int f(String r8, int r9) {
        int r1 = u(r8);
        ArrayList<b> r10 = this.b;
        Collections.sort(r10.subList(r9, r10.size()), this.g);
        b r11 = e(r1, r9, this.b.size() - r9, false, false, d(r9, this.b.size() - r9));
    L4:
        if (this.b.size() <= r9) goto L6;
        ArrayList<b> r0 = this.b;
        r0.remove(r0.size() - 1);
        goto L4
    L6:
        this.b.add(r11);
        return (int) r11.d;
    }

    public int g(String r8, int r9, boolean r10, boolean r11) {
        b r12 = e(u(r8), r9, this.b.size() - r9, r10, r11, null);
    L4:
        if (this.b.size() <= r9) goto L6;
        ArrayList<b> r13 = this.b;
        r13.remove(r13.size() - 1);
        goto L4
    L6:
        this.b.add(r12);
        return (int) r12.d;
    }

    public ByteBuffer h() {
        int r0 = b(b.b(this.b.get(0), this.a.e(), 0));
        A(this.b.get(0), r0);
        this.a.g(b.c(this.b.get(0)));
        this.a.g((byte) r0);
        this.f = true;
        return ByteBuffer.wrap(this.a.a(), 0, this.a.e());
    }

    public int i(String r3, byte[] r4) {
        b r5 = B(u(r3), r4, 25, false);
        this.b.add(r5);
        return (int) r5.d;
    }

    public int j(byte[] r2) {
        return i(null, r2);
    }

    public void k(String r2, boolean r3) {
        this.b.add(b.g(u(r2), r3));
    }

    public void l(boolean r2) {
        k(null, r2);
    }

    public void m(double r2) {
        o(null, r2);
    }

    public void n(float r2) {
        p(null, r2);
    }

    public void o(String r2, double r3) {
        this.b.add(b.k(u(r2), r3));
    }

    public void p(String r2, float r3) {
        this.b.add(b.j(u(r2), r3));
    }

    public void q(int r2) {
        s(null, r2);
    }

    public void r(long r2) {
        t(null, r2);
    }

    public void s(String r3, int r4) {
        t(r3, r4);
    }

    public void t(String r4, long r5) {
        int r6 = u(r4);
        if ((-128) > r5) goto L9;
        if (r5 > 127) goto L9;
        ArrayList<b> r0 = this.b;
        b r7 = b.o(r6, (int) r5);
    L7:
        r0.add(r7);
        return;
    L9:
        if ((-32768) > r5) goto L14;
        if (r5 > 32767) goto L14;
        r0 = this.b;
        r7 = b.l(r6, (int) r5);
    L14:
        if ((-2147483648L) <= r5) goto L16;
    L18:
        r0 = this.b;
        r7 = b.n(r6, r5);
        goto L7
    L16:
        if (r5 > 2147483647L) goto L18;
        r0 = this.b;
        r7 = b.m(r6, (int) r5);
        goto L7
    }

    public int v(String r2) {
        return w(null, r2);
    }

    public int w(String r5, String r6) {
        int r7 = u(r5);
        if ((this.e & 2) == 0) goto L11;
        Integer r0 = this.d.get(r6);
        if (r0 != null) goto L9;
        b r8 = F(r7, r6);
        this.d.put(r6, Integer.valueOf((int) r8.d));
    L7:
        this.b.add(r8);
        return (int) r8.d;
    L9:
        this.b.add(b.f(r7, r0.intValue(), 5, z(r6.length())));
        return r0.intValue();
    L11:
        r8 = F(r7, r6);
        goto L7
    }

    public int x() {
        return this.b.size();
    }

    public int y() {
        return this.b.size();
    }
}
