package com.google.gson.stream;

import com.google.gson.internal.e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Closeable {
    private static final char[] q = null;
    private final Reader a;
    private boolean b;
    private final char[] c;
    private int d;
    private int f;
    private int g;
    private int h;
    int i;
    private long j;
    private int k;
    private String l;
    private int[] m;
    private int n;
    private String[] o;
    private int[] p;

    /* JADX INFO: renamed from: com.google.gson.stream.a$a, reason: collision with other inner class name */
    class C0386a extends e {
        C0386a() {
        }

        @Override // com.google.gson.internal.e
        public void a(a r4) throws IOException {
            if ((r4 instanceof com.google.gson.internal.bind.e) == false) goto L6;
            ((com.google.gson.internal.bind.e) r4).m0();
            return;
        L6:
            int r0 = r4.i;
            if (r0 != 0) goto L10;
            r0 = r4.e();
        L10:
            if (r0 != 13) goto L14;
            int r1 = 9;
        L12:
            r4.i = r1;
            return;
        L14:
            if (r0 != 12) goto L17;
            r1 = 8;
            goto L12
        L17:
            if (r0 != 14) goto L21;
            r1 = 10;
            goto L12
        L21:
            throw new IllegalStateException("Expected a name but was " + r4.R() + r4.n());
        }
    }

    static {
        q = ")]}'\n".toCharArray();
        e.a = new C0386a();
    }

    public a(Reader r5) {
        this.c = new char[Segment.SHARE_MINIMUM];
        int[] r1 = new int[32];
        this.m = r1;
        int r2 = this.n;
        this.n = r2 + 1;
        r1[r2] = 6;
        this.o = new String[32];
        this.p = new int[32];
        if (r5 == null) goto L7;
        this.a = r5;
        return;
    L7:
        throw new NullPointerException("in == null");
    }

    private int B(boolean r8) throws IOException {
        char[] r0 = this.c;
    L3:
        int r1 = this.d;
    L4:
        int r2 = this.f;
    L6:
        if (r1 != r2) goto L15;
        this.d = r1;
        if (i(1) == false) goto L9;
        r1 = this.d;
        r2 = this.f;
        goto L15
    L9:
        if (r8 == true) goto L13;
        return -1;
    L13:
        throw new EOFException("End of input" + n());
    L15:
        int r4 = r1 + 1;
        char r3 = r0[r1];
        if (r3 != '\n') goto L19;
        this.g++;
        this.h = r4;
    L47:
        r1 = r4;
        goto L6
    L19:
        if (r3 == ' ') goto L47;
        if (r3 == '\r') goto L47;
        if (r3 == '\t') goto L47;
        if (r3 != '/') goto L43;
        this.d = r4;
        if (r4 != r2) goto L32;
        this.d = r4 - 1;
        boolean r5 = i(2);
        this.d++;
        if (r5 == true) goto L32;
        return r3;
    L32:
        c();
        int r6 = this.d;
        char r7 = r0[r6];
        if (r7 != '*') goto L34;
        this.d = r6 + 1;
        if (e0("*/") == false) goto L42;
        r1 = this.d + 2;
        goto L4
    L42:
        throw i0("Unterminated comment");
    L34:
        if (r7 != '/') goto L35;
        this.d = r6 + 1;
    L37:
        f0();
        goto L3
    L35:
        return r3;
    L43:
        this.d = r4;
        if (r3 != '#') goto L46;
        c();
        goto L37
    L46:
        return r3;
    }

    private String K(char r10) throws IOException {
        char[] r0 = this.c;
        StringBuilder r1 = null;
    L3:
        int r2 = this.d;
        int r3 = this.f;
    L5:
        if (r2 >= r3) goto L24;
        int r7 = r2 + 1;
        char r4 = r0[r2];
        if (r4 == r10) goto L8;
        if (r4 == '\\') goto L16;
        if (r4 != '\n') goto L23;
        this.g++;
        this.h = r7;
    L23:
        r2 = r7;
        goto L5
    L16:
        this.d = r7;
        int r8 = (r7 - r2) - 1;
        if (r1 != null) goto L19;
        r1 = new StringBuilder(Math.max((r8 + 1) * 2, 16));
    L19:
        r1.append(r0, r2, r8);
        r1.append(b0());
        goto L3
    L8:
        this.d = r7;
        int r9 = (r7 - r2) - 1;
        if (r1 == null) goto L11;
        r1.append(r0, r2, r9);
        return r1.toString();
    L11:
        return new String(r0, r2, r9);
    L24:
        if (r1 != null) goto L26;
        r1 = new StringBuilder(Math.max((r2 - r2) * 2, 16));
    L26:
        r1.append(r0, r2, r2 - r2);
        this.d = r2;
        if (i(1) == true) goto L3;
        throw i0("Unterminated string");
    }

    private String Q() throws IOException {
        int r0 = 0;
        StringBuilder r1 = null;
    L3:
        int r2 = 0;
    L4:
        int r3 = this.d;
        if ((r3 + r2) < this.f) goto L6;
        if (r2 >= this.c.length) goto L41;
        if (i(r2 + 1) == true) goto L4;
    L40:
        r0 = r2;
    L45:
        if (r1 != null) goto L47;
        String r4 = new String(this.c, this.d, r0);
    L48:
        this.d += r0;
        return r4;
    L47:
        r1.append(this.c, this.d, r0);
        r4 = r1.toString();
        goto L48
    L41:
        if (r1 != null) goto L43;
        r1 = new StringBuilder(Math.max(r2, 16));
    L43:
        r1.append(this.c, this.d, r2);
        this.d += r2;
        if (i(1) == true) goto L3;
    L6:
        char r5 = this.c[r3 + r2];
        if (r5 == '\t') goto L40;
        if (r5 == '\n') goto L40;
        if (r5 == '\f') goto L40;
        if (r5 == '\r') goto L40;
        if (r5 == ' ') goto L40;
        if (r5 == '#') goto L34;
        if (r5 == ',') goto L40;
        if (r5 == '/') goto L34;
        if (r5 == '=') goto L34;
        if (r5 == '{') goto L40;
        if (r5 == '}') goto L40;
        if (r5 == ':') goto L40;
        if (r5 == ';') goto L34;
        switch(r5) {
            case 91: goto L40;
            case 92: goto L34;
            case 93: goto L40;
            default: goto L33;
        };
    L33:
        r2 = r2 + 1;
    L34:
        c();
        goto L40
    }

    private int V() throws IOException {
        char r0 = this.c[this.d];
        if (r0 != 't') goto L5;
    L20:
        int r1 = 5;
        String r2 = "true";
        String r3 = "TRUE";
    L21:
        int r4 = r2.length();
        int r5 = 1;
    L22:
        if (r5 >= r4) goto L35;
        if ((this.d + r5) >= this.f) goto L26;
    L28:
        char r6 = this.c[this.d + r5];
        if (r6 == r2.charAt(r5)) goto L33;
        if (r6 == r3.charAt(r5)) goto L33;
        return 0;
    L33:
        r5 = r5 + 1;
        goto L22
    L26:
        if (i(r5 + 1) == true) goto L28;
        return 0;
    L35:
        if ((this.d + r4) < this.f) goto L39;
        if (i(r4 + 1) == true) goto L39;
    L41:
        this.d += r4;
        this.i = r1;
        return r1;
    L39:
        if (m(this.c[this.d + r4]) == false) goto L41;
        return 0;
    L5:
        if (r0 == 'T') goto L20;
        if (r0 != 'f') goto L10;
    L19:
        r1 = 6;
        r2 = "false";
        r3 = "FALSE";
        goto L21
    L10:
        if (r0 == 'F') goto L19;
        if (r0 != 'n') goto L15;
    L18:
        r1 = 7;
        r2 = "null";
        r3 = "NULL";
        goto L21
    L15:
        if (r0 == 'N') goto L18;
        return 0;
    }

    private int W() throws IOException {
        char[] r1 = this.c;
        int r2 = this.d;
        int r3 = this.f;
        int r7 = 0;
        int r8 = 0;
        char r9 = 0;
        boolean r10 = true;
        long r11 = 0;
        boolean r13 = false;
    L4:
        if ((r2 + r8) == r3) goto L6;
    L12:
        char r14 = r1[r2 + r8];
        if (r14 != '+') goto L15;
        r7 = 0;
        if (r9 != 5) goto L102;
    L100:
        r9 = 6;
    L101:
        r8 = r8 + 1;
        goto L4
    L102:
        return 0;
    L15:
        if (r14 != 'E') goto L17;
    L91:
        r7 = 0;
        if (r9 != 2) goto L94;
    L97:
        r9 = 5;
        goto L101
    L94:
        if (r9 == 4) goto L97;
        return 0;
    L17:
        if (r14 == 'e') goto L91;
        if (r14 != '-') goto L21;
        r7 = 0;
        if (r9 != 0) goto L88;
        r9 = 1;
        r13 = true;
        goto L101
    L88:
        if (r9 == 5) goto L100;
        return 0;
    L21:
        if (r14 != '.') goto L23;
        r7 = 0;
        if (r9 != 2) goto L84;
        r9 = 3;
        goto L101
    L84:
        return 0;
    L23:
        if (r14 < '0') goto L55;
        if (r14 > '9') goto L55;
        if (r9 == 1) goto L52;
        if (r9 == 0) goto L52;
        if (r9 == 2) goto L32;
        if (r9 != 3) goto L46;
        r7 = 0;
        r9 = 4;
        goto L101
    L46:
        if (r9 != 5) goto L48;
    L51:
        r7 = 0;
        r9 = 7;
        goto L101
    L48:
        if (r9 == 6) goto L51;
    L50:
        r7 = 0;
        goto L101
    L32:
        if (r11 == 0) goto L33;
        long r4 = (10 * r11) - ((long) (r14 - '0'));
        if (r11 > _BufferKt.OVERFLOW_ZONE) goto L42;
        if (r11 == _BufferKt.OVERFLOW_ZONE) goto L39;
    L41:
        boolean r12 = false;
    L43:
        r10 = r10 & r12;
        r11 = r4;
        goto L50
    L39:
        if (r4 >= r11) goto L41;
    L42:
        r12 = true;
        goto L43
    L33:
        return 0;
    L52:
        r11 = -(r14 - '0');
        r7 = 0;
        r9 = 2;
    L55:
        if (m(r14) == true) goto L79;
    L56:
        if (r9 != 2) goto L70;
        if (r10 == false) goto L70;
        if (r11 != Long.MIN_VALUE) goto L62;
        if (r13 == false) goto L70;
    L62:
        if (r11 != 0) goto L64;
        if (r13 == true) goto L70;
    L64:
        if (r13 == true) goto L67;
        r11 = -r11;
    L67:
        this.j = r11;
        this.d += r8;
        int r5 = 15;
    L68:
        this.i = r5;
        return r5;
    L70:
        if (r9 != 2) goto L72;
    L78:
        this.k = r8;
        r5 = 16;
        goto L68
    L72:
        if (r9 == 4) goto L78;
        if (r9 == 7) goto L78;
        return 0;
    L79:
        return 0;
    L6:
        if (r8 == r1.length) goto L7;
        if (i(r8 + 1) == false) goto L56;
        r2 = this.d;
        r3 = this.f;
        goto L12
    L7:
        return r7;
    }

    private void a0(int r4) {
        int r0 = this.n;
        int[] r1 = this.m;
        if (r0 != r1.length) goto L5;
        int r2 = r0 * 2;
        this.m = Arrays.copyOf(r1, r2);
        this.p = Arrays.copyOf(this.p, r2);
        this.o = (String[]) Arrays.copyOf(this.o, r2);
    L5:
        int[] r3 = this.m;
        int r5 = this.n;
        this.n = r5 + 1;
        r3[r5] = r4;
    }

    private char b0() throws IOException {
        if (this.d == this.f) goto L5;
    L9:
        char[] r0 = this.c;
        int r1 = this.d;
        int r4 = r1 + 1;
        this.d = r4;
        char r2 = r0[r1];
        if (r2 != '\n') goto L12;
        this.g++;
        this.h = r4;
    L73:
        return r2;
    L12:
        if (r2 == '\"') goto L73;
        if (r2 == '\'') goto L73;
        if (r2 == '/') goto L73;
        if (r2 == '\\') goto L73;
        if (r2 != 'b') goto L22;
        return '\b';
    L22:
        if (r2 != 'f') goto L24;
        return '\f';
    L24:
        if (r2 != 'n') goto L26;
        return '\n';
    L26:
        if (r2 != 'r') goto L28;
        return '\r';
    L28:
        if (r2 != 't') goto L30;
        return '\t';
    L30:
        if (r2 != 'u') goto L62;
        if ((r4 + 4) > this.f) goto L34;
    L38:
        char r3 = 0;
        int r5 = this.d;
        int r6 = r5 + 4;
    L39:
        if (r5 >= r6) goto L59;
        char r7 = this.c[r5];
        char r8 = (char) (r3 << 4);
        if (r7 < '0') goto L47;
        if (r7 > '9') goto L47;
        int r9 = r7 - '0';
    L45:
        r3 = (char) (r8 + r9);
        r5 = r5 + 1;
    L47:
        if (r7 < 'a') goto L52;
        if (r7 > 'f') goto L52;
        int r10 = r7 - 'a';
    L50:
        r9 = r10 + 10;
    L52:
        if (r7 < 'A') goto L58;
        if (r7 > 'F') goto L58;
        r10 = r7 - 'A';
    L58:
        throw new NumberFormatException("\\u" + new String(this.c, this.d, 4));
    L59:
        this.d += 4;
        return r3;
    L34:
        if (i(4) == true) goto L38;
        throw i0("Unterminated escape sequence");
    L62:
        throw i0("Invalid escape sequence");
    L5:
        if (i(1) == true) goto L9;
        throw i0("Unterminated escape sequence");
    }

    private void c() throws IOException {
        if (this.b == false) goto L6;
        return;
    L6:
        throw i0("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    private void d() throws IOException {
        B(true);
        int r1 = this.d - 1;
        this.d = r1;
        char[] r0 = q;
        if ((r1 + r0.length) > this.f) goto L5;
    L7:
        int r2 = 0;
    L8:
        char[] r3 = q;
        if (r2 >= r3.length) goto L14;
        if (this.c[this.d + r2] != r3[r2]) goto L12;
        r2 = r2 + 1;
        goto L8
    L12:
        return;
    L14:
        this.d += r3.length;
        return;
    L5:
        if (i(r0.length) == true) goto L7;
    }

    private void d0(char r7) throws IOException {
        char[] r0 = this.c;
    L3:
        int r1 = this.d;
        int r2 = this.f;
    L5:
        if (r1 >= r2) goto L17;
        int r4 = r1 + 1;
        char r3 = r0[r1];
        if (r3 == r7) goto L8;
        if (r3 == '\\') goto L12;
        if (r3 != '\n') goto L16;
        this.g++;
        this.h = r4;
    L16:
        r1 = r4;
        goto L5
    L12:
        this.d = r4;
        b0();
        goto L3
    L8:
        this.d = r4;
        return;
    L17:
        this.d = r1;
        if (i(1) == true) goto L3;
        throw i0("Unterminated string");
    }

    private boolean e0(String r7) throws IOException {
        int r0 = r7.length();
    L3:
        int r3 = 0;
        if ((this.d + r0) > this.f) goto L6;
    L9:
        char[] r1 = this.c;
        int r2 = this.d;
        if (r1[r2] != '\n') goto L12;
        this.g++;
        this.h = r2 + 1;
    L15:
        this.d++;
    L12:
        if (r3 >= r0) goto L17;
        if (this.c[this.d + r3] != r7.charAt(r3)) goto L15;
        r3 = r3 + 1;
        goto L12
    L17:
        return true;
    L6:
        if (i(r0) == true) goto L9;
        return false;
    }

    private void f0() throws IOException {
    L3:
        if (this.d >= this.f) goto L5;
    L6:
        char[] r0 = this.c;
        int r1 = this.d;
        int r3 = r1 + 1;
        this.d = r3;
        char r2 = r0[r1];
        if (r2 == '\n') goto L8;
        if (r2 != '\r') goto L3;
        return;
    L8:
        this.g++;
        this.h = r3;
        return;
    L5:
        if (i(1) == true) goto L6;
    }

    private void g0() throws IOException {
    L2:
        int r0 = 0;
    L3:
        int r1 = this.d;
        if ((r1 + r0) >= this.f) goto L36;
        char r2 = this.c[r1 + r0];
        if (r2 == '\t') goto L34;
        if (r2 == '\n') goto L34;
        if (r2 == '\f') goto L34;
        if (r2 == '\r') goto L34;
        if (r2 == ' ') goto L34;
        if (r2 == '#') goto L33;
        if (r2 == ',') goto L34;
        if (r2 == '/') goto L33;
        if (r2 == '=') goto L33;
        if (r2 == '{') goto L34;
        if (r2 == '}') goto L34;
        if (r2 == ':') goto L34;
        if (r2 == ';') goto L33;
        switch(r2) {
            case 91: goto L34;
            case 92: goto L33;
            case 93: goto L34;
            default: goto L32;
        };
    L32:
        r0 = r0 + 1;
    L33:
        c();
    L34:
        this.d += r0;
        return;
    L36:
        this.d = r1 + r0;
        if (i(1) == true) goto L2;
    }

    private boolean i(int r8) throws IOException {
        char[] r0 = this.c;
        int r1 = this.h;
        int r2 = this.d;
        this.h = r1 - r2;
        int r3 = this.f;
        if (r3 == r2) goto L5;
        int r4 = r3 - r2;
        this.f = r4;
        System.arraycopy(r0, r2, r0, 0, r4);
    L6:
        this.d = 0;
    L7:
        Reader r5 = this.a;
        int r6 = this.f;
        int r7 = r5.read(r0, r6, r0.length - r6);
        if (r7 == (-1)) goto L19;
        int r9 = this.f + r7;
        this.f = r9;
        if (this.g != 0) goto L17;
        int r10 = this.h;
        if (r10 != 0) goto L17;
        if (r9 <= 0) goto L17;
        if (r0[0] != 65279) goto L17;
        this.d++;
        this.h = r10 + 1;
        r8 = r8 + 1;
    L17:
        if (r9 < r8) goto L7;
        return true;
    L19:
        return false;
    L5:
        this.f = 0;
        goto L6
    }

    private IOException i0(String r3) throws IOException {
        throw new MalformedJsonException(r3 + n());
    }

    private boolean m(char r2) throws IOException {
        if (r2 != '\t') goto L5;
        return false;
    L5:
        if (r2 != '\n') goto L7;
        return false;
    L7:
        if (r2 != '\f') goto L9;
        return false;
    L9:
        if (r2 != '\r') goto L11;
        return false;
    L11:
        if (r2 != ' ') goto L13;
        return false;
    L13:
        if (r2 != '#') goto L15;
    L31:
        c();
        return false;
    L15:
        if (r2 != ',') goto L17;
        return false;
    L17:
        if (r2 == '/') goto L31;
        if (r2 == '=') goto L31;
        if (r2 != '{') goto L23;
        return false;
    L23:
        if (r2 != '}') goto L25;
        return false;
    L25:
        if (r2 != ':') goto L27;
        return false;
    L27:
        if (r2 == ';') goto L31;
        switch(r2) {
            case 91: goto L43;
            case 92: goto L31;
            case 93: goto L43;
            default: goto L29;
        };
    L29:
        return true;
    L43:
        return false;
    }

    public void C() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 7) goto L10;
        this.i = 0;
        int[] r1 = this.p;
        int r2 = this.n - 1;
        r1[r2] = r1[r2] + 1;
        return;
    L10:
        throw new IllegalStateException("Expected null but was " + R() + n());
    }

    public String D() {
        StringBuilder r0 = new StringBuilder();
        r0.append('$');
        int r1 = this.n;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L21;
        int r3 = this.m[r2];
        if (r3 != 1) goto L7;
    L18:
        r0.append('[');
        r0.append(this.p[r2]);
        r0.append(']');
    L19:
        r2 = r2 + 1;
        goto L3
    L7:
        if (r3 == 2) goto L18;
        if (r3 != 3) goto L11;
    L15:
        r0.append('.');
        String r4 = this.o[r2];
        if (r4 == null) goto L19;
        r0.append(r4);
        goto L19
    L11:
        if (r3 == 4) goto L15;
        if (r3 == 5) goto L15;
    L21:
        return r0.toString();
    }

    public String O() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 10) goto L9;
        String r1 = Q();
    L24:
        this.i = 0;
        int[] r2 = this.p;
        int r3 = this.n - 1;
        r2[r3] = r2[r3] + 1;
        return r1;
    L9:
        if (r0 != 8) goto L13;
        char r4 = '\'';
    L11:
        r1 = K(r4);
        goto L24
    L13:
        if (r0 != 9) goto L16;
        r4 = '\"';
        goto L11
    L16:
        if (r0 != 11) goto L19;
        r1 = this.l;
        this.l = null;
        goto L24
    L19:
        if (r0 != 15) goto L22;
        r1 = Long.toString(this.j);
        goto L24
    L22:
        if (r0 != 16) goto L27;
        r1 = new String(this.c, this.d, this.k);
        this.d += this.k;
        goto L24
    L27:
        throw new IllegalStateException("Expected a string but was " + R() + n());
    }

    public JsonToken R() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L5;
        r0 = e();
    L5:
        switch(r0) {
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L21;
            case 5: goto L19;
            case 6: goto L19;
            case 7: goto L17;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L15;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L13;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L11;
            case 17: goto L9;
            default: goto L7;
        };
    L7:
        throw new AssertionError();
    L9:
        return JsonToken.END_DOCUMENT;
    L11:
        return JsonToken.NUMBER;
    L13:
        return JsonToken.NAME;
    L15:
        return JsonToken.STRING;
    L17:
        return JsonToken.NULL;
    L19:
        return JsonToken.BOOLEAN;
    L21:
        return JsonToken.END_ARRAY;
    L23:
        return JsonToken.BEGIN_ARRAY;
    L25:
        return JsonToken.END_OBJECT;
    L27:
        return JsonToken.BEGIN_OBJECT;
    }

    public void a() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 3) goto L10;
        a0(1);
        this.p[this.n - 1] = 0;
        this.i = 0;
        return;
    L10:
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + R() + n());
    }

    public void b() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 1) goto L10;
        a0(3);
        this.i = 0;
        return;
    L10:
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + R() + n());
    }

    public final void c0(boolean r1) {
        this.b = r1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.a.close();
    }

    int e() throws IOException {
        int[] r0 = this.m;
        int r1 = this.n;
        int r2 = r0[r1 - 1];
        if (r2 != 1) goto L5;
        r0[r1 - 1] = 2;
    L47:
        int r3 = B(true);
        if (r3 == 34) goto L84;
        if (r3 == 39) goto L82;
        if (r3 == 44) goto L75;
        if (r3 == 59) goto L75;
        if (r3 == 91) goto L73;
        if (r3 != 93) goto L56;
        if (r2 != 1) goto L75;
        this.i = 4;
        return 4;
    L56:
        if (r3 == 123) goto L68;
        this.d--;
        int r4 = V();
        if (r4 == 0) goto L60;
        return r4;
    L60:
        int r5 = W();
        if (r5 == 0) goto L64;
        return r5;
    L64:
        if (m(this.c[this.d]) == false) goto L67;
        c();
        int r6 = 10;
    L43:
        this.i = r6;
        return r6;
    L67:
        throw i0("Expected value");
    L68:
        this.i = 1;
        return 1;
    L73:
        this.i = 3;
        return 3;
    L75:
        if (r2 == 1) goto L80;
        if (r2 == 2) goto L80;
        throw i0("Unexpected value");
    L80:
        c();
        this.d--;
        this.i = 7;
        return 7;
    L82:
        c();
        this.i = 8;
        return 8;
    L84:
        r6 = 9;
        goto L43
    L5:
        if (r2 != 2) goto L16;
        int r7 = B(true);
        if (r7 == 44) goto L47;
        if (r7 == 59) goto L14;
        if (r7 != 93) goto L13;
        this.i = 4;
        return 4;
    L13:
        throw i0("Unterminated array");
    L14:
        c();
        goto L47
    L16:
        if (r2 == 3) goto L87;
        if (r2 == 5) goto L87;
        if (r2 != 4) goto L34;
        r0[r1 - 1] = 5;
        int r8 = B(true);
        if (r8 == 58) goto L47;
        if (r8 != 61) goto L32;
        c();
        if (this.d >= this.f) goto L27;
    L28:
        char[] r9 = this.c;
        int r10 = this.d;
        if (r9[r10] != '>') goto L47;
        this.d = r10 + 1;
        goto L47
    L27:
        if (i(1) == false) goto L47;
    L32:
        throw i0("Expected ':'");
    L34:
        if (r2 == 6) goto L36;
        if (r2 == 7) goto L41;
        if (r2 != 8) goto L47;
        throw new IllegalStateException("JsonReader is closed");
    L41:
        if (B(false) != (-1)) goto L45;
        r6 = 17;
        goto L43
    L45:
        c();
        this.d--;
        goto L47
    L36:
        if (this.b == false) goto L38;
        d();
    L38:
        this.m[this.n - 1] = 7;
    L87:
        r0[r1 - 1] = 4;
        if (r2 != 5) goto L98;
        int r11 = B(true);
        if (r11 == 44) goto L98;
        if (r11 == 59) goto L97;
        if (r11 != 125) goto L96;
        this.i = 2;
        return 2;
    L96:
        throw i0("Unterminated object");
    L97:
        c();
    L98:
        int r12 = B(true);
        if (r12 == 34) goto L114;
        if (r12 != 39) goto L102;
        c();
        r6 = 12;
        goto L43
    L102:
        if (r12 == 125) goto L108;
        c();
        this.d--;
        if (m((char) r12) == false) goto L107;
        r6 = 14;
        goto L43
    L107:
        throw i0("Expected name");
    L108:
        if (r2 == 5) goto L112;
        this.i = 2;
        return 2;
    L112:
        throw i0("Expected name");
    L114:
        r6 = 13;
        goto L43
    }

    public void g() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 4) goto L10;
        int r1 = this.n - 1;
        this.n = r1;
        int[] r2 = this.p;
        int r3 = r1 - 1;
        r2[r3] = r2[r3] + 1;
        this.i = 0;
        return;
    L10:
        throw new IllegalStateException("Expected END_ARRAY but was " + R() + n());
    }

    public void h() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 2) goto L10;
        int r1 = this.n - 1;
        this.n = r1;
        this.o[r1] = null;
        int[] r2 = this.p;
        int r3 = r1 - 1;
        r2[r3] = r2[r3] + 1;
        this.i = 0;
        return;
    L10:
        throw new IllegalStateException("Expected END_OBJECT but was " + R() + n());
    }

    public void h0() throws IOException {
        int r1 = 0;
    L3:
        int r2 = this.i;
        if (r2 != 0) goto L7;
        r2 = e();
    L7:
        if (r2 != 3) goto L10;
        a0(1);
    L9:
        r1 = r1 + 1;
    L40:
        this.i = 0;
        if (r1 != 0) goto L3;
        int[] r0 = this.p;
        int r3 = this.n;
        int r4 = r3 - 1;
        r0[r4] = r0[r4] + 1;
        this.o[r3 - 1] = "null";
        return;
    L10:
        if (r2 != 1) goto L13;
        a0(3);
        goto L9
    L13:
        if (r2 != 4) goto L16;
    L14:
        this.n--;
        r1 = r1 - 1;
        goto L40
    L16:
        if (r2 == 2) goto L14;
        if (r2 != 14) goto L21;
    L39:
        g0();
        goto L40
    L21:
        if (r2 == 10) goto L39;
        if (r2 != 8) goto L26;
    L37:
        char r5 = '\'';
    L38:
        d0(r5);
        goto L40
    L26:
        if (r2 == 12) goto L37;
        if (r2 != 9) goto L31;
    L36:
        r5 = '\"';
        goto L38
    L31:
        if (r2 == 13) goto L36;
        if (r2 != 16) goto L40;
        this.d += this.k;
        goto L40
    }

    public boolean j() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 2) goto L8;
    L10:
        return false;
    L8:
        if (r0 == 4) goto L10;
        return true;
    }

    public final boolean k() {
        return this.b;
    }

    String n() {
        return " at line " + (this.g + 1) + " column " + ((this.d - this.h) + 1) + " path " + D();
    }

    public boolean p() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 5) goto L10;
        this.i = 0;
        int[] r1 = this.p;
        int r2 = this.n - 1;
        r1[r2] = r1[r2] + 1;
        return true;
    L10:
        if (r0 != 6) goto L14;
        this.i = 0;
        int[] r3 = this.p;
        int r4 = this.n - 1;
        r3[r4] = r3[r4] + 1;
        return false;
    L14:
        throw new IllegalStateException("Expected a boolean but was " + R() + n());
    }

    public double s() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 15) goto L10;
        this.i = 0;
        int[] r1 = this.p;
        int r2 = this.n - 1;
        r1[r2] = r1[r2] + 1;
        return this.j;
    L10:
        if (r0 != 16) goto L13;
        this.l = new String(this.c, this.d, this.k);
        this.d += this.k;
    L29:
        this.i = 11;
        double r3 = Double.parseDouble(this.l);
        if (this.b == false) goto L32;
    L38:
        this.l = null;
        this.i = 0;
        int[] r4 = this.p;
        int r5 = this.n - 1;
        r4[r5] = r4[r5] + 1;
        return r3;
    L32:
        if (Double.isNaN(r3) == true) goto L37;
        if (Double.isInfinite(r3) == false) goto L38;
    L37:
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + r3 + n());
    L13:
        if (r0 != 8) goto L15;
    L24:
        if (r0 != 8) goto L26;
        char r6 = '\'';
    L27:
        String r7 = K(r6);
    L28:
        this.l = r7;
        goto L29
    L26:
        r6 = '\"';
        goto L27
    L15:
        if (r0 == 9) goto L24;
        if (r0 != 10) goto L20;
        r7 = Q();
        goto L28
    L20:
        if (r0 == 11) goto L29;
        throw new IllegalStateException("Expected a double but was " + R() + n());
    }

    public String toString() {
        return getClass().getSimpleName() + n();
    }

    public int u() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 15) goto L14;
        long r1 = this.j;
        int r4 = (int) r1;
        if (r1 != r4) goto L12;
        this.i = 0;
        int[] r2 = this.p;
        int r3 = this.n - 1;
        r2[r3] = r2[r3] + 1;
        return r4;
    L12:
        throw new NumberFormatException("Expected an int but was " + this.j + n());
    L14:
        if (r0 != 16) goto L17;
        this.l = new String(this.c, this.d, this.k);
        this.d += this.k;
    L34:
        this.i = 11;
        double r5 = Double.parseDouble(this.l);
        int r6 = (int) r5;
        if (r6 != r5) goto L39;
        this.l = null;
        this.i = 0;
        int[] r7 = this.p;
        int r8 = this.n - 1;
        r7[r8] = r7[r8] + 1;
        return r6;
    L39:
        throw new NumberFormatException("Expected an int but was " + this.l + n());
    L17:
        if (r0 != 8) goto L19;
    L24:
        if (r0 != 10) goto L27;
        String r9 = Q();
    L26:
        this.l = r9;
        int r10 = Integer.parseInt(this.l);     // Catch: NumberFormatException -> L33
        this.i = 0;     // Catch: NumberFormatException -> L33
        int[] r11 = this.p;     // Catch: NumberFormatException -> L33
        int r12 = this.n - 1;     // Catch: NumberFormatException -> L33
        r11[r12] = r11[r12] + 1;     // Catch: NumberFormatException -> L33
        return r10;
    L27:
        if (r0 != 8) goto L29;
        char r13 = '\'';
    L30:
        r9 = K(r13);
        goto L26
    L29:
        r13 = '\"';
        goto L30
    L19:
        if (r0 == 9) goto L24;
        if (r0 == 10) goto L24;
        throw new IllegalStateException("Expected an int but was " + R() + n());
    }

    public long v() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 15) goto L10;
        this.i = 0;
        int[] r1 = this.p;
        int r2 = this.n - 1;
        r1[r2] = r1[r2] + 1;
        return this.j;
    L10:
        if (r0 != 16) goto L13;
        this.l = new String(this.c, this.d, this.k);
        this.d += this.k;
    L30:
        this.i = 11;
        double r3 = Double.parseDouble(this.l);
        long r4 = (long) r3;
        if (r4 != r3) goto L35;
        this.l = null;
        this.i = 0;
        int[] r5 = this.p;
        int r6 = this.n - 1;
        r5[r6] = r5[r6] + 1;
        return r4;
    L35:
        throw new NumberFormatException("Expected a long but was " + this.l + n());
    L13:
        if (r0 != 8) goto L15;
    L20:
        if (r0 != 10) goto L23;
        String r7 = Q();
    L22:
        this.l = r7;
        long r8 = Long.parseLong(this.l);     // Catch: NumberFormatException -> L29
        this.i = 0;     // Catch: NumberFormatException -> L29
        int[] r9 = this.p;     // Catch: NumberFormatException -> L29
        int r10 = this.n - 1;     // Catch: NumberFormatException -> L29
        r9[r10] = r9[r10] + 1;     // Catch: NumberFormatException -> L29
        return r8;
    L23:
        if (r0 != 8) goto L25;
        char r11 = '\'';
    L26:
        r7 = K(r11);
        goto L22
    L25:
        r11 = '\"';
        goto L26
    L15:
        if (r0 == 9) goto L20;
        if (r0 == 10) goto L20;
        throw new IllegalStateException("Expected a long but was " + R() + n());
    }

    public String w() throws IOException {
        int r0 = this.i;
        if (r0 != 0) goto L6;
        r0 = e();
    L6:
        if (r0 != 14) goto L9;
        String r1 = Q();
    L15:
        this.i = 0;
        this.o[this.n - 1] = r1;
        return r1;
    L9:
        if (r0 != 12) goto L13;
        char r2 = '\'';
    L11:
        r1 = K(r2);
        goto L15
    L13:
        if (r0 != 13) goto L18;
        r2 = '\"';
        goto L11
    L18:
        throw new IllegalStateException("Expected a name but was " + R() + n());
    }
}
