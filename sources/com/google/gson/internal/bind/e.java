package com.google.gson.internal.bind;

import com.google.gson.o;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.google.gson.stream.a {
    private static final Reader v = null;
    private static final Object w = null;
    private Object[] r;
    private int s;
    private String[] t;
    private int[] u;

    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] r1, int r2, int r3) throws IOException {
            throw new AssertionError();
        }
    }

    static {
        v = new a();
        w = new Object();
    }

    public e(com.google.gson.k r3) {
        super(v);
        this.r = new Object[32];
        this.t = new String[32];
        this.u = new int[32];
        n0(r3);
    }

    private void j0(JsonToken r4) throws IOException {
        if (R() != r4) goto L6;
        return;
    L6:
        throw new IllegalStateException("Expected " + r4 + " but was " + R() + n());
    }

    private Object k0() {
        return this.r[this.s - 1];
    }

    private Object l0() {
        Object[] r0 = this.r;
        int r1 = this.s - 1;
        this.s = r1;
        Object r2 = r0[r1];
        r0[r1] = null;
        return r2;
    }

    private String n() {
        return " at path " + D();
    }

    private void n0(Object r4) {
        int r0 = this.s;
        Object[] r1 = this.r;
        if (r0 != r1.length) goto L5;
        int r2 = r0 * 2;
        this.r = Arrays.copyOf(r1, r2);
        this.u = Arrays.copyOf(this.u, r2);
        this.t = (String[]) Arrays.copyOf(this.t, r2);
    L5:
        Object[] r3 = this.r;
        int r5 = this.s;
        this.s = r5 + 1;
        r3[r5] = r4;
    }

    @Override // com.google.gson.stream.a
    public void C() throws IOException {
        j0(JsonToken.NULL);
        l0();
        int r0 = this.s;
        if (r0 <= 0) goto L6;
        int[] r1 = this.u;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    }

    @Override // com.google.gson.stream.a
    public String D() {
        StringBuilder r0 = new StringBuilder();
        r0.append('$');
        int r1 = 0;
    L4:
        if (r1 >= this.s) goto L19;
        Object[] r2 = this.r;
        Object r3 = r2[r1];
        if ((r3 instanceof com.google.gson.h) == false) goto L11;
        r1 = r1 + 1;
        if ((r2[r1] instanceof Iterator) == false) goto L17;
        r0.append('[');
        r0.append(this.u[r1]);
        r0.append(']');
    L17:
        r1 = r1 + 1;
        goto L4
    L11:
        if ((r3 instanceof com.google.gson.m) == false) goto L17;
        r1 = r1 + 1;
        if ((r2[r1] instanceof Iterator) == false) goto L17;
        r0.append('.');
        String r4 = this.t[r1];
        if (r4 == null) goto L17;
        r0.append(r4);
        goto L17
    L19:
        return r0.toString();
    }

    @Override // com.google.gson.stream.a
    public String O() throws IOException {
        JsonToken r0 = R();
        JsonToken r1 = JsonToken.STRING;
        if (r0 != r1) goto L5;
    L9:
        String r2 = ((o) l0()).g();
        int r3 = this.s;
        if (r3 <= 0) goto L12;
        int[] r4 = this.u;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L12:
        return r2;
    L5:
        if (r0 == JsonToken.NUMBER) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + n());
    }

    @Override // com.google.gson.stream.a
    public JsonToken R() throws IOException {
        if (this.s == 0) goto L5;
        Object r0 = k0();
        if ((r0 instanceof Iterator) == false) goto L20;
        boolean r1 = this.r[this.s - 2] instanceof com.google.gson.m;
        Iterator r2 = (Iterator) r0;
        if (r2.hasNext() == false) goto L15;
        if (r1 == true) goto L12;
        n0(r2.next());
        return R();
    L12:
        return JsonToken.NAME;
    L15:
        if (r1 == false) goto L18;
        return JsonToken.END_OBJECT;
    L18:
        return JsonToken.END_ARRAY;
    L20:
        if ((r0 instanceof com.google.gson.m) == false) goto L24;
        return JsonToken.BEGIN_OBJECT;
    L24:
        if ((r0 instanceof com.google.gson.h) == false) goto L28;
        return JsonToken.BEGIN_ARRAY;
    L28:
        if ((r0 instanceof o) == false) goto L44;
        o r3 = (o) r0;
        if (r3.r() == false) goto L34;
        return JsonToken.STRING;
    L34:
        if (r3.o() == false) goto L38;
        return JsonToken.BOOLEAN;
    L38:
        if (r3.q() == false) goto L42;
        return JsonToken.NUMBER;
    L42:
        throw new AssertionError();
    L44:
        if ((r0 instanceof com.google.gson.l) == false) goto L48;
        return JsonToken.NULL;
    L48:
        if (r0 != w) goto L52;
        throw new IllegalStateException("JsonReader is closed");
    L52:
        throw new AssertionError();
    L5:
        return JsonToken.END_DOCUMENT;
    }

    @Override // com.google.gson.stream.a
    public void a() throws IOException {
        j0(JsonToken.BEGIN_ARRAY);
        n0(((com.google.gson.h) k0()).iterator());
        this.u[this.s - 1] = 0;
    }

    @Override // com.google.gson.stream.a
    public void b() throws IOException {
        j0(JsonToken.BEGIN_OBJECT);
        n0(((com.google.gson.m) k0()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.r = new Object[]{w};
        this.s = 1;
    }

    @Override // com.google.gson.stream.a
    public void g() throws IOException {
        j0(JsonToken.END_ARRAY);
        l0();
        l0();
        int r0 = this.s;
        if (r0 <= 0) goto L6;
        int[] r1 = this.u;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    }

    @Override // com.google.gson.stream.a
    public void h() throws IOException {
        j0(JsonToken.END_OBJECT);
        l0();
        l0();
        int r0 = this.s;
        if (r0 <= 0) goto L6;
        int[] r1 = this.u;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    }

    @Override // com.google.gson.stream.a
    public void h0() throws IOException {
        if (R() != JsonToken.NAME) goto L5;
        w();
        this.t[this.s - 2] = "null";
    L8:
        int r0 = this.s;
        if (r0 <= 0) goto L12;
        int[] r1 = this.u;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    L12:
        return;
    L5:
        l0();
        int r3 = this.s;
        if (r3 <= 0) goto L8;
        this.t[r3 - 1] = "null";
        goto L8
    }

    @Override // com.google.gson.stream.a
    public boolean j() throws IOException {
        JsonToken r0 = R();
        if (r0 != JsonToken.END_OBJECT) goto L5;
    L7:
        return false;
    L5:
        if (r0 == JsonToken.END_ARRAY) goto L7;
        return true;
    }

    public void m0() throws IOException {
        j0(JsonToken.NAME);
        Map.Entry r0 = (Map.Entry) ((Iterator) k0()).next();
        n0(r0.getValue());
        n0(new o((String) r0.getKey()));
    }

    @Override // com.google.gson.stream.a
    public boolean p() throws IOException {
        j0(JsonToken.BOOLEAN);
        boolean r0 = ((o) l0()).a();
        int r1 = this.s;
        if (r1 <= 0) goto L5;
        int[] r2 = this.u;
        int r3 = r1 - 1;
        r2[r3] = r2[r3] + 1;
    L5:
        return r0;
    }

    @Override // com.google.gson.stream.a
    public double s() throws IOException {
        JsonToken r0 = R();
        JsonToken r1 = JsonToken.NUMBER;
        if (r0 != r1) goto L5;
    L9:
        double r2 = ((o) k0()).l();
        if (k() == false) goto L12;
    L18:
        l0();
        int r3 = this.s;
        if (r3 <= 0) goto L21;
        int[] r4 = this.u;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L21:
        return r2;
    L12:
        if (Double.isNaN(r2) == true) goto L17;
        if (Double.isInfinite(r2) == false) goto L18;
    L17:
        throw new NumberFormatException("JSON forbids NaN and infinities: " + r2);
    L5:
        if (r0 == JsonToken.STRING) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + n());
    }

    @Override // com.google.gson.stream.a
    public String toString() {
        return e.class.getSimpleName();
    }

    @Override // com.google.gson.stream.a
    public int u() throws IOException {
        JsonToken r0 = R();
        JsonToken r1 = JsonToken.NUMBER;
        if (r0 != r1) goto L5;
    L9:
        int r2 = ((o) k0()).c();
        l0();
        int r3 = this.s;
        if (r3 <= 0) goto L12;
        int[] r4 = this.u;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L12:
        return r2;
    L5:
        if (r0 == JsonToken.STRING) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + n());
    }

    @Override // com.google.gson.stream.a
    public long v() throws IOException {
        JsonToken r0 = R();
        JsonToken r1 = JsonToken.NUMBER;
        if (r0 != r1) goto L5;
    L9:
        long r2 = ((o) k0()).m();
        l0();
        int r3 = this.s;
        if (r3 <= 0) goto L12;
        int[] r4 = this.u;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L12:
        return r2;
    L5:
        if (r0 == JsonToken.STRING) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + n());
    }

    @Override // com.google.gson.stream.a
    public String w() throws IOException {
        j0(JsonToken.NAME);
        Map.Entry r0 = (Map.Entry) ((Iterator) k0()).next();
        String r1 = (String) r0.getKey();
        this.t[this.s - 1] = r1;
        n0(r0.getValue());
        return r1;
    }
}
