package it.sephiroth.android.library.exif2;

import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
class d {
    private static final short A = 0;
    private static final short B = 0;
    private static final short C = 0;
    private static final short D = 0;
    static final int[] E = null;
    static final int[] F = null;
    static final int[][] G = null;
    private static final Charset w = null;
    private static final short x = 0;
    private static final short y = 0;
    private static final short z = 0;
    private final int a;
    private final it.sephiroth.android.library.exif2.c b;
    private final TreeMap<Integer, Object> c;
    private final it.sephiroth.android.library.exif2.a d;
    private int e;
    private int f;
    private int g;
    private f h;
    private c i;
    private f j;
    private f k;
    private boolean l;
    private byte[] m;
    private int n;
    private int o;
    private int p;
    private int q;
    private short r;
    private List<C2745d> s;
    private int t;
    private final byte[] u;
    private final ByteBuffer v;

    private static class a {
        f a;
        boolean b;

        a(f r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static class b {
        int a;
        boolean b;

        b(int r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static class c {
        int a;
        int b;

        c(int r1) {
            this.b = r1;
        }

        c(int r1, int r2) {
            this.b = r1;
            this.a = r2;
        }
    }

    /* JADX INFO: renamed from: it.sephiroth.android.library.exif2.d$d, reason: collision with other inner class name */
    public static class C2745d {
        int a;
        int b;
        byte[] c;

        public C2745d() {
        }
    }

    static {
        w = Charset.forName("US-ASCII");
        x = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.F);
        y = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.G);
        z = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.p0);
        A = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.H);
        B = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.I);
        C = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.l);
        D = it.sephiroth.android.library.exif2.c.i(it.sephiroth.android.library.exif2.c.p);
        int[] r1 = {16, 11, 12, 14, 12, 10, 16, 14, 13, 14, 18, 17, 16, 19, 24, 40, 26, 24, 22, 22, 24, 49, 35, 37, 29, 40, 58, 51, 61, 60, 57, 51, 56, 55, 64, 72, 92, 78, 64, 68, 87, 69, 55, 56, 80, 109, 81, 87, 95, 98, 103, LocationRequest.PRIORITY_LOW_POWER, 103, 62, 77, 113, 121, 112, 100, 120, 92, 101, 103, 99};
        E = r1;
        int[] r0 = {17, 18, 18, 24, 21, 24, 47, 26, 26, 47, 99, 66, 56, 66, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99};
        F = r0;
        G = new int[][]{r1, r0};
    }

    private d(InputStream r5, int r6, it.sephiroth.android.library.exif2.c r7) throws IOException, ExifInvalidFormatException {
        this.c = new TreeMap();
        this.e = 0;
        this.f = 0;
        this.r = 0;
        this.t = 0;
        byte[] r2 = new byte[8];
        this.u = r2;
        this.v = ByteBuffer.wrap(r2);
        if (r5 == null) goto L20;
        this.s = new ArrayList(0);
        this.b = r7;
        it.sephiroth.android.library.exif2.a r8 = O(r5);
        this.d = r8;
        this.a = r6;
        if (r8 != null) goto L7;
        return;
    L7:
        u(r8);
        long r9 = r8.i();
        if (r9 > 2147483647L) goto L18;
        int r10 = (int) r9;
        this.n = r10;
        this.g = 0;
        if (p(0) == false) goto L12;
    L13:
        M(0, r9);
        if (r9 == 8) goto L22;
        byte[] r11 = new byte[r10 - 8];
        this.m = r11;
        x(r11);
        return;
    L22:
        return;
    L12:
        if (r() == true) goto L13;
        return;
    L18:
        throw new ExifInvalidFormatException("Invalid offset " + r9);
    L20:
        throw new IOException("Null argument inputStream to ExifParser");
    }

    private int A(byte[] r3, int r4) {
        this.v.rewind();
        this.v.put(r3, r4, 4);
        this.v.rewind();
        return this.v.getInt();
    }

    private short D(byte[] r3, int r4) {
        this.v.rewind();
        this.v.put(r3, r4, 2);
        this.v.rewind();
        return this.v.getShort();
    }

    private f G() throws IOException, ExifInvalidFormatException {
        short r2 = this.d.readShort();
        short r0 = this.d.readShort();
        long r3 = this.d.i();
        if (r3 > 2147483647L) goto L28;
        if (f.w(r0) == true) goto L8;
        Log.w("ExifParser", String.format("Tag %04x: Invalid data type %d", new Object[]{Short.valueOf(r2), Short.valueOf(r0)}));
        this.d.skip(4);
        return null;
    L8:
        int r11 = (int) r3;
        int r6 = this.g;
        if (r11 == 0) goto L11;
        boolean r12 = true;
    L12:
        f r10 = new f(r2, r0, r11, r6, r12);
        int r1 = r10.k();
        if (r1 <= 4) goto L24;
        long r4 = this.d.i();
        if (r4 > 2147483647L) goto L23;
        if (r4 < this.n) goto L19;
    L21:
        int r5 = (int) r4;
    L25:
        r10.z(r5);
    L26:
        return r10;
    L19:
        if (r0 != 7) goto L21;
        byte[] r7 = new byte[r11];
        System.arraycopy(this.m, ((int) r4) - 8, r7, 0, r11);
        r10.G(r7);
        goto L26
    L23:
        throw new ExifInvalidFormatException("offset is larger then Integer.MAX_VALUE");
    L24:
        boolean r8 = r10.t();
        r10.x(false);
        z(r10);
        r10.x(r8);
        this.d.skip(4 - r1);
        r5 = this.d.c() - 4;
        goto L25
    L11:
        r12 = false;
        goto L12
    L28:
        throw new ExifInvalidFormatException("Number of component is larger then Integer.MAX_VALUE");
    }

    private void K(long r3) {
        this.c.put(Integer.valueOf((int) r3), new c(3));
    }

    private void M(int r3, long r4) {
        this.c.put(Integer.valueOf((int) r4), new b(r3, p(r3)));
    }

    private void N(int r3, long r4) {
        this.c.put(Integer.valueOf((int) r4), new c(4, r3));
    }

    private it.sephiroth.android.library.exif2.a O(InputStream r15) throws IOException, ExifInvalidFormatException {
        it.sephiroth.android.library.exif2.a r0 = new it.sephiroth.android.library.exif2.a(r15);
        int r16 = r0.h();
        int r1 = r0.h();
        if (r16 == 255) goto L5;
    L54:
        Log.e("ExifParser", "invalid jpeg header");
        return null;
    L5:
        if (r1 != 216) goto L54;
        it.sephiroth.android.library.exif2.a r17 = null;
    L8:
        boolean r2 = false;
        int r5 = 0;
        int r6 = 0;
    L9:
        int r7 = r0.h();
        if (r7 == 255) goto L53;
        if (r5 != 255) goto L53;
        if (r6 <= 10) goto L15;
        StringBuilder r8 = new StringBuilder();
        r8.append("Extraneous ");
        r8.append(r6 - 1);
        r8.append(" padding bytes before section ");
        r8.append(r7);
        Log.w("ExifParser", r8.toString());
    L15:
        C2745d r9 = new C2745d();
        r9.b = r7;
        byte r10 = r0.readByte();
        byte r11 = r0.readByte();
        int r12 = ((r10 & 255) << 8) | (r11 & 255);
        if (r12 < 2) goto L52;
        r9.a = r12;
        byte[] r13 = new byte[r12];
        r13[0] = r10;
        r13[1] = r11;
        int r14 = r12 - 2;
        int r18 = y(r0, r13, 2, r14);
        if (r18 != r14) goto L50;
        r9.c = r13;
        if (r7 == 224) goto L45;
        if (r7 != 225) goto L24;
        if (r12 < 8) goto L47;
        int r19 = A(r13, 2);
        short r20 = D(r13, 6);
        if (r19 != 1165519206) goto L47;
        if (r20 != 0) goto L47;
        r17 = new it.sephiroth.android.library.exif2.a(new ByteArrayInputStream(r13, 8, r12 - 8));
        r17.m(r12 - 6);
    L38:
        r2 = true;
    L47:
        if (r2 == true) goto L8;
        this.s.add(r9);
        goto L8
    L24:
        if (r7 == 237) goto L47;
        if (r7 == 254) goto L38;
        switch(r7) {
            case 192: goto L37;
            case 193: goto L37;
            case 194: goto L37;
            case 195: goto L37;
            case 196: goto L47;
            case 197: goto L37;
            case 198: goto L37;
            case 199: goto L37;
            default: goto L28;
        };
    L28:
        switch(r7) {
            case 201: goto L37;
            case 202: goto L37;
            case 203: goto L37;
            default: goto L29;
        };
    L29:
        switch(r7) {
            case 205: goto L37;
            case 206: goto L37;
            case 207: goto L37;
            default: goto L30;
        };
    L30:
        switch(r7) {
            case 217: goto L35;
            case 218: goto L33;
            case 219: goto L32;
            default: goto L31;
        };
    L31:
        Log.w("ExifParser", "Unknown marker: " + String.format("0x%2X", new Object[]{Integer.valueOf(r7)}) + ", length: " + r12);
        goto L47
    L32:
        v(r13, r12);
        goto L47
    L33:
        this.s.add(r9);
        this.t = r0.c();
        return r17;
    L35:
        Log.w("ExifParser", "No image in jpeg!");
        return null;
    L37:
        w(r13, r7);
        goto L47
    L45:
        if (r12 >= 16) goto L47;
    L50:
        throw new ExifInvalidFormatException("Premature end of file? Expecting " + r14 + ", received " + r18);
    L52:
        throw new ExifInvalidFormatException("Invalid marker");
    L53:
        r6 = r6 + 1;
        r5 = r7;
        goto L9
    }

    private void Q(int r4) throws IOException {
        this.d.p(r4);
    L4:
        if (this.c.isEmpty() == true) goto L8;
        if (this.c.firstKey().intValue() >= r4) goto L11;
        this.c.pollFirstEntry();
        goto L4
    L11:
        return;
    }

    static int a(byte[] r1, int r2) {
        int r0 = (r1[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (r1[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0;
    }

    private boolean b(int r2, int r3) {
        int r4 = this.b.g().get(r3);
        if (r4 != 0) goto L7;
        return false;
    L7:
        return it.sephiroth.android.library.exif2.c.k(r4, r2);
    }

    private void c(f r6) {
        if (r6.j() != 0) goto L5;
        return;
    L5:
        short r0 = r6.p();
        int r1 = r6.n();
        int r4 = 0;
        if (r0 != x) goto L15;
        if (b(r1, it.sephiroth.android.library.exif2.c.F) == false) goto L15;
        int r2 = 2;
        if (p(2) == false) goto L12;
    L13:
        M(r2, r6.s(0));
        return;
    L12:
        if (p(3) == true) goto L13;
        return;
    L15:
        if (r0 != y) goto L22;
        if (b(r1, it.sephiroth.android.library.exif2.c.G) == false) goto L22;
        r2 = 4;
        if (p(4) == true) goto L13;
        return;
    L22:
        if (r0 != z) goto L29;
        if (b(r1, it.sephiroth.android.library.exif2.c.p0) == false) goto L29;
        if (p(3) == false) goto L68;
        M(3, r6.s(0));
        return;
    L68:
        return;
    L29:
        if (r0 != A) goto L36;
        if (b(r1, it.sephiroth.android.library.exif2.c.H) == false) goto L36;
        if (q() == false) goto L70;
        K(r6.s(0));
        return;
    L70:
        return;
    L36:
        if (r0 != B) goto L43;
        if (b(r1, it.sephiroth.android.library.exif2.c.I) == false) goto L43;
        if (q() == false) goto L72;
        this.k = r6;
        return;
    L72:
        return;
    L43:
        if (r0 != C) goto L55;
        if (b(r1, it.sephiroth.android.library.exif2.c.l) == false) goto L55;
        if (q() == true) goto L49;
        return;
    L49:
        if (r6.u() == true) goto L51;
        this.c.put(Integer.valueOf(r6.o()), new a(r6, false));
        return;
    L51:
        if (r4 >= r6.j()) goto L80;
        r6.l();
        N(r4, r6.s(r4));
        r4 = r4 + 1;
        goto L51
    L80:
        return;
    L55:
        if (r0 == D) goto L57;
        return;
    L57:
        if (b(r1, it.sephiroth.android.library.exif2.c.p) == true) goto L59;
        return;
    L59:
        if (q() == true) goto L61;
        return;
    L61:
        if (r6.u() == false) goto L79;
        this.j = r6;
        return;
    }

    private boolean p(int r5) {
        if (r5 == 0) goto L29;
        if (r5 == 1) goto L25;
        if (r5 == 2) goto L21;
        if (r5 == 3) goto L17;
        if (r5 == 4) goto L13;
        return false;
    L13:
        if ((this.a & 8) == 0) goto L32;
        return true;
    L32:
        return false;
    L17:
        if ((this.a & 16) == 0) goto L33;
        return true;
    L33:
        return false;
    L21:
        if ((this.a & 4) == 0) goto L34;
        return true;
    L34:
        return false;
    L25:
        if ((this.a & 2) == 0) goto L35;
        return true;
    L35:
        return false;
    L29:
        if ((this.a & 1) == 0) goto L36;
        return true;
    L36:
        return false;
    }

    private boolean q() {
        if ((this.a & 32) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean r() {
        int r0 = this.g;
        if (r0 == 0) goto L12;
        if (r0 == 1) goto L10;
        if (r0 == 2) goto L8;
        return false;
    L8:
        return p(3);
    L10:
        return q();
    L12:
        if (p(2) == false) goto L14;
    L19:
        return true;
    L14:
        if (p(4) == true) goto L19;
        if (p(3) == true) goto L19;
        if (p(1) == true) goto L19;
        return false;
    }

    protected static d t(InputStream r1, int r2, it.sephiroth.android.library.exif2.c r3) throws IOException, ExifInvalidFormatException {
        return new d(r1, r2, r3);
    }

    private void u(it.sephiroth.android.library.exif2.a r4) throws IOException, ExifInvalidFormatException {
        short r0 = r4.readShort();
        if (18761 != r0) goto L7;
        ByteOrder r1 = ByteOrder.LITTLE_ENDIAN;
    L5:
        r4.k(r1);
        if (r4.readShort() != 42) goto L13;
        return;
    L13:
        throw new ExifInvalidFormatException("Invalid TIFF header");
    L7:
        if (19789 != r0) goto L15;
        r1 = ByteOrder.BIG_ENDIAN;
        goto L5
    L15:
        throw new ExifInvalidFormatException("Invalid TIFF header");
    }

    private void v(byte[] r18, int r19) {
        char r1 = 2;
        double r3 = 0.0d;
        int[] r5 = null;
        int r6 = 2;
        boolean r7 = true;
    L4:
        if (r6 >= r18.length) goto L35;
        int r8 = r6 + 1;
        byte r9 = r18[r6];
        int r10 = r9 & 15;
        if (r10 >= r1) goto L8;
        r5 = G[r10];
    L8:
        int r11 = 0;
    L9:
        double r13 = 100.0d;
        if (r11 >= 64) goto L22;
        if ((r9 >> 4) == 0) goto L14;
        int r12 = r8 + 1;
        int r14 = r18[r8] * PublisherCallbacks.NORMAL_FLOW;
        int r15 = r12 + 1;
        int r16 = r18[r12] + r14;
        r8 = r15;
    L15:
        if (r5 == null) goto L20;
        r3 = r3 + ((((double) r16) * 100.0d) / ((double) r5[r11]));
        if (r16 == 1) goto L20;
        r7 = false;
    L20:
        r11 = r11 + 1;
        goto L9
    L14:
        int r17 = r8 + 1;
        r16 = r18[r8];
        r8 = r17;
        goto L15
    L22:
        if (r5 == null) goto L33;
        r3 = r3 / 64.0d;
        if (r7 == false) goto L27;
    L30:
        if (r10 != 0) goto L33;
        this.o = (int) (r13 + 0.5d);
        goto L33
    L27:
        if (r3 > 100.0d) goto L29;
        r13 = (200.0d - r3) / 2.0d;
        goto L30
    L29:
        r13 = 5000.0d / r3;
    L33:
        r6 = r8;
        r1 = 2;
        goto L4
    }

    private void w(byte[] r3, int r4) {
        if (r3.length <= 7) goto L5;
        this.q = a(r3, 3);
        this.p = a(r3, 5);
    L5:
        this.r = (short) r4;
    }

    private int y(InputStream r4, byte[] r5, int r6, int r7) throws IOException {
        int r0 = Math.min(Segment.SHARE_MINIMUM, r7);
        int r1 = 0;
    L3:
        int r2 = r4.read(r5, r6, r0);
        if (r2 <= 0) goto L6;
        r1 = r1 + r2;
        r6 = r6 + r2;
        r0 = Math.min(r0, r7 - r1);
        goto L3
    L6:
        return r1;
    }

    protected int B() throws IOException {
        return this.d.readInt();
    }

    protected h C() throws IOException {
        return new h(B(), B());
    }

    protected String E(int r2) throws IOException {
        return F(r2, w);
    }

    protected String F(int r2, Charset r3) throws IOException {
        if (r2 > 0) goto L4;
        return "";
    L4:
        return this.d.g(r2, r3);
    }

    protected long H() throws IOException {
        return ((long) B()) & 4294967295L;
    }

    protected h I() throws IOException {
        return new h(H(), H());
    }

    protected int J() throws IOException {
        return this.d.readShort() & 65535;
    }

    protected void L(f r5) {
        if (r5.o() < this.d.c()) goto L6;
        this.c.put(Integer.valueOf(r5.o()), new a(r5, true));
        return;
    }

    protected void P() throws IOException, ExifInvalidFormatException {
        int r0 = (this.e + 2) + (this.f * 12);
        int r1 = this.d.c();
        if (r1 <= r0) goto L6;
        return;
    L6:
        if (this.l == false) goto L12;
    L7:
        if (r1 >= r0) goto L13;
        f r2 = G();
        this.h = r2;
        r1 = r1 + 12;
        if (r2 == null) goto L7;
        c(r2);
    L13:
        long r3 = H();
        if (this.g == 0) goto L16;
        return;
    L16:
        if (p(1) == true) goto L20;
        if (q() == true) goto L20;
        return;
    L20:
        if (r3 <= 0) goto L30;
        M(1, r3);
        return;
    L30:
        return;
    L12:
        Q(r0);
        goto L13
    }

    protected ByteOrder d() {
        it.sephiroth.android.library.exif2.a r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a();
    }

    protected int e() {
        f r0 = this.k;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return (int) r0.s(0);
    }

    protected int f() {
        return this.g;
    }

    public int g() {
        return this.q;
    }

    public int h() {
        return this.p;
    }

    public short i() {
        return this.r;
    }

    public int j() {
        return this.o;
    }

    public List<C2745d> k() {
        return this.s;
    }

    protected int l() {
        return this.i.a;
    }

    protected int m() {
        f r0 = this.j;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return (int) r0.s(0);
    }

    protected f n() {
        return this.h;
    }

    public int o() {
        return this.t;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0082 -> B:36:0x00a0). Please report as a decompilation issue!!! */
    protected int s() throws IOException, ExifInvalidFormatException {
        it.sephiroth.android.library.exif2.a r0 = this.d;
        if (r0 != null) goto L5;
        return 5;
    L5:
        int r1 = r0.c();
        int r2 = (this.e + 2) + (this.f * 12);
        if (r1 >= r2) goto L16;
        f r3 = G();
        this.h = r3;
        if (r3 != null) goto L12;
        return s();
    L12:
        if (this.l == false) goto L14;
        c(r3);
    L14:
        return 1;
    L16:
        if (r1 != r2) goto L37;
        if (this.g != 0) goto L27;
        long r8 = H();
        if (p(1) == true) goto L24;
        if (q() == false) goto L37;
    L24:
        if (r8 == 0) goto L37;
        M(1, r8);
        goto L37
    L27:
        if (this.c.size() <= 0) goto L29;
        int r4 = this.c.firstEntry().getKey().intValue() - this.d.c();
    L30:
        if (r4 >= 4) goto L33;
        String r5 = "Invalid size of link to next IFD: " + r4;
    L32:
        Log.w("ExifParser", r5);
        goto L37
    L33:
        long r9 = H();
        if (r9 == 0) goto L37;
        r5 = "Invalid link to next IFD: " + r9;
        goto L32
    L29:
        r4 = 4;
    L37:
        if (this.c.size() == 0) goto L62;
        Map.Entry<Integer, Object> r6 = this.c.pollFirstEntry();
        Object r7 = r6.getValue();
        Q(r6.getKey().intValue());     // Catch: IOException -> L61
        if ((r7 instanceof b) == true) goto L42;
        if ((r7 instanceof c) == true) goto L53;
        a r10 = (a) r7;
        f r11 = r10.a;
        this.h = r11;
        if (r11.l() == 7) goto L59;
        z(this.h);
        c(this.h);
    L59:
        if (r10.b == false) goto L37;
        return 2;
    L53:
        c r12 = (c) r7;
        this.i = r12;
        return r12.b;
    L42:
        b r13 = (b) r7;
        this.g = r13.a;
        this.f = this.d.j();
        int r14 = r6.getKey().intValue();
        this.e = r14;
        if ((((this.f * 12) + r14) + 2) > this.d.b()) goto L44;
        this.l = r();
        if (r13.b == true) goto L48;
        P();
        goto L37
    L48:
        return 0;
    L44:
        Log.w("ExifParser", "Invalid size of IFD " + this.g);
        return 5;
    L61:
        r5 = "Failed to skip to data at: " + r6.getKey() + " for " + r7.getClass().getName() + ", the file may be broken.";
        goto L32
    L62:
        return 5;
    }

    protected int x(byte[] r2) throws IOException {
        return this.d.read(r2);
    }

    protected void z(f r6) throws IOException {
        short r0 = r6.l();
        if (r0 != 2) goto L5;
    L8:
        int r1 = r6.j();
        if (this.c.size() > 0) goto L11;
    L23:
        int r2 = 0;
        switch(r6.l()) {
            case 1: goto L47;
            case 2: goto L46;
            case 3: goto L42;
            case 4: goto L38;
            case 5: goto L34;
            case 6: goto L60;
            case 7: goto L47;
            case 8: goto L60;
            case 9: goto L30;
            case 10: goto L26;
            default: goto L60;
        };
    L26:
        int r3 = r6.j();
        h[] r4 = new h[r3];
    L27:
        if (r2 >= r3) goto L29;
        r4[r2] = C();
        r2 = r2 + 1;
        goto L27
    L29:
        r6.K(r4);
        return;
    L30:
        int r5 = r6.j();
        int[] r7 = new int[r5];
    L31:
        if (r2 >= r5) goto L33;
        r7[r2] = B();
        r2 = r2 + 1;
        goto L31
    L33:
        r6.I(r7);
        return;
    L34:
        int r8 = r6.j();
        h[] r9 = new h[r8];
    L35:
        if (r2 >= r8) goto L37;
        r9[r2] = I();
        r2 = r2 + 1;
        goto L35
    L37:
        r6.K(r9);
        return;
    L38:
        int r10 = r6.j();
        long[] r11 = new long[r10];
    L39:
        if (r2 >= r10) goto L41;
        r11[r2] = H();
        r2 = r2 + 1;
        goto L39
    L41:
        r6.J(r11);
        return;
    L42:
        int r12 = r6.j();
        int[] r13 = new int[r12];
    L43:
        if (r2 >= r12) goto L45;
        r13[r2] = J();
        r2 = r2 + 1;
        goto L43
    L45:
        r6.I(r13);
        return;
    L46:
        r6.F(E(r6.j()));
        return;
    L47:
        byte[] r14 = new byte[r6.j()];
        x(r14);
        r6.G(r14);
        return;
    L60:
        return;
    L11:
        if (this.c.firstEntry().getKey().intValue() >= (this.d.c() + r1)) goto L23;
        Object r15 = this.c.firstEntry().getValue();
        if ((r15 instanceof c) == false) goto L16;
        Log.w("ExifParser", "Thumbnail overlaps value for tag: \n" + r6.toString());
        Log.w("ExifParser", "Invalid thumbnail offset: " + this.c.pollFirstEntry().getKey());
        goto L23
    L16:
        if ((r15 instanceof b) == false) goto L20;
        StringBuilder r16 = new StringBuilder();
        r16.append("Ifd ");
        r16.append(((b) r15).a);
    L18:
        r16.append(" overlaps value for tag: \n");
        r16.append(r6.toString());
        Log.w("ExifParser", r16.toString());
    L22:
        int r17 = this.c.firstEntry().getKey().intValue() - this.d.c();
        Log.w("ExifParser", "Invalid size of tag: \n" + r6.toString() + " setting count to: " + r17);
        r6.i(r17);
        goto L23
    L20:
        if ((r15 instanceof a) == false) goto L22;
        r16 = new StringBuilder();
        r16.append("Tag value for tag: \n");
        r16.append(((a) r15).a.toString());
        goto L18
    L5:
        if (r0 == 7) goto L8;
        if (r0 != 1) goto L23;
        goto L8
    }
}
