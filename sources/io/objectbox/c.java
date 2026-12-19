package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import io.objectbox.exception.DbException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    final byte[] a;
    File b;
    private File c;
    private String d;
    long e;
    long f;

    @Nullable
    Object g;

    @Nullable
    Object h;
    int i;
    private boolean j;
    boolean k;
    int l;
    int m;
    boolean n;
    int o;
    boolean p;
    boolean q;
    boolean r;
    short s;
    long t;
    h<?> u;
    final List<EntityInfo<?>> v;
    private d<InputStream> w;

    @Internal
    public c(byte[] r3) {
        this.e = 1048576;
        this.v = new ArrayList();
        if (r3 == null) goto L7;
        this.a = Arrays.copyOf(r3, r3.length);
        return;
    L7:
        throw new IllegalArgumentException("Model may not be null");
    }

    private void c() {
        if (this.w == null) goto L36;
        File r1 = new File(BoxStore.u(this.b), "data.mdb");
        if (r1.exists() == false) goto L39;
        return;
    L39:
        InputStream r2 = this.w.a();     // Catch: Throwable -> L27 Exception -> L29
    L43:
        if (r2 == null) goto L26;
        BufferedInputStream r3 = new BufferedInputStream(r2);     // Catch: Throwable -> L21 Exception -> L23
        BufferedOutputStream r4 = new BufferedOutputStream(new FileOutputStream(r1));     // Catch: Throwable -> L17 Exception -> L19
        org.greenrobot.essentials.io.a.a(r3, r4);     // Catch: Throwable -> L13 Exception -> L15
        org.greenrobot.essentials.io.a.b(r4);
        org.greenrobot.essentials.io.a.b(r3);
        return;
    L15:
        Exception e = e;
        BufferedOutputStream r5 = r4;
        r2 = r3;
    L37:
    L33:
        Throwable th = th;
    L34:
        org.greenrobot.essentials.io.a.b(r5);
        org.greenrobot.essentials.io.a.b(r2);
        throw th;
    L32:
        throw new DbException("Could not provision initial data file", e);     // Catch: Throwable -> L33
    L13:
        th = th;
        r5 = r4;
        r2 = r3;
        goto L34
    L19:
        e = e;
        r2 = r3;
    L24:
        Exception r6 = e;
        r5 = null;
        e = r6;
    L17:
        th = th;
        r2 = r3;
    L22:
        Throwable r7 = th;
        r5 = null;
        th = r7;
        goto L34
    L26:
        throw new DbException("Factory did not provide a resource");     // Catch: Throwable -> L21 Exception -> L23
    L23:
        e = e;
    L21:
        th = th;
    L29:
        e = move-exception;
        r2 = null;
        e = e;
        r5 = null;
    L27:
        th = move-exception;
        r2 = null;
        th = th;
        r5 = null;
        goto L34
    }

    private static String d(@Nullable String r0) {
        if (r0 != null) goto L6;
        return "objectbox";
    L6:
        return r0;
    }

    static File g(@Nullable File r1, @Nullable String r2) {
        String r3 = d(r2);
        if (r1 == null) goto L7;
        return new File(r1, r3);
    L7:
        return new File(r3);
    }

    public BoxStore a() {
        if (this.b != null) goto L5;
        String r0 = d(this.d);
        this.d = r0;
        this.b = g(this.c, r0);
    L5:
        c();
        return new BoxStore(this);
    }

    byte[] b(String r7) {
        io.objectbox.flatbuffers.b r0 = new io.objectbox.flatbuffers.b();
        r0.u(true);
        int r8 = r0.n(r7);
        io.objectbox.model.a.n(r0);
        io.objectbox.model.a.b(r0, r8);
        io.objectbox.model.a.e(r0, this.e);
        io.objectbox.model.a.c(r0, this.l);
        io.objectbox.model.a.f(r0, this.m);
        short r9 = this.s;
        if (r9 == 0) goto L8;
        io.objectbox.model.a.k(r0, r9);
        long r4 = this.t;
        if (r4 == 0) goto L8;
        io.objectbox.model.a.l(r0, r4);
    L8:
        if (this.p == false) goto L11;
        io.objectbox.model.a.i(r0, true);
    L11:
        if (this.r == false) goto L14;
        io.objectbox.model.a.j(r0, true);
    L14:
        if (this.q == false) goto L17;
        io.objectbox.model.a.h(r0, true);
    L17:
        if (this.n == false) goto L19;
        io.objectbox.model.a.g(r0, true);
    L19:
        int r10 = this.i;
        if (r10 == 0) goto L22;
        io.objectbox.model.a.a(r0, r10);
    L22:
        long r5 = this.f;
        if (r5 <= 0) goto L25;
        io.objectbox.model.a.d(r0, r5);
    L25:
        r0.r(io.objectbox.model.a.m(r0));
        return r0.F();
    }

    public c e(File r2) {
        if (this.d != null) goto L14;
        if (this.j == false) goto L7;
    L11:
        this.b = r2;
        return this;
    L7:
        if (this.c == null) goto L11;
        throw new IllegalArgumentException("Already has base directory, cannot assign directory");
    L14:
        throw new IllegalArgumentException("Already has name, cannot assign directory");
    }

    @Internal
    public void f(EntityInfo<?> r2) {
        this.v.add(r2);
    }
}
