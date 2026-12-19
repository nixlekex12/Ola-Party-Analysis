package com.google.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class b implements Closeable, Flushable {
    private static final String[] k = null;
    private static final String[] l = null;
    private final Writer a;
    private int[] b;
    private int c;
    private String d;
    private String f;
    private boolean g;
    private boolean h;
    private String i;
    private boolean j;

    static {
        k = new String[TJ.FLAG_FORCESSE3];
        int r1 = 0;
    L4:
        if (r1 > 31) goto L6;
        k[r1] = String.format("\\u%04x", new Object[]{Integer.valueOf(r1)});
        r1 = r1 + 1;
        goto L4
    L6:
        String[] r0 = k;
        r0[34] = "\\\"";
        r0[92] = "\\\\";
        r0[9] = "\\t";
        r0[8] = "\\b";
        r0[10] = "\\n";
        r0[13] = "\\r";
        r0[12] = "\\f";
        String[] r2 = (String[]) r0.clone();
        l = r2;
        r2[60] = "\\u003c";
        r2[62] = "\\u003e";
        r2[38] = "\\u0026";
        r2[61] = "\\u003d";
        r2[39] = "\\u0027";
    }

    public b(Writer r2) {
        this.b = new int[32];
        v(6);
        this.f = ":";
        this.j = true;
        if (r2 == null) goto L7;
        this.a = r2;
        return;
    L7:
        throw new NullPointerException("out == null");
    }

    private void Q(String r9) throws IOException {
        if (this.h == false) goto L5;
        String[] r0 = l;
    L6:
        this.a.write(34);
        int r1 = r9.length();
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= r1) goto L23;
        char r5 = r9.charAt(r3);
        if (r5 >= 128) goto L14;
        String r6 = r0[r5];
        if (r6 == null) goto L22;
    L19:
        if (r4 >= r3) goto L21;
        this.a.write(r9, r4, r3 - r4);
    L21:
        this.a.write(r6);
        r4 = r3 + 1;
    L22:
        r3 = r3 + 1;
        goto L7
    L14:
        if (r5 != 8232) goto L17;
        r6 = "\\u2028";
        goto L19
    L17:
        if (r5 != 8233) goto L22;
        r6 = "\\u2029";
        goto L19
    L23:
        if (r4 >= r1) goto L25;
        this.a.write(r9, r4, r1 - r4);
    L25:
        this.a.write(34);
        return;
    L5:
        r0 = k;
        goto L6
    }

    private void a() throws IOException {
        int r0 = u();
        if (r0 != 5) goto L6;
        this.a.write(44);
    L7:
        n();
        w(4);
        return;
    L6:
        if (r0 == 3) goto L7;
        throw new IllegalStateException("Nesting problem.");
    }

    private void b() throws IOException {
        int r0 = u();
        if (r0 == 1) goto L20;
        if (r0 != 2) goto L6;
        this.a.append(',');
    L21:
        n();
        return;
    L6:
        if (r0 != 4) goto L8;
        this.a.append(this.f);
        w(5);
        return;
    L8:
        if (r0 == 6) goto L17;
        if (r0 != 7) goto L16;
        if (this.g == true) goto L17;
        throw new IllegalStateException("JSON must have only one top-level value.");
    L16:
        throw new IllegalStateException("Nesting problem.");
    L17:
        w(7);
        return;
    L20:
        w(2);
        goto L21
    }

    private void c0() throws IOException {
        if (this.i == null) goto L6;
        a();
        Q(this.i);
        this.i = null;
        return;
    }

    private b e(int r2, int r3, char r4) throws IOException {
        int r0 = u();
        if (r0 == r3) goto L9;
        if (r0 == r2) goto L9;
        throw new IllegalStateException("Nesting problem.");
    L9:
        if (this.i != null) goto L16;
        this.c--;
        if (r0 != r3) goto L13;
        n();
    L13:
        this.a.write(r4);
        return this;
    L16:
        throw new IllegalStateException("Dangling name: " + this.i);
    }

    private void n() throws IOException {
        if (this.d != null) goto L5;
        return;
    L5:
        this.a.write(10);
        int r0 = this.c;
        int r1 = 1;
    L6:
        if (r1 >= r0) goto L8;
        this.a.write(this.d);
        r1 = r1 + 1;
        goto L6
    }

    private b s(int r1, char r2) throws IOException {
        b();
        v(r1);
        this.a.write(r2);
        return this;
    }

    private int u() {
        int r0 = this.c;
        if (r0 == 0) goto L7;
        return this.b[r0 - 1];
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void v(int r4) {
        int r0 = this.c;
        int[] r1 = this.b;
        if (r0 != r1.length) goto L5;
        this.b = Arrays.copyOf(r1, r0 * 2);
    L5:
        int[] r2 = this.b;
        int r3 = this.c;
        this.c = r3 + 1;
        r2[r3] = r4;
    }

    private void w(int r3) {
        this.b[this.c - 1] = r3;
    }

    public final void B(boolean r1) {
        this.h = r1;
    }

    public final void C(String r2) {
        if (r2.length() != 0) goto L5;
        this.d = null;
        String r3 = ":";
    L6:
        this.f = r3;
        return;
    L5:
        this.d = r2;
        r3 = ": ";
        goto L6
    }

    public final void K(boolean r1) {
        this.g = r1;
    }

    public final void O(boolean r1) {
        this.j = r1;
    }

    public b R(long r2) throws IOException {
        c0();
        b();
        this.a.write(Long.toString(r2));
        return this;
    }

    public b V(Boolean r2) throws IOException {
        if (r2 == null) goto L4;
        c0();
        b();
        Writer r0 = this.a;
        if (r2.booleanValue() == false) goto L8;
        String r3 = "true";
    L9:
        r0.write(r3);
        return this;
    L8:
        r3 = "false";
        goto L9
    L4:
        return p();
    }

    public b W(Number r4) throws IOException {
        if (r4 == null) goto L4;
        c0();
        String r0 = r4.toString();
        if (this.g == false) goto L8;
    L16:
        b();
        this.a.append(r0);
        return this;
    L8:
        if (r0.equals("-Infinity") == true) goto L15;
        if (r0.equals("Infinity") == true) goto L15;
        if (r0.equals("NaN") == false) goto L16;
    L15:
        throw new IllegalArgumentException("Numeric values must be finite, but was " + r4);
    L4:
        return p();
    }

    public b a0(String r1) throws IOException {
        if (r1 == null) goto L4;
        c0();
        b();
        Q(r1);
        return this;
    L4:
        return p();
    }

    public b b0(boolean r2) throws IOException {
        c0();
        b();
        Writer r0 = this.a;
        if (r2 == false) goto L5;
        String r3 = "true";
    L6:
        r0.write(r3);
        return this;
    L5:
        r3 = "false";
        goto L6
    }

    public b c() throws IOException {
        c0();
        return s(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        int r0 = this.c;
        if (r0 > 1) goto L10;
        if (r0 == 1) goto L6;
    L7:
        this.c = 0;
        return;
    L6:
        if (this.b[r0 - 1] == 7) goto L7;
    L10:
        throw new IOException("Incomplete document");
    }

    public b d() throws IOException {
        c0();
        return s(3, '{');
    }

    public void flush() throws IOException {
        if (this.c == 0) goto L7;
        this.a.flush();
        return;
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public b g() throws IOException {
        return e(1, 2, ']');
    }

    public b h() throws IOException {
        return e(3, 5, '}');
    }

    public final boolean i() {
        return this.j;
    }

    public final boolean j() {
        return this.h;
    }

    public boolean k() {
        return this.g;
    }

    public b m(String r2) throws IOException {
        if (r2 == null) goto L14;
        if (this.i != null) goto L12;
        if (this.c == 0) goto L10;
        this.i = r2;
        return this;
    L10:
        throw new IllegalStateException("JsonWriter is closed.");
    L12:
        throw new IllegalStateException();
    L14:
        throw new NullPointerException("name == null");
    }

    public b p() throws IOException {
        if (this.i != null) goto L5;
    L9:
        b();
        this.a.write("null");
        return this;
    L5:
        if (this.j == false) goto L7;
        c0();
        goto L9
    L7:
        this.i = null;
        return this;
    }
}
