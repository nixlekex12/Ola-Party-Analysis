package com.bykv.vk.openvk.preload.a.d;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class c implements Closeable, Flushable {
    private static final String[] a = null;
    private static final String[] b = null;
    public boolean c;
    public boolean d;
    public boolean e;
    private final Writer f;
    private int[] g;
    private int h;
    private String i;
    private String j;
    private String k;

    static {
        a = new String[TJ.FLAG_FORCESSE3];
        int r1 = 0;
    L4:
        if (r1 > 31) goto L6;
        a[r1] = String.format("\\u%04x", new Object[]{Integer.valueOf(r1)});
        r1 = r1 + 1;
        goto L4
    L6:
        String[] r0 = a;
        r0[34] = "\\\"";
        r0[92] = "\\\\";
        r0[9] = "\\t";
        r0[8] = "\\b";
        r0[10] = "\\n";
        r0[13] = "\\r";
        r0[12] = "\\f";
        String[] r2 = (String[]) r0.clone();
        b = r2;
        r2[60] = "\\u003c";
        r2[62] = "\\u003e";
        r2[38] = "\\u0026";
        r2[61] = "\\u003d";
        r2[39] = "\\u0027";
    }

    public c(Writer r2) {
        this.g = new int[32];
        a(6);
        this.j = ":";
        this.e = true;
        if (r2 == null) goto L7;
        this.f = r2;
        return;
    L7:
        throw new NullPointerException("out == null");
    }

    private c a(int r1, char r2) throws IOException {
        j();
        a(r1);
        this.f.write(r2);
        return this;
    }

    private c a(int r2, int r3, char r4) throws IOException {
        int r0 = f();
        if (r0 == r3) goto L9;
        if (r0 == r2) goto L9;
        throw new IllegalStateException("Nesting problem.");
    L9:
        if (this.k != null) goto L16;
        this.h--;
        if (r0 != r3) goto L13;
        h();
    L13:
        this.f.write(r4);
        return this;
    L16:
        throw new IllegalStateException("Dangling name: " + this.k);
    }

    private void a(int r4) {
        int r0 = this.h;
        int[] r1 = this.g;
        if (r0 != r1.length) goto L5;
        this.g = Arrays.copyOf(r1, r0 * 2);
    L5:
        int[] r2 = this.g;
        int r3 = this.h;
        this.h = r3 + 1;
        r2[r3] = r4;
    }

    private void b(int r3) {
        this.g[this.h - 1] = r3;
    }

    private void d(String r9) throws IOException {
        if (this.d == false) goto L5;
        String[] r0 = b;
    L6:
        this.f.write(34);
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
        this.f.write(r9, r4, r3 - r4);
    L21:
        this.f.write(r6);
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
        this.f.write(r9, r4, r1 - r4);
    L25:
        this.f.write(34);
        return;
    L5:
        r0 = a;
        goto L6
    }

    private int f() {
        int r0 = this.h;
        if (r0 == 0) goto L7;
        return this.g[r0 - 1];
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void g() throws IOException {
        if (this.k == null) goto L6;
        i();
        d(this.k);
        this.k = null;
        return;
    }

    private void h() throws IOException {
        if (this.i != null) goto L5;
        return;
    L5:
        this.f.write(10);
        int r0 = this.h;
        int r1 = 1;
    L6:
        if (r1 >= r0) goto L8;
        this.f.write(this.i);
        r1 = r1 + 1;
        goto L6
    }

    private void i() throws IOException {
        int r0 = f();
        if (r0 != 5) goto L6;
        this.f.write(44);
    L7:
        h();
        b(4);
        return;
    L6:
        if (r0 == 3) goto L7;
        throw new IllegalStateException("Nesting problem.");
    }

    private void j() throws IOException {
        int r0 = f();
        if (r0 == 1) goto L23;
        if (r0 != 2) goto L6;
        this.f.append(',');
        h();
        return;
    L6:
        if (r0 != 4) goto L8;
        this.f.append(this.j);
        b(5);
        return;
    L8:
        if (r0 == 6) goto L17;
        if (r0 != 7) goto L16;
        if (this.c == true) goto L17;
        throw new IllegalStateException("JSON must have only one top-level value.");
    L16:
        throw new IllegalStateException("Nesting problem.");
    L17:
        b(7);
        return;
    L23:
        b(2);
        h();
    }

    public c a() throws IOException {
        g();
        return a(1, '[');
    }

    public c a(long r2) throws IOException {
        g();
        j();
        this.f.write(Long.toString(r2));
        return this;
    }

    public c a(Boolean r2) throws IOException {
        if (r2 == null) goto L4;
        g();
        j();
        Writer r0 = this.f;
        if (r2.booleanValue() == false) goto L8;
        String r3 = "true";
    L9:
        r0.write(r3);
        return this;
    L8:
        r3 = "false";
        goto L9
    L4:
        return e();
    }

    public c a(Number r3) throws IOException {
        if (r3 == null) goto L4;
        g();
        String r0 = r3.toString();
        if (this.c == false) goto L8;
    L16:
        j();
        this.f.append(r0);
        return this;
    L8:
        if (r0.equals("-Infinity") == true) goto L15;
        if (r0.equals("Infinity") == true) goto L15;
        if (r0.equals("NaN") == false) goto L16;
    L15:
        throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(r3)));
    L4:
        return e();
    }

    public c a(String r2) throws IOException {
        if (r2 == null) goto L14;
        if (this.k != null) goto L12;
        if (this.h == 0) goto L10;
        this.k = r2;
        return this;
    L10:
        throw new IllegalStateException("JsonWriter is closed.");
    L12:
        throw new IllegalStateException();
    L14:
        throw new NullPointerException("name == null");
    }

    public c a(boolean r2) throws IOException {
        g();
        j();
        Writer r0 = this.f;
        if (r2 == false) goto L5;
        String r3 = "true";
    L6:
        r0.write(r3);
        return this;
    L5:
        r3 = "false";
        goto L6
    }

    public c b() throws IOException {
        return a(1, 2, ']');
    }

    public c b(String r1) throws IOException {
        if (r1 == null) goto L4;
        g();
        j();
        d(r1);
        return this;
    L4:
        return e();
    }

    public c c() throws IOException {
        g();
        return a(3, '{');
    }

    public final void c(String r2) {
        if (r2.length() != 0) goto L7;
        this.i = null;
        String r3 = ":";
    L5:
        this.j = r3;
        return;
    L7:
        this.i = r2;
        r3 = ": ";
        goto L5
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f.close();
        int r0 = this.h;
        if (r0 > 1) goto L10;
        if (r0 == 1) goto L6;
    L7:
        this.h = 0;
        return;
    L6:
        if (this.g[r0 - 1] == 7) goto L7;
    L10:
        throw new IOException("Incomplete document");
    }

    public c d() throws IOException {
        return a(3, 5, '}');
    }

    public c e() throws IOException {
        if (this.k != null) goto L5;
    L9:
        j();
        this.f.write("null");
        return this;
    L5:
        if (this.e == false) goto L7;
        g();
        goto L9
    L7:
        this.k = null;
        return this;
    }

    public void flush() throws IOException {
        if (this.h == 0) goto L7;
        this.f.flush();
        return;
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }
}
