package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dh implements ef<dh, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f308a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;
    private static final em h = null;
    private static final em i = null;
    private static final em j = null;
    private static final em k = null;
    private static final em l = null;
    private static final em m = null;
    private static final em n = null;
    private static final em o = null;
    private static final em p = null;
    private static final em q = null;
    private static final em r = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f309a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public di f310a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f311a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f312a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f313a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f314a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f315b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f316b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f317c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f318c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f319d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f320e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f321f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f322g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f323h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f324i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f325j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f326k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f327l;

    static {
        f308a = new eu("PushMessage");
        a = new em("", (byte) 12, 1);
        b = new em("", (byte) 11, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 10, 5);
        f = new em("", (byte) 10, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 11, 8);
        i = new em("", (byte) 11, 9);
        j = new em("", (byte) 11, 10);
        k = new em("", (byte) 11, 11);
        l = new em("", (byte) 12, 12);
        m = new em("", (byte) 11, 13);
        n = new em("", (byte) 2, 14);
        o = new em("", (byte) 11, 15);
        p = new em("", (byte) 10, 16);
        q = new em("", (byte) 11, 20);
        r = new em("", (byte) 11, 21);
    }

    public dh() {
        this.f313a = new BitSet(4);
        this.f314a = false;
    }

    public int a(dh r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m458a()).compareTo(Boolean.valueOf(r5.m458a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m458a() == false) goto L14;
        int r1 = eg.a(this.f311a, r5.f311a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m460b()).compareTo(Boolean.valueOf(r5.m460b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m460b() == false) goto L22;
        int r3 = eg.a(this.f312a, r5.f312a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m461c()).compareTo(Boolean.valueOf(r5.m461c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m461c() == false) goto L30;
        int r6 = eg.a(this.f316b, r5.f316b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f318c, r5.f318c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f309a, r5.f309a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f315b, r5.f315b);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f319d, r5.f319d);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f320e, r5.f320e);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f321f, r5.f321f);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f322g, r5.f322g);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f323h, r5.f323h);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r5.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f310a, r5.f310a);
        if (r24 == 0) goto L102;
        return r24;
    L102:
        int r25 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(r5.m()));
        if (r25 == 0) goto L106;
        return r25;
    L106:
        if (m() == false) goto L110;
        int r26 = eg.a(this.f324i, r5.f324i);
        if (r26 == 0) goto L110;
        return r26;
    L110:
        int r27 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(r5.n()));
        if (r27 == 0) goto L114;
        return r27;
    L114:
        if (n() == false) goto L118;
        int r28 = eg.a(this.f314a, r5.f314a);
        if (r28 == 0) goto L118;
        return r28;
    L118:
        int r29 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(r5.o()));
        if (r29 == 0) goto L122;
        return r29;
    L122:
        if (o() == false) goto L126;
        int r30 = eg.a(this.f325j, r5.f325j);
        if (r30 == 0) goto L126;
        return r30;
    L126:
        int r31 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(r5.p()));
        if (r31 == 0) goto L130;
        return r31;
    L130:
        if (p() == false) goto L134;
        int r32 = eg.a(this.f317c, r5.f317c);
        if (r32 == 0) goto L134;
        return r32;
    L134:
        int r33 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(r5.q()));
        if (r33 == 0) goto L138;
        return r33;
    L138:
        if (q() == false) goto L142;
        int r34 = eg.a(this.f326k, r5.f326k);
        if (r34 == 0) goto L142;
        return r34;
    L142:
        int r35 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(r5.r()));
        if (r35 == 0) goto L146;
        return r35;
    L146:
        if (r() == false) goto L150;
        int r36 = eg.a(this.f327l, r5.f327l);
        if (r36 == 0) goto L152;
        return r36;
    L152:
        return 0;
    L150:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public long a() {
        return this.f309a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m456a() {
        return this.f312a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m457a() {
        if (this.f312a == null) goto L14;
        if (this.f316b == null) goto L12;
        if (this.f318c == null) goto L10;
        return;
    L10:
        throw new eq("Required field 'payload' was not present! Struct: " + toString());
    L12:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L14:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r7) {
        r7.mo571a();
    L3:
        em r0 = r7.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        short r2 = r0.f595a;
        if (r2 != 20) goto L10;
        if (r1 == 11) goto L50;
    L13:
        es.a(r7, r1);
    L51:
        r7.g();
        goto L3
    L50:
        this.f326k = r7.mo572a();
        goto L51
    L10:
        if (r2 != 21) goto L12;
        if (r1 != 11) goto L13;
        this.f327l = r7.mo572a();
        goto L51
    L12:
        switch(r2) {
            case 1: goto L45;
            case 2: goto L43;
            case 3: goto L41;
            case 4: goto L39;
            case 5: goto L37;
            case 6: goto L35;
            case 7: goto L33;
            case 8: goto L31;
            case 9: goto L29;
            case 10: goto L27;
            case 11: goto L25;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            case 15: goto L16;
            case 16: goto L14;
            default: goto L13;
        };
    L14:
        if (r1 != 10) goto L13;
        this.f317c = r7.mo566a();
        d(true);
        goto L51
    L16:
        if (r1 != 11) goto L13;
        this.f325j = r7.mo572a();
        goto L51
    L21:
        if (r1 != 11) goto L13;
        this.f324i = r7.mo572a();
        goto L51
    L23:
        if (r1 != 12) goto L13;
        di r3 = new di();
        this.f310a = r3;
        r3.a(r7);
        goto L51
    L25:
        if (r1 != 11) goto L13;
        this.f323h = r7.mo572a();
        goto L51
    L27:
        if (r1 != 11) goto L13;
        this.f322g = r7.mo572a();
        goto L51
    L29:
        if (r1 != 11) goto L13;
        this.f321f = r7.mo572a();
        goto L51
    L31:
        if (r1 != 11) goto L13;
        this.f320e = r7.mo572a();
        goto L51
    L33:
        if (r1 != 11) goto L13;
        this.f319d = r7.mo572a();
        goto L51
    L35:
        if (r1 != 10) goto L13;
        this.f315b = r7.mo566a();
        b(true);
        goto L51
    L37:
        if (r1 != 10) goto L13;
        this.f309a = r7.mo566a();
        a(true);
        goto L51
    L39:
        if (r1 != 11) goto L13;
        this.f318c = r7.mo572a();
        goto L51
    L41:
        if (r1 != 11) goto L13;
        this.f316b = r7.mo572a();
        goto L51
    L43:
        if (r1 != 11) goto L13;
        this.f312a = r7.mo572a();
        goto L51
    L45:
        if (r1 != 12) goto L13;
        dk r4 = new dk();
        this.f311a = r4;
        r4.a(r7);
        goto L51
    L19:
        if (r1 != 2) goto L13;
        this.f314a = r7.mo577a();
        c(true);
        goto L51
    L5:
        r7.f();
        m457a();
    }

    public void a(boolean r3) {
        this.f313a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m458a() {
        if (this.f311a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m459a(dh r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m458a();
        boolean r2 = r7.m458a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m460b();
        boolean r4 = r7.m460b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m461c();
        boolean r6 = r7.m461c();
        if (r5 == true) goto L26;
        if (r6 == true) goto L26;
    L32:
        boolean r8 = d();
        boolean r9 = r7.d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L41:
        boolean r10 = e();
        boolean r11 = r7.e();
        if (r10 == true) goto L44;
        if (r11 == true) goto L44;
    L50:
        boolean r12 = f();
        boolean r13 = r7.f();
        if (r12 == true) goto L53;
        if (r13 == true) goto L53;
    L59:
        boolean r14 = g();
        boolean r15 = r7.g();
        if (r14 == true) goto L62;
        if (r15 == true) goto L62;
    L68:
        boolean r16 = h();
        boolean r17 = r7.h();
        if (r16 == true) goto L71;
        if (r17 == true) goto L71;
    L77:
        boolean r18 = i();
        boolean r19 = r7.i();
        if (r18 == true) goto L80;
        if (r19 == true) goto L80;
    L86:
        boolean r20 = j();
        boolean r21 = r7.j();
        if (r20 == true) goto L89;
        if (r21 == true) goto L89;
    L95:
        boolean r22 = k();
        boolean r23 = r7.k();
        if (r22 == true) goto L98;
        if (r23 == true) goto L98;
    L104:
        boolean r24 = l();
        boolean r25 = r7.l();
        if (r24 == true) goto L107;
        if (r25 == true) goto L107;
    L113:
        boolean r26 = m();
        boolean r27 = r7.m();
        if (r26 == true) goto L116;
        if (r27 == true) goto L116;
    L122:
        boolean r28 = n();
        boolean r29 = r7.n();
        if (r28 == true) goto L125;
        if (r29 == true) goto L125;
    L131:
        boolean r30 = o();
        boolean r31 = r7.o();
        if (r30 == true) goto L134;
        if (r31 == true) goto L134;
    L140:
        boolean r32 = p();
        boolean r33 = r7.p();
        if (r32 == true) goto L143;
        if (r33 == true) goto L143;
    L149:
        boolean r34 = q();
        boolean r35 = r7.q();
        if (r34 == true) goto L152;
        if (r35 == true) goto L152;
    L158:
        boolean r36 = r();
        boolean r37 = r7.r();
        if (r36 == true) goto L161;
        if (r37 == true) goto L161;
        return true;
    L161:
        if (r36 == false) goto L169;
        if (r37 == false) goto L169;
        if (this.f327l.equals(r7.f327l) == true) goto L170;
        return false;
    L170:
        return true;
    L169:
        return false;
    L152:
        if (r34 == false) goto L169;
        if (r35 == false) goto L169;
        if (this.f326k.equals(r7.f326k) == true) goto L158;
        return false;
    L143:
        if (r32 == false) goto L169;
        if (r33 == false) goto L169;
        if (this.f317c == r7.f317c) goto L149;
        return false;
    L134:
        if (r30 == false) goto L169;
        if (r31 == false) goto L169;
        if (this.f325j.equals(r7.f325j) == true) goto L140;
        return false;
    L125:
        if (r28 == false) goto L169;
        if (r29 == false) goto L169;
        if (this.f314a == r7.f314a) goto L131;
        return false;
    L116:
        if (r26 == false) goto L169;
        if (r27 == false) goto L169;
        if (this.f324i.equals(r7.f324i) == true) goto L122;
        return false;
    L107:
        if (r24 == false) goto L169;
        if (r25 == false) goto L169;
        if (this.f310a.m468a(r7.f310a) == true) goto L113;
        return false;
    L98:
        if (r22 == false) goto L169;
        if (r23 == false) goto L169;
        if (this.f323h.equals(r7.f323h) == true) goto L104;
        return false;
    L89:
        if (r20 == false) goto L169;
        if (r21 == false) goto L169;
        if (this.f322g.equals(r7.f322g) == true) goto L95;
        return false;
    L80:
        if (r18 == false) goto L169;
        if (r19 == false) goto L169;
        if (this.f321f.equals(r7.f321f) == true) goto L86;
        return false;
    L71:
        if (r16 == false) goto L169;
        if (r17 == false) goto L169;
        if (this.f320e.equals(r7.f320e) == true) goto L77;
        return false;
    L62:
        if (r14 == false) goto L169;
        if (r15 == false) goto L169;
        if (this.f319d.equals(r7.f319d) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L169;
        if (r13 == false) goto L169;
        if (this.f315b == r7.f315b) goto L59;
        return false;
    L44:
        if (r10 == false) goto L169;
        if (r11 == false) goto L169;
        if (this.f309a == r7.f309a) goto L50;
        return false;
    L35:
        if (r8 == false) goto L169;
        if (r9 == false) goto L169;
        if (this.f318c.equals(r7.f318c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L169;
        if (r6 == false) goto L169;
        if (this.f316b.equals(r7.f316b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L169;
        if (r4 == false) goto L169;
        if (this.f312a.equals(r7.f312a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L169;
        if (r2 == false) goto L169;
        if (this.f311a.m476a(r7.f311a) == true) goto L14;
        return false;
    }

    public String b() {
        return this.f316b;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        m457a();
        r3.a(f308a);
        if (this.f311a == null) goto L8;
        if (m458a() == false) goto L8;
        r3.a(a);
        this.f311a.b(r3);
        r3.b();
    L8:
        if (this.f312a == null) goto L11;
        r3.a(b);
        r3.a(this.f312a);
        r3.b();
    L11:
        if (this.f316b == null) goto L14;
        r3.a(c);
        r3.a(this.f316b);
        r3.b();
    L14:
        if (this.f318c == null) goto L17;
        r3.a(d);
        r3.a(this.f318c);
        r3.b();
    L17:
        if (e() == false) goto L20;
        r3.a(e);
        r3.a(this.f309a);
        r3.b();
    L20:
        if (f() == false) goto L23;
        r3.a(f);
        r3.a(this.f315b);
        r3.b();
    L23:
        if (this.f319d == null) goto L28;
        if (g() == false) goto L28;
        r3.a(g);
        r3.a(this.f319d);
        r3.b();
    L28:
        if (this.f320e == null) goto L33;
        if (h() == false) goto L33;
        r3.a(h);
        r3.a(this.f320e);
        r3.b();
    L33:
        if (this.f321f == null) goto L38;
        if (i() == false) goto L38;
        r3.a(i);
        r3.a(this.f321f);
        r3.b();
    L38:
        if (this.f322g == null) goto L43;
        if (j() == false) goto L43;
        r3.a(j);
        r3.a(this.f322g);
        r3.b();
    L43:
        if (this.f323h == null) goto L48;
        if (k() == false) goto L48;
        r3.a(k);
        r3.a(this.f323h);
        r3.b();
    L48:
        if (this.f310a == null) goto L53;
        if (l() == false) goto L53;
        r3.a(l);
        this.f310a.b(r3);
        r3.b();
    L53:
        if (this.f324i == null) goto L58;
        if (m() == false) goto L58;
        r3.a(m);
        r3.a(this.f324i);
        r3.b();
    L58:
        if (n() == false) goto L61;
        r3.a(n);
        r3.a(this.f314a);
        r3.b();
    L61:
        if (this.f325j == null) goto L66;
        if (o() == false) goto L66;
        r3.a(o);
        r3.a(this.f325j);
        r3.b();
    L66:
        if (p() == false) goto L69;
        r3.a(p);
        r3.a(this.f317c);
        r3.b();
    L69:
        if (this.f326k == null) goto L74;
        if (q() == false) goto L74;
        r3.a(q);
        r3.a(this.f326k);
        r3.b();
    L74:
        if (this.f327l != null) goto L76;
    L78:
        r3.c();
        r3.mo575a();
        return;
    L76:
        if (r() == false) goto L78;
        r3.a(r);
        r3.a(this.f327l);
        r3.b();
        goto L78
    }

    public void b(boolean r3) {
        this.f313a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m460b() {
        if (this.f312a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String c() {
        return this.f318c;
    }

    public void c(boolean r3) {
        this.f313a.set(2, r3);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m461c() {
        if (this.f316b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dh) r1);
    }

    public void d(boolean r3) {
        this.f313a.set(3, r3);
    }

    public boolean d() {
        if (this.f318c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.f313a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dh) == true) goto L8;
        return false;
    L8:
        return m459a((dh) r3);
    }

    public boolean f() {
        return this.f313a.get(1);
    }

    public boolean g() {
        if (this.f319d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f320e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f321f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (this.f322g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        if (this.f323h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.f310a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        if (this.f324i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean n() {
        return this.f313a.get(2);
    }

    public boolean o() {
        if (this.f325j == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean p() {
        return this.f313a.get(3);
    }

    public boolean q() {
        if (this.f326k == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean r() {
        if (this.f327l == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("PushMessage(");
        if (m458a() == false) goto L9;
        r0.append("to:");
        dk r1 = this.f311a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r2 = false;
    L11:
        if (r2 == true) goto L13;
        r0.append(", ");
    L13:
        r0.append("id:");
        String r3 = this.f312a;
        if (r3 != null) goto L16;
        r0.append("null");
    L17:
        r0.append(", ");
        r0.append("appId:");
        String r4 = this.f316b;
        if (r4 != null) goto L20;
        r0.append("null");
    L21:
        r0.append(", ");
        r0.append("payload:");
        String r5 = this.f318c;
        if (r5 != null) goto L24;
        r0.append("null");
    L26:
        if (e() == false) goto L29;
        r0.append(", ");
        r0.append("createAt:");
        r0.append(this.f309a);
    L29:
        if (f() == false) goto L32;
        r0.append(", ");
        r0.append("ttl:");
        r0.append(this.f315b);
    L32:
        if (g() == false) goto L38;
        r0.append(", ");
        r0.append("collapseKey:");
        String r6 = this.f319d;
        if (r6 != null) goto L36;
        r0.append("null");
        goto L38
    L36:
        r0.append(r6);
    L38:
        if (h() == false) goto L44;
        r0.append(", ");
        r0.append("packageName:");
        String r7 = this.f320e;
        if (r7 != null) goto L42;
        r0.append("null");
        goto L44
    L42:
        r0.append(r7);
    L44:
        if (i() == false) goto L50;
        r0.append(", ");
        r0.append("regId:");
        String r8 = this.f321f;
        if (r8 != null) goto L48;
        r0.append("null");
        goto L50
    L48:
        r0.append(r8);
    L50:
        if (j() == false) goto L56;
        r0.append(", ");
        r0.append("category:");
        String r9 = this.f322g;
        if (r9 != null) goto L54;
        r0.append("null");
        goto L56
    L54:
        r0.append(r9);
    L56:
        if (k() == false) goto L62;
        r0.append(", ");
        r0.append("topic:");
        String r10 = this.f323h;
        if (r10 != null) goto L60;
        r0.append("null");
        goto L62
    L60:
        r0.append(r10);
    L62:
        if (l() == false) goto L68;
        r0.append(", ");
        r0.append("metaInfo:");
        di r11 = this.f310a;
        if (r11 != null) goto L66;
        r0.append("null");
        goto L68
    L66:
        r0.append(r11);
    L68:
        if (m() == false) goto L74;
        r0.append(", ");
        r0.append("aliasName:");
        String r12 = this.f324i;
        if (r12 != null) goto L72;
        r0.append("null");
        goto L74
    L72:
        r0.append(r12);
    L74:
        if (n() == false) goto L77;
        r0.append(", ");
        r0.append("isOnline:");
        r0.append(this.f314a);
    L77:
        if (o() == false) goto L83;
        r0.append(", ");
        r0.append("userAccount:");
        String r13 = this.f325j;
        if (r13 != null) goto L81;
        r0.append("null");
        goto L83
    L81:
        r0.append(r13);
    L83:
        if (p() == false) goto L86;
        r0.append(", ");
        r0.append("miid:");
        r0.append(this.f317c);
    L86:
        if (q() == false) goto L92;
        r0.append(", ");
        r0.append("imeiMd5:");
        String r14 = this.f326k;
        if (r14 != null) goto L90;
        r0.append("null");
        goto L92
    L90:
        r0.append(r14);
    L92:
        if (r() == false) goto L97;
        r0.append(", ");
        r0.append("deviceId:");
        String r15 = this.f327l;
        if (r15 != null) goto L96;
        r0.append("null");
        goto L97
    L96:
        r0.append(r15);
    L97:
        r0.append(")");
        return r0.toString();
    L24:
        r0.append(r5);
        goto L26
    L20:
        r0.append(r4);
        goto L21
    L16:
        r0.append(r3);
        goto L17
    L7:
        r0.append(r1);
        goto L8
    L9:
        r2 = true;
        goto L11
    }
}
