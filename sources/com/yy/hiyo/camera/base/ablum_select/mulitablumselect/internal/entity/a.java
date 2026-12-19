package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity;

import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public Set<MimeType> a;
    public boolean b;
    public boolean c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public List<com.yy.hiyo.camera.base.ablum_select.mulitablumselect.filter.a> i;
    public boolean j;
    public int k;
    public int l;
    public float m;
    public com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public boolean s;

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1195a {
    }

    private static final class b {
        private static final a a = null;

        static {
            a = new a(null);
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    private a() {
        this.e = true;
        this.f = 9;
        this.k = 4;
        this.n = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.impl.a();
    }

    /* synthetic */ a(C1195a r1) {
        this();
    }

    public static a a() {
        a r0 = b();
        r0.e();
        return r0;
    }

    public static a b() {
        return b.a();
    }

    private void e() {
        this.a = null;
        this.b = true;
        this.c = false;
        this.d = 0;
        this.e = true;
        this.f = 1;
        this.g = 0;
        this.h = 0;
        this.i = null;
        this.j = false;
        this.k = 3;
        this.l = 0;
        this.m = 0.5f;
        this.n = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.impl.a();
        this.o = true;
        this.p = false;
        this.q = false;
        this.r = Integer.MAX_VALUE;
        this.s = false;
    }

    public boolean c() {
        if (this.c == true) goto L5;
    L7:
        return false;
    L5:
        if (MimeType.ofImage().containsAll(this.a) == false) goto L7;
        return true;
    }

    public boolean d() {
        if (this.c == true) goto L5;
    L7:
        return false;
    L5:
        if (MimeType.ofVideo().containsAll(this.a) == false) goto L7;
        return true;
    }

    public boolean f() {
        if (this.e == false) goto L5;
    L11:
        return false;
    L5:
        if (this.f != 1) goto L7;
        return true;
    L7:
        if (this.g != 1) goto L11;
        if (this.h != 1) goto L11;
        return true;
    }
}
