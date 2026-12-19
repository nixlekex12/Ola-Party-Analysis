package com.bykv.vk.openvk.preload.a.d;

import com.bykv.vk.openvk.preload.a.b.f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {
    public boolean a;
    int b;
    private final Reader c;
    private final char[] d;
    private int e;
    private int f;
    private int g;
    private int h;
    private long i;
    private int j;
    private String k;
    private int[] l;
    private int m;
    private String[] n;
    private int[] o;

    static {
        f.a = new AnonymousClass1();
    }

    public a(Reader r5) {
        this.d = new char[Segment.SHARE_MINIMUM];
        int[] r1 = new int[32];
        this.l = r1;
        int r2 = this.m;
        this.m = r2 + 1;
        r1[r2] = 6;
        this.n = new String[32];
        this.o = new int[32];
        this.c = r5;
    }

    private int a(boolean r8) throws IOException {
        char[] r0 = this.d;
    L3:
        int r1 = this.e;
    L4:
        int r2 = this.f;
    L6:
        if (r1 != r2) goto L15;
        this.e = r1;
        if (b(1) == false) goto L10;
        r1 = this.e;
        r2 = this.f;
        goto L15
    L10:
        if (r8 == true) goto L14;
        return -1;
    L14:
        throw new EOFException("End of input" + r());
    L15:
        int r4 = r1 + 1;
        char r3 = r0[r1];
        if (r3 != '\n') goto L19;
        this.g++;
        this.h = r4;
    L46:
        r1 = r4;
        goto L6
    L19:
        if (r3 == ' ') goto L46;
        if (r3 == '\r') goto L46;
        if (r3 == '\t') goto L46;
        if (r3 != '/') goto L41;
        this.e = r4;
        if (r4 != r2) goto L31;
        this.e = r4 - 1;
        boolean r5 = b(2);
        this.e++;
        if (r5 == true) goto L31;
        return r3;
    L31:
        u();
        int r6 = this.e;
        char r7 = r0[r6];
        if (r7 != '*') goto L33;
        this.e = r6 + 1;
        if (a("*/") == false) goto L40;
        r1 = this.e + 2;
        goto L4
    L40:
        throw b("Unterminated comment");
    L33:
        if (r7 != '/') goto L34;
        this.e = r6 + 1;
    L44:
        v();
        goto L3
    L34:
        return r3;
    L41:
        this.e = r4;
        if (r3 != '#') goto L45;
        u();
        goto L44
    L45:
        return r3;
    }

    private void a(int r4) {
        int r0 = this.m;
        int[] r1 = this.l;
        if (r0 != r1.length) goto L5;
        int r2 = r0 * 2;
        this.l = Arrays.copyOf(r1, r2);
        this.o = Arrays.copyOf(this.o, r2);
        this.n = (String[]) Arrays.copyOf(this.n, r2);
    L5:
        int[] r3 = this.l;
        int r5 = this.m;
        this.m = r5 + 1;
        r3[r5] = r4;
    }

    private boolean a(char r2) throws IOException {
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
        u();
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

    private boolean a(String r7) throws IOException {
        int r0 = r7.length();
    L3:
        int r3 = 0;
        if ((this.e + r0) > this.f) goto L6;
    L9:
        char[] r1 = this.d;
        int r2 = this.e;
        if (r1[r2] != '\n') goto L12;
        this.g++;
        this.h = r2 + 1;
    L16:
        this.e++;
    L12:
        if (r3 >= r0) goto L17;
        if (this.d[this.e + r3] != r7.charAt(r3)) goto L16;
        r3 = r3 + 1;
        goto L12
    L17:
        return true;
    L6:
        if (b(r0) == true) goto L9;
        return false;
    }

    private IOException b(String r3) throws IOException {
        throw new d(r3 + r());
    }

    private String b(char r10) throws IOException {
        char[] r0 = this.d;
        StringBuilder r1 = null;
    L3:
        int r2 = this.e;
        int r3 = this.f;
        int r4 = r2;
    L5:
        if (r4 >= r3) goto L24;
        int r7 = r4 + 1;
        char r5 = r0[r4];
        if (r5 == r10) goto L8;
        if (r5 == '\\') goto L16;
        if (r5 != '\n') goto L23;
        this.g++;
        this.h = r7;
    L23:
        r4 = r7;
        goto L5
    L16:
        this.e = r7;
        int r8 = (r7 - r2) - 1;
        if (r1 != null) goto L19;
        r1 = new StringBuilder(Math.max((r8 + 1) * 2, 16));
    L19:
        r1.append(r0, r2, r8);
        r1.append(w());
        goto L3
    L8:
        this.e = r7;
        int r9 = (r7 - r2) - 1;
        if (r1 == null) goto L11;
        r1.append(r0, r2, r9);
        return r1.toString();
    L11:
        return new String(r0, r2, r9);
    L24:
        if (r1 != null) goto L26;
        r1 = new StringBuilder(Math.max((r4 - r2) * 2, 16));
    L26:
        r1.append(r0, r2, r4 - r2);
        this.e = r4;
        if (b(1) == true) goto L3;
        throw b("Unterminated string");
    }

    private boolean b(int r8) throws IOException {
        char[] r0 = this.d;
        int r1 = this.h;
        int r2 = this.e;
        this.h = r1 - r2;
        int r3 = this.f;
        if (r3 == r2) goto L5;
        int r4 = r3 - r2;
        this.f = r4;
        System.arraycopy(r0, r2, r0, 0, r4);
    L6:
        this.e = 0;
    L7:
        Reader r5 = this.c;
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
        this.e++;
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

    private void c(char r7) throws IOException {
        char[] r0 = this.d;
    L3:
        int r1 = this.e;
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
        this.e = r4;
        w();
        goto L3
    L8:
        this.e = r4;
        return;
    L17:
        this.e = r1;
        if (b(1) == true) goto L3;
        throw b("Unterminated string");
    }

    private int g() throws IOException {
        char r0 = this.d[this.e];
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
        if ((this.e + r5) >= this.f) goto L26;
    L28:
        char r6 = this.d[this.e + r5];
        if (r6 == r2.charAt(r5)) goto L33;
        if (r6 == r3.charAt(r5)) goto L33;
        return 0;
    L33:
        r5 = r5 + 1;
        goto L22
    L26:
        if (b(r5 + 1) == true) goto L28;
        return 0;
    L35:
        if ((this.e + r4) < this.f) goto L39;
        if (b(r4 + 1) == true) goto L39;
    L41:
        this.e += r4;
        this.b = r1;
        return r1;
    L39:
        if (a(this.d[this.e + r4]) == false) goto L41;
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

    private int s() throws IOException {
        char[] r1 = this.d;
        int r2 = this.e;
        int r3 = this.f;
        int r7 = 0;
        int r8 = 0;
        char r9 = 0;
        boolean r10 = true;
        long r11 = 0;
        boolean r13 = false;
    L4:
        if ((r2 + r8) == r3) goto L6;
    L11:
        char r14 = r1[r2 + r8];
        if (r14 != '+') goto L14;
        r7 = 0;
        if (r9 != 5) goto L101;
    L99:
        r9 = 6;
    L100:
        r8 = r8 + 1;
        goto L4
    L101:
        return 0;
    L14:
        if (r14 != 'E') goto L16;
    L90:
        r7 = 0;
        if (r9 != 2) goto L93;
    L96:
        r9 = 5;
        goto L100
    L93:
        if (r9 == 4) goto L96;
        return 0;
    L16:
        if (r14 == 'e') goto L90;
        if (r14 != '-') goto L20;
        r7 = 0;
        if (r9 != 0) goto L87;
        r9 = 1;
        r13 = true;
        goto L100
    L87:
        if (r9 == 5) goto L99;
        return 0;
    L20:
        if (r14 != '.') goto L22;
        r7 = 0;
        if (r9 != 2) goto L83;
        r9 = 3;
        goto L100
    L83:
        return 0;
    L22:
        if (r14 < '0') goto L54;
        if (r14 > '9') goto L54;
        if (r9 == 1) goto L51;
        if (r9 == 0) goto L51;
        if (r9 == 2) goto L31;
        if (r9 != 3) goto L45;
        r7 = 0;
        r9 = 4;
        goto L100
    L45:
        if (r9 != 5) goto L47;
    L50:
        r7 = 0;
        r9 = 7;
        goto L100
    L47:
        if (r9 == 6) goto L50;
    L49:
        r7 = 0;
        goto L100
    L31:
        if (r11 == 0) goto L32;
        long r4 = (10 * r11) - ((long) (r14 - '0'));
        if (r11 > _BufferKt.OVERFLOW_ZONE) goto L41;
        if (r11 == _BufferKt.OVERFLOW_ZONE) goto L38;
    L40:
        boolean r12 = false;
    L42:
        r10 = r10 & r12;
        r11 = r4;
        goto L49
    L38:
        if (r4 >= r11) goto L40;
    L41:
        r12 = true;
        goto L42
    L32:
        return 0;
    L51:
        r11 = -(r14 - '0');
        r7 = 0;
        r9 = 2;
    L54:
        if (a(r14) == false) goto L57;
        return 0;
    L57:
        if (r9 != 2) goto L71;
        if (r10 == false) goto L71;
        if (r11 != Long.MIN_VALUE) goto L63;
        if (r13 == false) goto L71;
    L63:
        if (r11 != 0) goto L65;
        if (r13 == true) goto L71;
    L65:
        if (r13 == true) goto L68;
        r11 = -r11;
    L68:
        this.i = r11;
        this.e += r8;
        int r5 = 15;
    L69:
        this.b = r5;
        return r5;
    L71:
        if (r9 != 2) goto L73;
    L79:
        this.j = r8;
        r5 = 16;
        goto L69
    L73:
        if (r9 == 4) goto L79;
        if (r9 == 7) goto L79;
        return 0;
    L6:
        if (r8 == r1.length) goto L7;
        if (b(r8 + 1) == false) goto L57;
        r2 = this.e;
        r3 = this.f;
        goto L11
    L7:
        return r7;
    }

    private String t() throws IOException {
        int r0 = 0;
        StringBuilder r1 = null;
    L3:
        int r2 = 0;
    L4:
        int r3 = this.e;
        if ((r3 + r2) < this.f) goto L6;
        if (r2 >= this.d.length) goto L41;
        if (b(r2 + 1) == true) goto L4;
    L40:
        r0 = r2;
    L45:
        if (r1 != null) goto L47;
        String r4 = new String(this.d, this.e, r0);
    L48:
        this.e += r0;
        return r4;
    L47:
        r1.append(this.d, this.e, r0);
        r4 = r1.toString();
        goto L48
    L41:
        if (r1 != null) goto L43;
        r1 = new StringBuilder(Math.max(r2, 16));
    L43:
        r1.append(this.d, this.e, r2);
        this.e += r2;
        if (b(1) == true) goto L3;
    L6:
        char r5 = this.d[r3 + r2];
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
        u();
        goto L40
    }

    private void u() throws IOException {
        if (this.a == false) goto L6;
        return;
    L6:
        throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    private void v() throws IOException {
    L3:
        if (this.e >= this.f) goto L5;
    L6:
        char[] r0 = this.d;
        int r1 = this.e;
        int r3 = r1 + 1;
        this.e = r3;
        char r2 = r0[r1];
        if (r2 == '\n') goto L8;
        if (r2 != '\r') goto L3;
        return;
    L8:
        this.g++;
        this.h = r3;
        return;
    L5:
        if (b(1) == true) goto L6;
    }

    private char w() throws IOException {
        if (this.e == this.f) goto L5;
    L9:
        char[] r0 = this.d;
        int r1 = this.e;
        int r4 = r1 + 1;
        this.e = r4;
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
        int r5 = this.e;
        int r6 = r5 + 4;
    L39:
        if (r5 >= r6) goto L59;
        char r7 = this.d[r5];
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
        throw new NumberFormatException("\\u" + new String(this.d, this.e, 4));
    L59:
        this.e += 4;
        return r3;
    L34:
        if (b(4) == true) goto L38;
        throw b("Unterminated escape sequence");
    L62:
        throw b("Invalid escape sequence");
    L5:
        if (b(1) == true) goto L9;
        throw b("Unterminated escape sequence");
    }

    private void x() throws IOException {
        a(true);
        int r1 = this.e - 1;
        this.e = r1;
        if ((r1 + 5) > this.f) goto L5;
    L7:
        char[] r0 = this.d;
        if (r0[r1] == ')') goto L10;
        return;
    L10:
        if (r0[r1 + 1] == ']') goto L12;
        return;
    L12:
        if (r0[r1 + 2] == '}') goto L14;
        return;
    L14:
        if (r0[r1 + 3] == '\'') goto L16;
        return;
    L16:
        if (r0[r1 + 4] != '\n') goto L24;
        this.e += 5;
        return;
    L24:
        return;
    L5:
        if (b(5) == true) goto L7;
    }

    public void a() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 3) goto L10;
        a(1);
        this.o[this.m - 1] = 0;
        this.b = 0;
        return;
    L10:
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + f() + r());
    }

    public void b() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 4) goto L10;
        int r1 = this.m - 1;
        this.m = r1;
        int[] r2 = this.o;
        int r3 = r1 - 1;
        r2[r3] = r2[r3] + 1;
        this.b = 0;
        return;
    L10:
        throw new IllegalStateException("Expected END_ARRAY but was " + f() + r());
    }

    public void c() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 1) goto L10;
        a(3);
        this.b = 0;
        return;
    L10:
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + f() + r());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = 0;
        this.l[0] = 8;
        this.m = 1;
        this.c.close();
    }

    public void d() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 2) goto L10;
        int r1 = this.m - 1;
        this.m = r1;
        this.n[r1] = null;
        int[] r2 = this.o;
        int r3 = r1 - 1;
        r2[r3] = r2[r3] + 1;
        this.b = 0;
        return;
    L10:
        throw new IllegalStateException("Expected END_OBJECT but was " + f() + r());
    }

    public boolean e() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 2) goto L8;
        return false;
    L8:
        if (r0 == 4) goto L13;
        return true;
    L13:
        return false;
    }

    public b f() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L5;
        r0 = q();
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
        return b.j;
    L11:
        return b.g;
    L13:
        return b.e;
    L15:
        return b.f;
    L17:
        return b.i;
    L19:
        return b.h;
    L21:
        return b.b;
    L23:
        return b.a;
    L25:
        return b.d;
    L27:
        return b.c;
    }

    public String h() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 14) goto L9;
        String r1 = t();
    L15:
        this.b = 0;
        this.n[this.m - 1] = r1;
        return r1;
    L9:
        if (r0 != 12) goto L13;
        char r2 = '\'';
    L11:
        r1 = b(r2);
        goto L15
    L13:
        if (r0 != 13) goto L18;
        r2 = '\"';
        goto L11
    L18:
        throw new IllegalStateException("Expected a name but was " + f() + r());
    }

    public String i() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 10) goto L9;
        String r1 = t();
    L24:
        this.b = 0;
        int[] r2 = this.o;
        int r3 = this.m - 1;
        r2[r3] = r2[r3] + 1;
        return r1;
    L9:
        if (r0 != 8) goto L13;
        char r4 = '\'';
    L11:
        r1 = b(r4);
        goto L24
    L13:
        if (r0 != 9) goto L16;
        r4 = '\"';
        goto L11
    L16:
        if (r0 != 11) goto L19;
        r1 = this.k;
        this.k = null;
        goto L24
    L19:
        if (r0 != 15) goto L22;
        r1 = Long.toString(this.i);
        goto L24
    L22:
        if (r0 != 16) goto L27;
        r1 = new String(this.d, this.e, this.j);
        this.e += this.j;
        goto L24
    L27:
        throw new IllegalStateException("Expected a string but was " + f() + r());
    }

    public boolean j() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 5) goto L10;
        this.b = 0;
        int[] r1 = this.o;
        int r2 = this.m - 1;
        r1[r2] = r1[r2] + 1;
        return true;
    L10:
        if (r0 != 6) goto L14;
        this.b = 0;
        int[] r3 = this.o;
        int r4 = this.m - 1;
        r3[r4] = r3[r4] + 1;
        return false;
    L14:
        throw new IllegalStateException("Expected a boolean but was " + f() + r());
    }

    public void k() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 7) goto L10;
        this.b = 0;
        int[] r1 = this.o;
        int r2 = this.m - 1;
        r1[r2] = r1[r2] + 1;
        return;
    L10:
        throw new IllegalStateException("Expected null but was " + f() + r());
    }

    public double l() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 15) goto L10;
        this.b = 0;
        int[] r1 = this.o;
        int r2 = this.m - 1;
        r1[r2] = r1[r2] + 1;
        return this.i;
    L10:
        if (r0 != 16) goto L13;
        this.k = new String(this.d, this.e, this.j);
        this.e += this.j;
    L29:
        this.b = 11;
        double r3 = Double.parseDouble(this.k);
        if (this.a == false) goto L32;
    L38:
        this.k = null;
        this.b = 0;
        int[] r4 = this.o;
        int r5 = this.m - 1;
        r4[r5] = r4[r5] + 1;
        return r3;
    L32:
        if (Double.isNaN(r3) == true) goto L37;
        if (Double.isInfinite(r3) == false) goto L38;
    L37:
        throw new d("JSON forbids NaN and infinities: " + r3 + r());
    L13:
        if (r0 != 8) goto L15;
    L24:
        if (r0 != 8) goto L26;
        char r6 = '\'';
    L27:
        String r7 = b(r6);
    L28:
        this.k = r7;
        goto L29
    L26:
        r6 = '\"';
        goto L27
    L15:
        if (r0 == 9) goto L24;
        if (r0 != 10) goto L20;
        r7 = t();
        goto L28
    L20:
        if (r0 == 11) goto L29;
        throw new IllegalStateException("Expected a double but was " + f() + r());
    }

    public long m() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 15) goto L10;
        this.b = 0;
        int[] r1 = this.o;
        int r2 = this.m - 1;
        r1[r2] = r1[r2] + 1;
        return this.i;
    L10:
        if (r0 != 16) goto L13;
        this.k = new String(this.d, this.e, this.j);
        this.e += this.j;
    L30:
        this.b = 11;
        double r3 = Double.parseDouble(this.k);
        long r4 = (long) r3;
        if (r4 != r3) goto L35;
        this.k = null;
        this.b = 0;
        int[] r5 = this.o;
        int r6 = this.m - 1;
        r5[r6] = r5[r6] + 1;
        return r4;
    L35:
        throw new NumberFormatException("Expected a long but was " + this.k + r());
    L13:
        if (r0 != 8) goto L15;
    L20:
        if (r0 != 10) goto L23;
        String r7 = t();
    L22:
        this.k = r7;
        long r8 = Long.parseLong(this.k);     // Catch: NumberFormatException -> L29
        this.b = 0;     // Catch: NumberFormatException -> L29
        int[] r9 = this.o;     // Catch: NumberFormatException -> L29
        int r10 = this.m - 1;     // Catch: NumberFormatException -> L29
        r9[r10] = r9[r10] + 1;     // Catch: NumberFormatException -> L29
        return r8;
    L23:
        if (r0 != 8) goto L25;
        char r11 = '\'';
    L26:
        r7 = b(r11);
        goto L22
    L25:
        r11 = '\"';
        goto L26
    L15:
        if (r0 == 9) goto L20;
        if (r0 == 10) goto L20;
        throw new IllegalStateException("Expected a long but was " + f() + r());
    }

    public int n() throws IOException {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        r0 = q();
    L6:
        if (r0 != 15) goto L14;
        long r1 = this.i;
        int r4 = (int) r1;
        if (r1 != r4) goto L12;
        this.b = 0;
        int[] r2 = this.o;
        int r3 = this.m - 1;
        r2[r3] = r2[r3] + 1;
        return r4;
    L12:
        throw new NumberFormatException("Expected an int but was " + this.i + r());
    L14:
        if (r0 != 16) goto L17;
        this.k = new String(this.d, this.e, this.j);
        this.e += this.j;
    L34:
        this.b = 11;
        double r5 = Double.parseDouble(this.k);
        int r6 = (int) r5;
        if (r6 != r5) goto L39;
        this.k = null;
        this.b = 0;
        int[] r7 = this.o;
        int r8 = this.m - 1;
        r7[r8] = r7[r8] + 1;
        return r6;
    L39:
        throw new NumberFormatException("Expected an int but was " + this.k + r());
    L17:
        if (r0 != 8) goto L19;
    L24:
        if (r0 != 10) goto L27;
        String r9 = t();
    L26:
        this.k = r9;
        int r10 = Integer.parseInt(this.k);     // Catch: NumberFormatException -> L33
        this.b = 0;     // Catch: NumberFormatException -> L33
        int[] r11 = this.o;     // Catch: NumberFormatException -> L33
        int r12 = this.m - 1;     // Catch: NumberFormatException -> L33
        r11[r12] = r11[r12] + 1;     // Catch: NumberFormatException -> L33
        return r10;
    L27:
        if (r0 != 8) goto L29;
        char r13 = '\'';
    L30:
        r9 = b(r13);
        goto L26
    L29:
        r13 = '\"';
        goto L30
    L19:
        if (r0 == 9) goto L24;
        if (r0 == 10) goto L24;
        throw new IllegalStateException("Expected an int but was " + f() + r());
    }

    public void o() throws IOException {
        int r1 = 0;
    L3:
        int r2 = this.b;
        if (r2 != 0) goto L7;
        r2 = q();
    L7:
        if (r2 != 3) goto L10;
        a(1);
    L9:
        r1 = r1 + 1;
    L67:
        this.b = 0;
        if (r1 != 0) goto L3;
        int[] r0 = this.o;
        int r3 = this.m;
        int r4 = r3 - 1;
        r0[r4] = r0[r4] + 1;
        this.n[r3 - 1] = "null";
        return;
    L10:
        if (r2 != 1) goto L13;
        a(3);
        goto L9
    L13:
        if (r2 != 4) goto L16;
    L14:
        this.m--;
        r1 = r1 - 1;
        goto L67
    L16:
        if (r2 == 2) goto L14;
        if (r2 == 14) goto L35;
        if (r2 == 10) goto L35;
        if (r2 == 8) goto L33;
        if (r2 == 12) goto L33;
        if (r2 == 9) goto L32;
        if (r2 == 13) goto L32;
        if (r2 != 16) goto L67;
        this.e += this.j;
    L32:
        char r5 = '\"';
    L34:
        c(r5);
    L33:
        r5 = '\'';
    L35:
        int r6 = 0;
    L36:
        int r7 = this.e;
        if ((r7 + r6) >= this.f) goto L65;
        char r8 = this.d[r7 + r6];
        if (r8 == '\t') goto L64;
        if (r8 == '\n') goto L64;
        if (r8 == '\f') goto L64;
        if (r8 == '\r') goto L64;
        if (r8 == ' ') goto L64;
        if (r8 == '#') goto L63;
        if (r8 == ',') goto L64;
        if (r8 == '/') goto L63;
        if (r8 == '=') goto L63;
        if (r8 == '{') goto L64;
        if (r8 == '}') goto L64;
        if (r8 == ':') goto L64;
        if (r8 == ';') goto L63;
        switch(r8) {
            case 91: goto L64;
            case 92: goto L63;
            case 93: goto L64;
            default: goto L62;
        };
    L62:
        r6 = r6 + 1;
    L63:
        u();
    L64:
        this.e += r6;
        goto L67
    L65:
        this.e = r7 + r6;
        if (b(1) == true) goto L35;
        goto L67
    }

    public String p() {
        StringBuilder r0 = new StringBuilder("$");
        int r1 = this.m;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L21;
        int r3 = this.l[r2];
        if (r3 != 1) goto L7;
    L18:
        r0.append('[');
        r0.append(this.o[r2]);
        r0.append(']');
    L19:
        r2 = r2 + 1;
        goto L3
    L7:
        if (r3 == 2) goto L18;
        if (r3 != 3) goto L11;
    L15:
        r0.append('.');
        String r4 = this.n[r2];
        if (r4 == null) goto L19;
        r0.append(r4);
        goto L19
    L11:
        if (r3 == 4) goto L15;
        if (r3 == 5) goto L15;
    L21:
        return r0.toString();
    }

    final int q() throws IOException {
        int[] r0 = this.l;
        int r1 = this.m;
        int r2 = r0[r1 - 1];
        if (r2 != 1) goto L5;
        r0[r1 - 1] = 2;
    L47:
        int r3 = a(true);
        if (r3 == 34) goto L84;
        if (r3 == 39) goto L82;
        if (r3 == 44) goto L75;
        if (r3 == 59) goto L75;
        if (r3 == 91) goto L73;
        if (r3 != 93) goto L56;
        if (r2 != 1) goto L75;
        this.b = 4;
        return 4;
    L56:
        if (r3 == 123) goto L68;
        this.e--;
        int r4 = g();
        if (r4 == 0) goto L60;
        return r4;
    L60:
        int r5 = s();
        if (r5 == 0) goto L64;
        return r5;
    L64:
        if (a(this.d[this.e]) == false) goto L67;
        u();
        int r6 = 10;
    L43:
        this.b = r6;
        return r6;
    L67:
        throw b("Expected value");
    L68:
        this.b = 1;
        return 1;
    L73:
        this.b = 3;
        return 3;
    L75:
        if (r2 == 1) goto L80;
        if (r2 == 2) goto L80;
        throw b("Unexpected value");
    L80:
        u();
        this.e--;
        this.b = 7;
        return 7;
    L82:
        u();
        this.b = 8;
        return 8;
    L84:
        r6 = 9;
        goto L43
    L5:
        if (r2 != 2) goto L16;
        int r7 = a(true);
        if (r7 == 44) goto L47;
        if (r7 == 59) goto L14;
        if (r7 != 93) goto L13;
        this.b = 4;
        return 4;
    L13:
        throw b("Unterminated array");
    L14:
        u();
        goto L47
    L16:
        if (r2 == 3) goto L87;
        if (r2 == 5) goto L87;
        if (r2 != 4) goto L34;
        r0[r1 - 1] = 5;
        int r8 = a(true);
        if (r8 == 58) goto L47;
        if (r8 != 61) goto L32;
        u();
        if (this.e >= this.f) goto L27;
    L28:
        char[] r9 = this.d;
        int r10 = this.e;
        if (r9[r10] != '>') goto L47;
        this.e = r10 + 1;
        goto L47
    L27:
        if (b(1) == false) goto L47;
    L32:
        throw b("Expected ':'");
    L34:
        if (r2 == 6) goto L36;
        if (r2 == 7) goto L41;
        if (r2 != 8) goto L47;
        throw new IllegalStateException("JsonReader is closed");
    L41:
        if (a(false) != (-1)) goto L45;
        r6 = 17;
        goto L43
    L45:
        u();
        this.e--;
        goto L47
    L36:
        if (this.a == false) goto L38;
        x();
    L38:
        this.l[this.m - 1] = 7;
    L87:
        r0[r1 - 1] = 4;
        if (r2 != 5) goto L98;
        int r11 = a(true);
        if (r11 == 44) goto L98;
        if (r11 == 59) goto L97;
        if (r11 != 125) goto L96;
        this.b = 2;
        return 2;
    L96:
        throw b("Unterminated object");
    L97:
        u();
    L98:
        int r12 = a(true);
        if (r12 == 34) goto L114;
        if (r12 != 39) goto L102;
        u();
        r6 = 12;
        goto L43
    L102:
        if (r12 == 125) goto L108;
        u();
        this.e--;
        if (a((char) r12) == false) goto L107;
        r6 = 14;
        goto L43
    L107:
        throw b("Expected name");
    L108:
        if (r2 == 5) goto L112;
        this.b = 2;
        return 2;
    L112:
        throw b("Expected name");
    L114:
        r6 = 13;
        goto L43
    }

    final String r() {
        return " at line " + (this.g + 1) + " column " + ((this.e - this.h) + 1) + " path " + p();
    }

    public String toString() {
        return getClass().getSimpleName() + r();
    }
}
