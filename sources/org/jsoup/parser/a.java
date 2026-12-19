package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import org.jsoup.UncheckedIOException;

/* JADX INFO: loaded from: classes12.dex */
public final class a {
    private char[] a;
    private Reader b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private String[] h;
    private boolean i;

    public a(Reader r2) {
        this(r2, 32768);
    }

    public a(Reader r2, int r3) {
        this.g = -1;
        this.h = new String[512];
        org.jsoup.helper.a.i(r2);
        org.jsoup.helper.a.c(r2.markSupported());
        this.b = r2;
        if (r3 <= 32768) goto L5;
        r3 = 32768;
    L5:
        this.a = new char[r3];
        b();
    }

    public a(String r2) {
        this(new StringReader(r2), r2.length());
    }

    static boolean I(char[] r4, int r5, int r6, String r7) {
        if (r6 != r7.length()) goto L13;
        int r0 = 0;
    L5:
        int r2 = r6 - 1;
        if (r6 == 0) goto L11;
        int r8 = r5 + 1;
        int r3 = r0 + 1;
        if (r4[r5] != r7.charAt(r0)) goto L9;
        r5 = r8;
        r6 = r2;
        r0 = r3;
        goto L5
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    private void b() {
        if (this.i == true) goto L37;
        int r0 = this.e;
        if (r0 < this.d) goto L43;
        int r1 = this.g;
        if (r1 == (-1)) goto L10;
        int r2 = r0 - r1;
        r0 = r1;
    L38:
        long r5 = r0;
        long r7 = this.b.skip(r5);     // Catch: IOException -> L34
        this.b.mark(32768);     // Catch: IOException -> L34
        int r4 = 0;
    L12:
        boolean r10 = true;
        if (r4 > 1024) goto L20;
        Reader r9 = this.b;     // Catch: IOException -> L34
        char[] r11 = this.a;     // Catch: IOException -> L34
        int r12 = r9.read(r11, r4, r11.length - r4);     // Catch: IOException -> L34
        if (r12 != (-1)) goto L17;
        this.i = true;     // Catch: IOException -> L34
    L17:
        if (r12 <= 0) goto L20;
        r4 = r4 + r12;     // Catch: IOException -> L34
    L20:
        this.b.reset();     // Catch: IOException -> L34
        if (r4 > 0) goto L23;
        return;
    L23:
        if (r7 == r5) goto L26;
        r10 = false;
    L26:
        org.jsoup.helper.a.c(r10);     // Catch: IOException -> L34
        this.c = r4;     // Catch: IOException -> L34
        this.f += r0;     // Catch: IOException -> L34
        this.e = r2;     // Catch: IOException -> L34
        if (this.g == (-1)) goto L30;
        this.g = 0;     // Catch: IOException -> L34
    L30:
        if (r4 <= 24576) goto L32;
        r4 = 24576;
    L32:
        this.d = r4;     // Catch: IOException -> L34
        return;
    L34:
        e = move-exception;
        throw new UncheckedIOException(e);
    L10:
        r2 = 0;
        goto L38
    L43:
        return;
    }

    private static String c(char[] r4, String[] r5, int r6, int r7) {
        if (r7 <= 12) goto L7;
        return new String(r4, r6, r7);
    L7:
        if (r7 >= 1) goto L10;
        return "";
    L10:
        int r0 = r7 * 31;
        int r1 = 0;
        int r2 = r6;
    L11:
        if (r1 >= r7) goto L13;
        int r3 = r2 + 1;
        r0 = (r0 * 31) + r4[r2];
        r1 = r1 + 1;
        r2 = r3;
        goto L11
    L13:
        int r8 = r0 & 511;
        String r9 = r5[r8];
        if (r9 != null) goto L17;
        String r10 = new String(r4, r6, r7);
        r5[r8] = r10;
        return r10;
    L17:
        if (I(r4, r6, r7, r9) == false) goto L19;
        return r9;
    L19:
        String r11 = new String(r4, r6, r7);
        r5[r8] = r11;
        return r11;
    }

    private boolean u() {
        if (this.e < this.c) goto L5;
        return true;
    L5:
        return false;
    }

    boolean A(char... r6) {
        if (t() == false) goto L5;
        return false;
    L5:
        b();
        char r0 = this.a[this.e];
        int r2 = r6.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        if (r6[r3] == r0) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    boolean B(char[] r3) {
        b();
        if (t() == false) goto L5;
    L7:
        return false;
    L5:
        if (Arrays.binarySearch(r3, this.a[this.e]) < 0) goto L7;
        return true;
    }

    boolean C() {
        if (t() == false) goto L5;
        return false;
    L5:
        char r0 = this.a[this.e];
        if (r0 >= '0') goto L8;
        return false;
    L8:
        if (r0 > '9') goto L12;
        return true;
    L12:
        return false;
    }

    boolean D(String r7) {
        b();
        int r0 = r7.length();
        if (r0 <= (this.c - this.e)) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L11;
        if (Character.toUpperCase(r7.charAt(r1)) != Character.toUpperCase(this.a[this.e + r1])) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    boolean E() {
        if (t() == false) goto L5;
        return false;
    L5:
        char r0 = this.a[this.e];
        if (r0 < 'A') goto L10;
        if (r0 > 'Z') goto L10;
    L15:
        return true;
    L10:
        if (r0 < 'a') goto L14;
        if (r0 <= 'z') goto L15;
    L14:
        if (Character.isLetter(r0) == true) goto L15;
        return false;
    }

    int F(char r3) {
        b();
        int r0 = this.e;
    L4:
        if (r0 >= this.c) goto L10;
        if (r3 == this.a[r0]) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r0 - this.e;
    L10:
        return -1;
    }

    int G(CharSequence r9) {
        b();
        char r0 = r9.charAt(0);
        int r1 = this.e;
    L4:
        if (r1 >= this.c) goto L24;
        int r3 = 1;
        if (r0 == this.a[r1]) goto L12;
    L7:
        r1 = r1 + 1;
        if (r1 >= this.c) goto L12;
        if (r0 != this.a[r1]) goto L7;
    L12:
        int r2 = r1 + 1;
        int r4 = (r9.length() + r2) - 1;
        int r5 = this.c;
        if (r1 >= r5) goto L23;
        if (r4 > r5) goto L23;
        int r6 = r2;
    L16:
        if (r6 >= r4) goto L20;
        if (r9.charAt(r3) != this.a[r6]) goto L20;
        r6 = r6 + 1;
        r3 = r3 + 1;
    L20:
        if (r6 != r4) goto L23;
        return r1 - this.e;
    L23:
        r1 = r2;
        goto L4
    L24:
        return -1;
    }

    public int H() {
        return this.f + this.e;
    }

    void J() {
        int r0 = this.g;
        if (r0 == (-1)) goto L7;
        this.e = r0;
        L();
        return;
    L7:
        throw new UncheckedIOException(new IOException("Mark invalid"));
    }

    void K() {
        int r0 = this.e;
        if (r0 < 1) goto L7;
        this.e = r0 - 1;
        return;
    L7:
        throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
    }

    void L() {
        this.g = -1;
    }

    public void a() {
        this.e++;
    }

    public void d() {
        Reader r0 = this.b;
        if (r0 != null) goto L14;
        return;
    L14:
        r0.close();     // Catch: Throwable -> L8 IOException -> L13
    L8:
        th = move-exception;
        this.b = null;
        this.a = null;
        this.h = null;
        throw th;
    L11:
        this.b = null;
        this.a = null;
        this.h = null;
    }

    char e() {
        b();
        if (u() == false) goto L5;
        char r0 = 65535;
    L6:
        this.e++;
        return r0;
    L5:
        r0 = this.a[this.e];
        goto L6
    }

    String f() {
        int r0 = this.e;
        int r1 = this.c;
        char[] r2 = this.a;
        int r3 = r0;
    L3:
        if (r3 >= r1) goto L11;
        char r4 = r2[r3];
        if (r4 == 0) goto L11;
        if (r4 == '&') goto L11;
        if (r4 == '<') goto L11;
        r3 = r3 + 1;
    L11:
        this.e = r3;
        if (r3 > r0) goto L20;
        return "";
    L20:
        return c(this.a, this.h, r0, r3 - r0);
    }

    String g() {
        b();
        int r0 = this.e;
    L3:
        int r1 = this.e;
        if (r1 >= this.c) goto L11;
        char r2 = this.a[r1];
        if (r2 < '0') goto L11;
        if (r2 > '9') goto L11;
        this.e = r1 + 1;
    L11:
        return c(this.a, this.h, r0, r1 - r0);
    }

    String h() {
        b();
        int r0 = this.e;
    L3:
        int r1 = this.e;
        if (r1 >= this.c) goto L19;
        char r2 = this.a[r1];
        if (r2 < '0') goto L10;
        if (r2 > '9') goto L10;
    L17:
        this.e = r1 + 1;
    L10:
        if (r2 < 'A') goto L14;
        if (r2 <= 'F') goto L17;
    L14:
        if (r2 < 'a') goto L19;
        if (r2 <= 'f') goto L17;
    L19:
        return c(this.a, this.h, r0, r1 - r0);
    }

    String i() {
        b();
        int r0 = this.e;
    L3:
        int r1 = this.e;
        if (r1 >= this.c) goto L17;
        char r2 = this.a[r1];
        if (r2 < 'A') goto L10;
        if (r2 > 'Z') goto L10;
    L15:
        this.e++;
    L10:
        if (r2 < 'a') goto L14;
        if (r2 <= 'z') goto L15;
    L14:
        if (Character.isLetter(r2) == true) goto L15;
    L17:
        return c(this.a, this.h, r0, this.e - r0);
    }

    String j() {
        b();
        int r0 = this.e;
    L3:
        int r1 = this.e;
        if (r1 >= this.c) goto L17;
        char r2 = this.a[r1];
        if (r2 < 'A') goto L10;
        if (r2 > 'Z') goto L10;
    L15:
        this.e++;
    L10:
        if (r2 < 'a') goto L14;
        if (r2 <= 'z') goto L15;
    L14:
        if (Character.isLetter(r2) == true) goto L15;
    L17:
        if (u() == true) goto L24;
        char[] r3 = this.a;
        int r4 = this.e;
        char r5 = r3[r4];
        if (r5 < '0') goto L24;
        if (r5 > '9') goto L24;
        this.e = r4 + 1;
    L24:
        return c(this.a, this.h, r0, this.e - r0);
    }

    String k() {
        int r0 = this.e;
        int r1 = this.c;
        char[] r2 = this.a;
        int r3 = r0;
    L3:
        if (r3 >= r1) goto L9;
        char r4 = r2[r3];
        if (r4 == 0) goto L9;
        if (r4 == '<') goto L9;
        r3 = r3 + 1;
    L9:
        this.e = r3;
        if (r3 > r0) goto L17;
        return "";
    L17:
        return c(this.a, this.h, r0, r3 - r0);
    }

    String l() {
        b();
        int r0 = this.e;
        int r1 = this.c;
        char[] r2 = this.a;
        int r3 = r0;
    L3:
        if (r3 >= r1) goto L23;
        char r4 = r2[r3];
        if (r4 == 0) goto L23;
        if (r4 == ' ') goto L23;
        if (r4 == '/') goto L23;
        if (r4 == '<') goto L23;
        if (r4 == '>') goto L23;
        if (r4 == '\t') goto L23;
        if (r4 == '\n') goto L23;
        if (r4 == '\f') goto L23;
        if (r4 == '\r') goto L23;
        r3 = r3 + 1;
    L23:
        this.e = r3;
        if (r3 > r0) goto L38;
        return "";
    L38:
        return c(this.a, this.h, r0, r3 - r0);
    }

    public String m(char r4) {
        int r5 = F(r4);
        if (r5 == (-1)) goto L7;
        String r0 = c(this.a, this.h, this.e, r5);
        this.e += r5;
        return r0;
    L7:
        return q();
    }

    String n(String r5) {
        int r0 = G(r5);
        if (r0 == (-1)) goto L7;
        String r6 = c(this.a, this.h, this.e, r0);
        this.e += r0;
        return r6;
    L7:
        if ((this.c - this.e) < r5.length()) goto L9;
        int r1 = (this.c - r5.length()) + 1;
        char[] r7 = this.a;
        String[] r2 = this.h;
        int r3 = this.e;
        String r8 = c(r7, r2, r3, r1 - r3);
        this.e = r1;
        return r8;
    L9:
        return q();
    }

    public String o(char... r9) {
        b();
        int r0 = this.e;
        int r1 = this.c;
        char[] r2 = this.a;
        int r3 = r9.length;
        int r4 = r0;
    L3:
        if (r4 >= r1) goto L11;
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L10;
        if (r2[r4] == r9[r5]) goto L11;
        r5 = r5 + 1;
        goto L5
    L10:
        r4 = r4 + 1;
    L11:
        this.e = r4;
        if (r4 > r0) goto L19;
        return "";
    L19:
        return c(this.a, this.h, r0, r4 - r0);
    }

    String p(char... r6) {
        b();
        int r0 = this.e;
        int r1 = this.c;
        char[] r2 = this.a;
        int r3 = r0;
    L3:
        if (r3 >= r1) goto L8;
        if (Arrays.binarySearch(r6, r2[r3]) >= 0) goto L8;
        r3 = r3 + 1;
    L8:
        this.e = r3;
        if (r3 > r0) goto L15;
        return "";
    L15:
        return c(this.a, this.h, r0, r3 - r0);
    }

    String q() {
        b();
        char[] r0 = this.a;
        String[] r1 = this.h;
        int r2 = this.e;
        String r3 = c(r0, r1, r2, this.c - r2);
        this.e = this.c;
        return r3;
    }

    boolean r(String r3) {
        Locale r0 = Locale.ENGLISH;
        String r1 = r3.toLowerCase(r0);
        String r4 = r3.toUpperCase(r0);
        if (G(r1) <= (-1)) goto L5;
    L8:
        return true;
    L5:
        if (G(r4) > (-1)) goto L8;
        return false;
    }

    public char s() {
        b();
        if (u() == false) goto L6;
        return 65535;
    L6:
        return this.a[this.e];
    }

    public boolean t() {
        b();
        if (this.e < this.c) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        int r0 = this.c;
        int r1 = this.e;
        if ((r0 - r1) >= 0) goto L7;
        return "";
    L7:
        return new String(this.a, r1, r0 - r1);
    }

    void v() {
        if ((this.c - this.e) >= 1024) goto L5;
        this.d = 0;
    L5:
        b();
        this.g = this.e;
    }

    boolean w(String r2) {
        b();
        if (z(r2) == false) goto L6;
        this.e += r2.length();
        return true;
    L6:
        return false;
    }

    boolean x(String r2) {
        if (D(r2) == false) goto L6;
        this.e += r2.length();
        return true;
    L6:
        return false;
    }

    boolean y(char r3) {
        if (t() == false) goto L5;
    L7:
        return false;
    L5:
        if (this.a[this.e] != r3) goto L7;
        return true;
    }

    boolean z(String r7) {
        b();
        int r0 = r7.length();
        if (r0 <= (this.c - this.e)) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L11;
        if (r7.charAt(r1) != this.a[this.e + r1]) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }
}
