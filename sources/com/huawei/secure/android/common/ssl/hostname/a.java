package com.huawei.secure.android.common.ssl.hostname;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private final String a;
    private final int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private char[] g;

    public a(X500Principal r2) {
        String r3 = r2.getName("RFC2253");
        this.a = r3;
        this.b = r3.length();
    }

    private int a(int r10) {
        int r0 = r10 + 1;
        if (r0 >= this.b) goto L31;
        char[] r1 = this.g;
        char r11 = r1[r10];
        if (r11 < '0') goto L8;
        if (r11 > '9') goto L8;
        int r12 = r11 - '0';
    L14:
        char r2 = r1[r0];
        if (r2 < '0') goto L18;
        if (r2 > '9') goto L18;
        int r3 = r2 - '0';
    L25:
        return (r12 << 4) + r3;
    L18:
        if (r2 < 'a') goto L21;
        if (r2 > 'f') goto L21;
        r3 = r2 - 'W';
    L21:
        if (r2 < 'A') goto L27;
        if (r2 > 'F') goto L27;
        r3 = r2 - '7';
    L27:
        throw new IllegalStateException("Malformed DN: " + this.a);
    L8:
        if (r11 < 'a') goto L11;
        if (r11 > 'f') goto L11;
        r12 = r11 - 'W';
    L11:
        if (r11 < 'A') goto L29;
        if (r11 > 'F') goto L29;
        r12 = r11 - '7';
    L29:
        throw new IllegalStateException("Malformed DN: " + this.a);
    L31:
        throw new IllegalStateException("Malformed DN: " + this.a);
    }

    private String a() {
        int r0 = this.c;
        this.d = r0;
        this.e = r0;
    L3:
        int r1 = this.c;
        if (r1 >= this.b) goto L5;
        char[] r2 = this.g;
        char r3 = r2[r1];
        if (r3 != ' ') goto L9;
        int r4 = this.e;
        this.f = r4;
        this.c = r1 + 1;
        this.e = r4 + 1;
        r2[r4] = ' ';
    L20:
        int r5 = this.c;
        int r6 = this.b;
        if (r5 >= r6) goto L25;
        char[] r7 = this.g;
        if (r7[r5] != ' ') goto L25;
        int r8 = this.e;
        this.e = r8 + 1;
        r7[r8] = ' ';
        this.c = r5 + 1;
    L25:
        if (r5 == r6) goto L30;
        char r9 = this.g[r5];
        if (r9 == ',') goto L30;
        if (r9 == '+') goto L30;
        if (r9 != ';') goto L3;
    L30:
        char[] r10 = this.g;
        int r11 = this.d;
        return new String(r10, r11, this.f - r11);
    L9:
        if (r3 == ';') goto L17;
        if (r3 == '\\') goto L15;
        if (r3 == '+') goto L17;
        if (r3 == ',') goto L17;
        int r12 = this.e;
        this.e = r12 + 1;
        r2[r12] = r3;
    L16:
        this.c = r1 + 1;
        goto L3
    L15:
        int r13 = this.e;
        this.e = r13 + 1;
        r2[r13] = b();
        r1 = this.c;
    L17:
        int r14 = this.d;
        return new String(r2, r14, this.e - r14);
    L5:
        char[] r15 = this.g;
        int r16 = this.d;
        return new String(r15, r16, this.e - r16);
    }

    private char b() {
        int r0 = this.c + 1;
        this.c = r0;
        if (r0 == this.b) goto L21;
        char r1 = this.g[r0];
        if (r1 != ' ') goto L7;
        return r1;
    L7:
        if (r1 != '%') goto L9;
        return r1;
    L9:
        if (r1 != '\\') goto L11;
        return r1;
    L11:
        if (r1 != '_') goto L13;
        return r1;
    L13:
        if (r1 != '\"') goto L15;
        return r1;
    L15:
        if (r1 == '#') goto L27;
        switch(r1) {
            case 42: goto L28;
            case 43: goto L28;
            case 44: goto L28;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 59: goto L29;
            case 60: goto L29;
            case 61: goto L29;
            case 62: goto L29;
            default: goto L19;
        };
    L29:
        return r1;
    L19:
        return c();
    L28:
        return r1;
    L27:
        return r1;
    L21:
        throw new IllegalStateException("Unexpected end of DN: " + this.a);
    }

    private char c() {
        int r0 = a(this.c);
        this.c++;
        if (r0 >= 128) goto L7;
        return (char) r0;
    L7:
        if (r0 >= 192) goto L9;
    L31:
        return '?';
    L9:
        if (r0 > 247) goto L31;
        if (r0 > 223) goto L14;
        int r1 = r0 & 31;
        int r3 = 1;
    L17:
        int r5 = 0;
    L18:
        if (r5 >= r3) goto L30;
        int r6 = this.c + 1;
        this.c = r6;
        if (r6 == this.b) goto L28;
        if (this.g[r6] != '\\') goto L28;
        int r7 = r6 + 1;
        this.c = r7;
        int r8 = a(r7);
        this.c++;
        if ((r8 & 192) != 128) goto L26;
        r1 = (r1 << 6) + (r8 & 63);
        r5 = r5 + 1;
        goto L18
    L26:
        return '?';
    L28:
        return '?';
    L30:
        return (char) r1;
    L14:
        if (r0 > 239) goto L16;
        r3 = 2;
        r1 = r0 & 15;
        goto L17
    L16:
        r3 = 3;
        r1 = r0 & 7;
        goto L17
    }

    private String d() {
        int r0 = this.c;
        if ((r0 + 4) >= this.b) goto L40;
        this.d = r0;
    L5:
        this.c = r0 + 1;
        r0 = this.c;
        if (r0 == this.b) goto L27;
        char[] r1 = this.g;
        char r2 = r1[r0];
        if (r2 == '+') goto L27;
        if (r2 == ',') goto L27;
        if (r2 == ';') goto L27;
        if (r2 == ' ') goto L16;
        if (r2 < 'A') goto L5;
        if (r2 > 'F') goto L5;
        r1[r0] = (char) (r2 + ' ');
        goto L5
    L16:
        this.e = r0;
    L17:
        this.c = r0 + 1;
        r0 = this.c;
        if (r0 >= this.b) goto L28;
        if (this.g[r0] == ' ') goto L17;
    L28:
        int r3 = this.e;
        int r4 = this.d;
        int r5 = r3 - r4;
        if (r5 < 5) goto L38;
        if ((r5 & 1) == 0) goto L38;
        int r6 = r5 / 2;
        byte[] r7 = new byte[r6];
        int r8 = 0;
        int r9 = r4 + 1;
    L33:
        if (r8 >= r6) goto L36;
        r7[r8] = (byte) a(r9);
        r9 = r9 + 2;
        r8 = r8 + 1;
        goto L33
    L36:
        return new String(this.g, this.d, r5);
    L38:
        throw new IllegalStateException("Unexpected end of DN: " + this.a);
    L27:
        this.e = r0;
        goto L28
    L40:
        throw new IllegalStateException("Unexpected end of DN: " + this.a);
    }

    private String e() {
    L2:
        int r0 = this.c;
        int r1 = this.b;
        if (r0 >= r1) goto L7;
        if (this.g[r0] != ' ') goto L7;
        this.c = r0 + 1;
    L7:
        if (r0 != r1) goto L10;
        return null;
    L10:
        this.d = r0;
    L11:
        this.c = r0 + 1;
        r0 = this.c;
        int r2 = this.b;
        if (r0 >= r2) goto L18;
        char r4 = this.g[r0];
        if (r4 == '=') goto L18;
        if (r4 != ' ') goto L11;
    L18:
        if (r0 >= r2) goto L59;
        this.e = r0;
        if (this.g[r0] != ' ') goto L33;
    L21:
        int r3 = this.c;
        int r5 = this.b;
        if (r3 >= r5) goto L28;
        char r6 = this.g[r3];
        if (r6 == '=') goto L28;
        if (r6 != ' ') goto L28;
        this.c = r3 + 1;
    L28:
        if (this.g[r3] != '=') goto L32;
        if (r3 != r5) goto L33;
    L32:
        throw new IllegalStateException("Unexpected end of DN: " + this.a);
    L33:
        int r7 = this.c;
    L34:
        this.c = r7 + 1;
        r7 = this.c;
        if (r7 >= this.b) goto L39;
        if (this.g[r7] == ' ') goto L34;
    L39:
        int r8 = this.e;
        int r9 = this.d;
        if ((r8 - r9) <= 4) goto L56;
        char[] r10 = this.g;
        if (r10[r9 + 3] != '.') goto L56;
        char r11 = r10[r9];
        if (r11 != 'O') goto L46;
    L47:
        char r12 = r10[r9 + 1];
        if (r12 != 'I') goto L50;
    L51:
        char r13 = r10[r9 + 2];
        if (r13 != 'D') goto L54;
    L55:
        this.d = r9 + 4;
        goto L56
    L54:
        if (r13 != 'd') goto L56;
    L50:
        if (r12 != 'i') goto L56;
    L46:
        if (r11 == 'o') goto L47;
    L56:
        char[] r14 = this.g;
        int r15 = this.d;
        return new String(r14, r15, r8 - r15);
    L59:
        throw new IllegalStateException("Unexpected end of DN: " + this.a);
    }

    private String f() {
        int r0 = this.c + 1;
        this.c = r0;
        this.d = r0;
    L3:
        this.e = r0;
        int r1 = this.c;
        if (r1 == this.b) goto L20;
        char[] r2 = this.g;
        char r3 = r2[r1];
        if (r3 == '\"') goto L7;
        if (r3 != '\\') goto L17;
        r2[this.e] = b();
    L18:
        this.c++;
        r0 = this.e + 1;
        goto L3
    L17:
        r2[this.e] = r3;
    L7:
        this.c = r1 + 1;
        r1 = this.c;
        if (r1 >= this.b) goto L12;
        if (this.g[r1] == ' ') goto L7;
    L12:
        char[] r4 = this.g;
        int r5 = this.d;
        return new String(r4, r5, this.e - r5);
    L20:
        throw new IllegalStateException("Unexpected end of DN: " + this.a);
    }

    public String a(String r8) {
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.a.toCharArray();
        String r0 = e();
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = this.c;
        if (r2 == this.b) goto L7;
        char r3 = this.g[r2];
        if (r3 != '\"') goto L11;
        String r4 = f();
    L20:
        if (r8.equalsIgnoreCase(r0) == true) goto L21;
        int r1 = this.c;
        if (r1 >= this.b) goto L24;
        char r5 = this.g[r1];
        if (r5 == ',') goto L33;
        if (r5 == ';') goto L33;
        if (r5 == '+') goto L33;
        throw new IllegalStateException("Malformed DN: " + this.a);
    L33:
        this.c = r1 + 1;
        r0 = e();
        if (r0 != null) goto L5;
        throw new IllegalStateException("Malformed DN: " + this.a);
    L24:
        return null;
    L21:
        return r4;
    L11:
        if (r3 == '#') goto L17;
        if (r3 == '+') goto L16;
        if (r3 == ',') goto L16;
        if (r3 == ';') goto L16;
        r4 = a();
    L16:
        r4 = "";
        goto L20
    L17:
        r4 = d();
        goto L20
    L7:
        return null;
    }

    public List<String> b(String r8) {
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.a.toCharArray();
        List<String> r0 = Collections.emptyList();
        String r1 = e();
        if (r1 != null) goto L5;
        return r0;
    L5:
        int r2 = this.c;
        if (r2 >= this.b) goto L40;
        char r3 = this.g[r2];
        if (r3 != '\"') goto L10;
        String r4 = f();
    L19:
        if (r8.equalsIgnoreCase(r1) == true) goto L21;
    L24:
        int r5 = this.c;
        if (r5 >= this.b) goto L40;
        char r6 = this.g[r5];
        if (r6 == ',') goto L35;
        if (r6 == ';') goto L35;
        if (r6 == '+') goto L35;
        throw new IllegalStateException("Malformed DN: " + this.a);
    L35:
        this.c = r5 + 1;
        r1 = e();
        if (r1 != null) goto L5;
        throw new IllegalStateException("Malformed DN: " + this.a);
    L21:
        if (r0.isEmpty() == false) goto L23;
        r0 = new ArrayList();
    L23:
        r0.add(r4);
        goto L24
    L10:
        if (r3 == '#') goto L16;
        if (r3 == '+') goto L15;
        if (r3 == ',') goto L15;
        if (r3 == ';') goto L15;
        r4 = a();
    L15:
        r4 = "";
        goto L19
    L16:
        r4 = d();
    L40:
        return r0;
    }
}
