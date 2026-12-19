package com.ycloud.common;

import com.ycloud.api.config.ResolutionType;
import com.ycloud.api.config.g;
import com.ycloud.api.config.h;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static d w;
    private h a;
    private AtomicBoolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private int h;
    private String[] i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String[] q;
    private String[] r;
    private String[] s;
    private boolean t;
    private float[] u;
    private float[] v;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ResolutionType.values().length];
            a = r0;
            r0[ResolutionType.R384X640.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[ResolutionType.R540P.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[ResolutionType.R540X720.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[ResolutionType.R576X1024.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[ResolutionType.R720P.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[ResolutionType.R720X960.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[ResolutionType.R1080P.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    private d() {
        this.c = true;
        this.d = true;
        this.h = 2;
        this.a = new com.ycloud.api.config.e();
        this.b = new AtomicBoolean(false);
    }

    public static synchronized d d() {
        monitor-enter(d.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (w != null) goto L7;
        w = new d();     // Catch: Throwable -> L10
    L7:
        d r1 = w;     // Catch: Throwable -> L10
        monitor-exit(d.class);
        return r1;
    }

    public int a() {
        return this.h;
    }

    public float[] b() {
        return this.u;
    }

    public float[] c() {
        return this.v;
    }

    public h e() {
        return this.a;
    }

    public String f() {
        return this.m;
    }

    public String g() {
        return this.k;
    }

    public String h() {
        return this.l;
    }

    public String i() {
        return this.j;
    }

    public String j() {
        return this.p;
    }

    public String k() {
        return this.o;
    }

    public String l() {
        return this.n;
    }

    public String[] m() {
        return this.s;
    }

    public String[] n() {
        return this.r;
    }

    public String[] o() {
        return this.q;
    }

    public String[] p() {
        return this.i;
    }

    public void q(ResolutionType r3) {
        this.b.set(true);
        switch(a.a[r3.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        h r4 = new com.ycloud.api.config.a();
    L12:
        this.a = r4;
        return;
    L6:
        r4 = new g();
        goto L12
    L7:
        r4 = new com.ycloud.api.config.f();
        goto L12
    L8:
        r4 = new com.ycloud.api.config.e();
        goto L12
    L9:
        r4 = new com.ycloud.api.config.d();
        goto L12
    L10:
        r4 = new com.ycloud.api.config.c();
        goto L12
    L11:
        r4 = new com.ycloud.api.config.b();
        goto L12
    }

    public boolean r() {
        return this.t;
    }

    public boolean s() {
        return this.g;
    }

    public boolean t() {
        return this.f;
    }

    public boolean u() {
        return this.e;
    }

    public boolean v() {
        return this.c;
    }

    public boolean w() {
        return this.d;
    }

    public void x(boolean r1) {
        this.g = r1;
    }

    public void y(boolean r1) {
        this.d = r1;
    }

    public void z(String[] r1) {
        this.s = r1;
    }
}
