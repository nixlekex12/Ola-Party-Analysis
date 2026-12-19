package it.sephiroth.android.library.exif2;

import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private static final int[] h = null;
    private static final SimpleDateFormat i = null;
    private static Charset j;
    private final short a;
    private final short b;
    private boolean c;
    private int d;
    private int e;
    private Object f;
    private int g;

    static {
        h = new int[]{0, 1, 1, 2, 4, 8, 0, 1, 0, 4, 8};
        i = new SimpleDateFormat("yyyy:MM:dd kk:mm:ss");
        j = Charset.forName("US-ASCII");
    }

    f(short r1, short r2, int r3, int r4, boolean r5) {
        this.a = r1;
        this.b = r2;
        this.d = r3;
        this.c = r5;
        this.e = r4;
    }

    private boolean a(int r2) {
        if (this.c == true) goto L5;
        return false;
    L5:
        if (this.d == r2) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean b(h[] r10) {
        int r0 = r10.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L16;
        h r3 = r10[r2];
        if (r3.b() < (-2147483648L)) goto L14;
        if (r3.a() < (-2147483648L)) goto L22;
        if (r3.b() > 2147483647L) goto L23;
        if (r3.a() > 2147483647L) goto L24;
        r2 = r2 + 1;
        goto L3
    L24:
        return true;
    L23:
        return true;
    L22:
        return true;
    L14:
        return true;
    L16:
        return false;
    }

    private boolean c(int[] r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r5[r2] < 0) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean d(long[] r9) {
        int r0 = r9.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        long r3 = r9[r2];
        if (r3 < 0) goto L10;
        if (r3 > 4294967295L) goto L16;
        r2 = r2 + 1;
        goto L3
    L16:
        return true;
    L10:
        return true;
    L12:
        return false;
    }

    private boolean e(h[] r10) {
        int r0 = r10.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L16;
        h r3 = r10[r2];
        if (r3.b() < 0) goto L14;
        if (r3.a() < 0) goto L22;
        if (r3.b() > 4294967295L) goto L23;
        if (r3.a() > 4294967295L) goto L24;
        r2 = r2 + 1;
        goto L3
    L24:
        return true;
    L23:
        return true;
    L22:
        return true;
    L14:
        return true;
    L16:
        return false;
    }

    private boolean f(int[] r6) {
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        int r3 = r6[r2];
        if (r3 > 65535) goto L9;
        if (r3 < 0) goto L15;
        r2 = r2 + 1;
        goto L3
    L15:
        return true;
    L9:
        return true;
    L11:
        return false;
    }

    private static String g(short r0) {
        switch(r0) {
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L3;
            case 7: goto L9;
            case 8: goto L3;
            case 9: goto L7;
            case 10: goto L5;
            default: goto L3;
        };
    L3:
        return "";
    L5:
        return "RATIONAL";
    L7:
        return "LONG";
    L9:
        return "UNDEFINED";
    L11:
        return "UNSIGNED_RATIONAL";
    L13:
        return "UNSIGNED_LONG";
    L15:
        return "UNSIGNED_SHORT";
    L17:
        return "ASCII";
    L19:
        return "UNSIGNED_BYTE";
    }

    public static int m(short r1) {
        return h[r1];
    }

    public static boolean v(int r2) {
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L6;
        return true;
    L6:
        if (r2 != 2) goto L8;
        return true;
    L8:
        if (r2 != 3) goto L10;
        return true;
    L10:
        if (r2 == 4) goto L18;
        return false;
    L18:
        return true;
    L14:
        return true;
    }

    public static boolean w(short r2) {
        if (r2 != 1) goto L5;
        return true;
    L5:
        if (r2 != 2) goto L7;
        return true;
    L7:
        if (r2 != 3) goto L9;
        return true;
    L9:
        if (r2 != 4) goto L11;
        return true;
    L11:
        if (r2 != 5) goto L13;
        return true;
    L13:
        if (r2 != 7) goto L15;
        return true;
    L15:
        if (r2 != 9) goto L17;
        return true;
    L17:
        if (r2 == 10) goto L28;
        return false;
    L28:
        return true;
    }

    public boolean A(byte r3) {
        return G(new byte[]{r3});
    }

    public boolean B(int r3) {
        return I(new int[]{r3});
    }

    public boolean C(long r3) {
        return J(new long[]{r3});
    }

    public boolean D(h r3) {
        return K(new h[]{r3});
    }

    public boolean E(Object r6) {
        int r0 = 0;
        if (r6 != null) goto L6;
        return false;
    L6:
        if ((r6 instanceof Short) == false) goto L10;
        return B(((Short) r6).shortValue() & 65535);
    L10:
        if ((r6 instanceof String) == false) goto L14;
        return F((String) r6);
    L14:
        if ((r6 instanceof int[]) == false) goto L18;
        return I((int[]) r6);
    L18:
        if ((r6 instanceof long[]) == false) goto L22;
        return J((long[]) r6);
    L22:
        if ((r6 instanceof h) == false) goto L26;
        return D((h) r6);
    L26:
        if ((r6 instanceof h[]) == false) goto L30;
        return K((h[]) r6);
    L30:
        if ((r6 instanceof byte[]) == false) goto L34;
        return G((byte[]) r6);
    L34:
        if ((r6 instanceof Integer) == false) goto L38;
        return B(((Integer) r6).intValue());
    L38:
        if ((r6 instanceof Long) == false) goto L42;
        return C(((Long) r6).longValue());
    L42:
        if ((r6 instanceof Byte) == false) goto L46;
        return A(((Byte) r6).byteValue());
    L46:
        if ((r6 instanceof Short[]) == false) goto L58;
        Short[] r7 = (Short[]) r6;
        int[] r1 = new int[r7.length];
        int r3 = 0;
    L49:
        if (r3 >= r7.length) goto L56;
        Short r4 = r7[r3];
        if (r4 != null) goto L53;
        int r5 = 0;
    L54:
        r1[r3] = r5;
        r3 = r3 + 1;
        goto L49
    L53:
        r5 = r4.shortValue() & 65535;
        goto L54
    L56:
        return I(r1);
    L58:
        if ((r6 instanceof Integer[]) == false) goto L70;
        Integer[] r8 = (Integer[]) r6;
        int[] r2 = new int[r8.length];
        int r9 = 0;
    L61:
        if (r9 >= r8.length) goto L68;
        Integer r10 = r8[r9];
        if (r10 != null) goto L65;
        int r11 = 0;
    L66:
        r2[r9] = r11;
        r9 = r9 + 1;
        goto L61
    L65:
        r11 = r10.intValue();
        goto L66
    L68:
        return I(r2);
    L70:
        if ((r6 instanceof Long[]) == false) goto L82;
        Long[] r12 = (Long[]) r6;
        long[] r13 = new long[r12.length];
    L73:
        if (r0 >= r12.length) goto L80;
        Long r14 = r12[r0];
        if (r14 != null) goto L77;
        long r15 = 0;
    L78:
        r13[r0] = r15;
        r0 = r0 + 1;
        goto L73
    L77:
        r15 = r14.longValue();
        goto L78
    L80:
        return J(r13);
    L82:
        if ((r6 instanceof Byte[]) == false) goto L93;
        Byte[] r16 = (Byte[]) r6;
        byte[] r17 = new byte[r16.length];
        int r18 = 0;
    L85:
        if (r18 >= r16.length) goto L92;
        Byte r19 = r16[r18];
        if (r19 != null) goto L89;
        byte r20 = 0;
    L90:
        r17[r18] = r20;
        r18 = r18 + 1;
        goto L85
    L89:
        r20 = r19.byteValue();
        goto L90
    L92:
        return G(r17);
    L93:
        return false;
    }

    public boolean F(String r6) {
        short r0 = this.b;
        if (r0 == 2) goto L6;
        if (r0 == 7) goto L6;
        return false;
    L6:
        byte[] r7 = r6.getBytes(j);
        if (r7.length <= 0) goto L15;
        if (r7[r7.length - 1] != 0) goto L11;
    L19:
        int r1 = r7.length;
        if (a(r1) == false) goto L22;
        return false;
    L22:
        this.d = r1;
        this.f = r7;
        return true;
    L11:
        if (this.b == 7) goto L19;
        r7 = Arrays.copyOf(r7, r7.length + 1);
        goto L19
    L15:
        if (this.b != 2) goto L19;
        if (this.d != 1) goto L19;
        r7 = new byte[]{0};
        goto L19
    }

    public boolean G(byte[] r3) {
        return H(r3, 0, r3.length);
    }

    public boolean H(byte[] r5, int r6, int r7) {
        if (a(r7) == false) goto L5;
        return false;
    L5:
        short r0 = this.b;
        if (r0 != 1) goto L8;
    L10:
        byte[] r1 = new byte[r7];
        this.f = r1;
        System.arraycopy(r5, r6, r1, 0, r7);
        this.d = r7;
        return true;
    L8:
        if (r0 == 7) goto L10;
        return false;
    }

    public boolean I(int[] r6) {
        int r1 = 0;
        if (a(r6.length) == false) goto L5;
        return false;
    L5:
        short r0 = this.b;
        if (r0 != 3) goto L8;
    L11:
        if (r0 != 3) goto L16;
        if (f(r6) == false) goto L16;
        return false;
    L16:
        if (this.b == 4) goto L18;
    L20:
        long[] r2 = new long[r6.length];
    L22:
        if (r1 >= r6.length) goto L24;
        r2[r1] = r6[r1];
        r1 = r1 + 1;
        goto L22
    L24:
        this.f = r2;
        this.d = r6.length;
        return true;
    L18:
        if (c(r6) == false) goto L20;
        return false;
    L8:
        if (r0 == 9) goto L11;
        if (r0 == 4) goto L11;
        return false;
    }

    public boolean J(long[] r4) {
        if (a(r4.length) == false) goto L5;
    L12:
        return false;
    L5:
        if (this.b != 4) goto L12;
        if (d(r4) == false) goto L10;
        return false;
    L10:
        this.f = r4;
        this.d = r4.length;
        return true;
    }

    public boolean K(h[] r5) {
        if (a(r5.length) == false) goto L5;
        return false;
    L5:
        short r0 = this.b;
        if (r0 == 5) goto L9;
        if (r0 == 10) goto L9;
        return false;
    L9:
        if (r0 != 5) goto L14;
        if (e(r5) == false) goto L14;
        return false;
    L14:
        if (this.b == 10) goto L16;
    L18:
        this.f = r5;
        this.d = r5.length;
        return true;
    L16:
        if (b(r5) == false) goto L18;
        return false;
    }

    public boolean equals(Object r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if ((r4 instanceof f) == false) goto L44;
        f r5 = (f) r4;
        if (r5.a == this.a) goto L10;
        return false;
    L10:
        if (r5.d == this.d) goto L12;
        return false;
    L12:
        if (r5.b != this.b) goto L48;
        Object r1 = this.f;
        Object r6 = r5.f;
        if (r1 == null) goto L41;
        if (r6 != null) goto L19;
        return false;
    L19:
        if ((r1 instanceof long[]) == false) goto L26;
        if ((r6 instanceof long[]) == true) goto L24;
        return false;
    L24:
        return Arrays.equals((long[]) r1, (long[]) r6);
    L26:
        if ((r1 instanceof h[]) == false) goto L33;
        if ((r6 instanceof h[]) == true) goto L31;
        return false;
    L31:
        return Arrays.equals((h[]) r1, (h[]) r6);
    L33:
        if ((r1 instanceof byte[]) == false) goto L40;
        if ((r6 instanceof byte[]) == true) goto L38;
        return false;
    L38:
        return Arrays.equals((byte[]) r1, (byte[]) r6);
    L40:
        return r1.equals(r6);
    L41:
        if (r6 != null) goto L47;
        return true;
    L47:
        return false;
    L48:
        return false;
    L44:
        return false;
    }

    public String h() {
        Object r0 = this.f;
        if (r0 != null) goto L6;
        return "";
    L6:
        if ((r0 instanceof byte[]) == false) goto L14;
        if (this.b != 2) goto L12;
        return new String((byte[]) r0, j);
    L12:
        return Arrays.toString((byte[]) r0);
    L14:
        if ((r0 instanceof long[]) == false) goto L22;
        int r1 = ((long[]) r0).length;
        long[] r2 = (long[]) r0;
        if (r1 != 1) goto L20;
        return String.valueOf(r2[0]);
    L20:
        return Arrays.toString(r2);
    L22:
        if ((r0 instanceof Object[]) == false) goto L33;
        int r3 = ((Object[]) r0).length;
        Object[] r4 = (Object[]) r0;
        if (r3 != 1) goto L31;
        Object r5 = r4[0];
        if (r5 != null) goto L29;
        return "";
    L29:
        return r5.toString();
    L31:
        return Arrays.toString(r4);
    L33:
        return r0.toString();
    }

    protected void i(int r1) {
        this.d = r1;
    }

    public int j() {
        return this.d;
    }

    public int k() {
        return j() * m(l());
    }

    public short l() {
        return this.b;
    }

    public int n() {
        return this.e;
    }

    protected int o() {
        return this.g;
    }

    public short p() {
        return this.a;
    }

    public int q(int r4) {
        int[] r0 = r();
        if (r0 != null) goto L5;
        return r4;
    L5:
        if (r0.length >= 1) goto L8;
        return r4;
    L8:
        return r0[0];
    }

    public int[] r() {
        Object r0 = this.f;
        int[] r1 = null;
        if (r0 != null) goto L6;
        return null;
    L6:
        if ((r0 instanceof long[]) == false) goto L11;
        long[] r2 = (long[]) r0;
        r1 = new int[r2.length];
        int r3 = 0;
    L9:
        if (r3 >= r2.length) goto L11;
        r1[r3] = (int) r2[r3];
        r3 = r3 + 1;
    L11:
        return r1;
    }

    protected long s(int r4) {
        Object r0 = this.f;
        if ((r0 instanceof long[]) == false) goto L7;
        return ((long[]) r0)[r4];
    L7:
        if ((r0 instanceof byte[]) == false) goto L11;
        return ((byte[]) r0)[r4];
    L11:
        throw new IllegalArgumentException("Cannot get integer value from " + g(this.b));
    }

    protected boolean t() {
        return this.c;
    }

    public String toString() {
        return String.format("tag id: %04X\n", new Object[]{Short.valueOf(this.a)}) + "ifd id: " + this.e + "\ntype: " + g(this.b) + "\ncount: " + this.d + "\noffset: " + this.g + "\nvalue: " + h() + "\n";
    }

    public boolean u() {
        if (this.f == null) goto L5;
        return true;
    L5:
        return false;
    }

    protected void x(boolean r1) {
        this.c = r1;
    }

    protected void y(int r1) {
        this.e = r1;
    }

    protected void z(int r1) {
        this.g = r1;
    }
}
