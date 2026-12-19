package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dv implements ef<dv, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f477a = null;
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
    public int f478a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f479a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f480a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f481a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f482a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f483b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f484b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f485b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f486c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f487c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f488d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f489e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f490f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f491g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f492h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f493i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f494j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f495k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f496l;

    static {
        f477a = new eu("XmPushActionRegistrationResult");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 10, 6);
        f = new em("", (byte) 11, 7);
        g = new em("", (byte) 11, 8);
        h = new em("", (byte) 11, 9);
        i = new em("", (byte) 11, 10);
        j = new em("", (byte) 10, 11);
        k = new em("", (byte) 11, 12);
        l = new em("", (byte) 11, 13);
        m = new em("", (byte) 10, 14);
        n = new em("", (byte) 11, 15);
        o = new em("", (byte) 8, 16);
        p = new em("", (byte) 11, 17);
        q = new em("", (byte) 8, 18);
        r = new em("", (byte) 11, 19);
    }

    public dv() {
        this.f482a = new BitSet(5);
    }

    public int a(dv r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m526a()).compareTo(Boolean.valueOf(r5.m526a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m526a() == false) goto L14;
        int r1 = eg.a(this.f481a, r5.f481a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m528b()).compareTo(Boolean.valueOf(r5.m528b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m528b() == false) goto L22;
        int r3 = eg.a(this.f480a, r5.f480a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m529c()).compareTo(Boolean.valueOf(r5.m529c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m529c() == false) goto L30;
        int r6 = eg.a(this.f485b, r5.f485b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f487c, r5.f487c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f479a, r5.f479a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f488d, r5.f488d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f489e, r5.f489e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f490f, r5.f490f);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f491g, r5.f491g);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f484b, r5.f484b);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f492h, r5.f492h);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r5.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f493i, r5.f493i);
        if (r24 == 0) goto L102;
        return r24;
    L102:
        int r25 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(r5.m()));
        if (r25 == 0) goto L106;
        return r25;
    L106:
        if (m() == false) goto L110;
        int r26 = eg.a(this.f486c, r5.f486c);
        if (r26 == 0) goto L110;
        return r26;
    L110:
        int r27 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(r5.n()));
        if (r27 == 0) goto L114;
        return r27;
    L114:
        if (n() == false) goto L118;
        int r28 = eg.a(this.f494j, r5.f494j);
        if (r28 == 0) goto L118;
        return r28;
    L118:
        int r29 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(r5.o()));
        if (r29 == 0) goto L122;
        return r29;
    L122:
        if (o() == false) goto L126;
        int r30 = eg.a(this.f478a, r5.f478a);
        if (r30 == 0) goto L126;
        return r30;
    L126:
        int r31 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(r5.p()));
        if (r31 == 0) goto L130;
        return r31;
    L130:
        if (p() == false) goto L134;
        int r32 = eg.a(this.f495k, r5.f495k);
        if (r32 == 0) goto L134;
        return r32;
    L134:
        int r33 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(r5.q()));
        if (r33 == 0) goto L138;
        return r33;
    L138:
        if (q() == false) goto L142;
        int r34 = eg.a(this.f483b, r5.f483b);
        if (r34 == 0) goto L142;
        return r34;
    L142:
        int r35 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(r5.r()));
        if (r35 == 0) goto L146;
        return r35;
    L146:
        if (r() == false) goto L150;
        int r36 = eg.a(this.f496l, r5.f496l);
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
        return this.f479a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m524a() {
        return this.f485b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m525a() {
        if (this.f485b == null) goto L10;
        if (this.f487c == null) goto L8;
        return;
    L8:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L10:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r7) {
        r7.mo571a();
    L3:
        em r0 = r7.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L49;
            case 2: goto L47;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L13;
            case 6: goto L40;
            case 7: goto L38;
            case 8: goto L36;
            case 9: goto L34;
            case 10: goto L32;
            case 11: goto L30;
            case 12: goto L28;
            case 13: goto L26;
            case 14: goto L24;
            case 15: goto L22;
            case 16: goto L20;
            case 17: goto L18;
            case 18: goto L16;
            case 19: goto L14;
            default: goto L13;
        };
    L13:
        es.a(r7, r1);
    L51:
        r7.g();
        goto L3
    L14:
        if (r1 != 11) goto L13;
        this.f496l = r7.mo572a();
        goto L51
    L16:
        if (r1 != 8) goto L13;
        this.f483b = r7.mo565a();
        e(true);
        goto L51
    L18:
        if (r1 != 11) goto L13;
        this.f495k = r7.mo572a();
        goto L51
    L20:
        if (r1 != 8) goto L13;
        this.f478a = r7.mo565a();
        d(true);
        goto L51
    L22:
        if (r1 != 11) goto L13;
        this.f494j = r7.mo572a();
        goto L51
    L24:
        if (r1 != 10) goto L13;
        this.f486c = r7.mo566a();
        c(true);
        goto L51
    L26:
        if (r1 != 11) goto L13;
        this.f493i = r7.mo572a();
        goto L51
    L28:
        if (r1 != 11) goto L13;
        this.f492h = r7.mo572a();
        goto L51
    L30:
        if (r1 != 10) goto L13;
        this.f484b = r7.mo566a();
        b(true);
        goto L51
    L32:
        if (r1 != 11) goto L13;
        this.f491g = r7.mo572a();
        goto L51
    L34:
        if (r1 != 11) goto L13;
        this.f490f = r7.mo572a();
        goto L51
    L36:
        if (r1 != 11) goto L13;
        this.f489e = r7.mo572a();
        goto L51
    L38:
        if (r1 != 11) goto L13;
        this.f488d = r7.mo572a();
        goto L51
    L40:
        if (r1 != 10) goto L13;
        this.f479a = r7.mo566a();
        a(true);
        goto L51
    L42:
        if (r1 != 11) goto L13;
        this.f487c = r7.mo572a();
        goto L51
    L44:
        if (r1 != 11) goto L13;
        this.f485b = r7.mo572a();
        goto L51
    L49:
        if (r1 != 11) goto L13;
        this.f481a = r7.mo572a();
        goto L51
    L47:
        if (r1 != 12) goto L13;
        dk r2 = new dk();
        this.f480a = r2;
        r2.a(r7);
        goto L51
    L5:
        r7.f();
        if (e() == false) goto L10;
        m525a();
        return;
    L10:
        throw new eq("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f482a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m526a() {
        if (this.f481a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m527a(dv r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m526a();
        boolean r2 = r7.m526a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m528b();
        boolean r4 = r7.m528b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m529c();
        boolean r6 = r7.m529c();
        if (r5 == true) goto L26;
        if (r6 == true) goto L26;
    L32:
        boolean r8 = d();
        boolean r9 = r7.d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L42:
        if (this.f479a == r7.f479a) goto L44;
        return false;
    L44:
        boolean r10 = f();
        boolean r11 = r7.f();
        if (r10 == true) goto L47;
        if (r11 == true) goto L47;
    L53:
        boolean r12 = g();
        boolean r13 = r7.g();
        if (r12 == true) goto L56;
        if (r13 == true) goto L56;
    L62:
        boolean r14 = h();
        boolean r15 = r7.h();
        if (r14 == true) goto L65;
        if (r15 == true) goto L65;
    L71:
        boolean r16 = i();
        boolean r17 = r7.i();
        if (r16 == true) goto L74;
        if (r17 == true) goto L74;
    L80:
        boolean r18 = j();
        boolean r19 = r7.j();
        if (r18 == true) goto L83;
        if (r19 == true) goto L83;
    L89:
        boolean r20 = k();
        boolean r21 = r7.k();
        if (r20 == true) goto L92;
        if (r21 == true) goto L92;
    L98:
        boolean r22 = l();
        boolean r23 = r7.l();
        if (r22 == true) goto L101;
        if (r23 == true) goto L101;
    L107:
        boolean r24 = m();
        boolean r25 = r7.m();
        if (r24 == true) goto L110;
        if (r25 == true) goto L110;
    L116:
        boolean r26 = n();
        boolean r27 = r7.n();
        if (r26 == true) goto L119;
        if (r27 == true) goto L119;
    L125:
        boolean r28 = o();
        boolean r29 = r7.o();
        if (r28 == true) goto L128;
        if (r29 == true) goto L128;
    L134:
        boolean r30 = p();
        boolean r31 = r7.p();
        if (r30 == true) goto L137;
        if (r31 == true) goto L137;
    L143:
        boolean r32 = q();
        boolean r33 = r7.q();
        if (r32 == true) goto L146;
        if (r33 == true) goto L146;
    L152:
        boolean r34 = r();
        boolean r35 = r7.r();
        if (r34 == true) goto L155;
        if (r35 == true) goto L155;
        return true;
    L155:
        if (r34 == false) goto L163;
        if (r35 == false) goto L163;
        if (this.f496l.equals(r7.f496l) == true) goto L164;
        return false;
    L164:
        return true;
    L163:
        return false;
    L146:
        if (r32 == false) goto L163;
        if (r33 == false) goto L163;
        if (this.f483b == r7.f483b) goto L152;
        return false;
    L137:
        if (r30 == false) goto L163;
        if (r31 == false) goto L163;
        if (this.f495k.equals(r7.f495k) == true) goto L143;
        return false;
    L128:
        if (r28 == false) goto L163;
        if (r29 == false) goto L163;
        if (this.f478a == r7.f478a) goto L134;
        return false;
    L119:
        if (r26 == false) goto L163;
        if (r27 == false) goto L163;
        if (this.f494j.equals(r7.f494j) == true) goto L125;
        return false;
    L110:
        if (r24 == false) goto L163;
        if (r25 == false) goto L163;
        if (this.f486c == r7.f486c) goto L116;
        return false;
    L101:
        if (r22 == false) goto L163;
        if (r23 == false) goto L163;
        if (this.f493i.equals(r7.f493i) == true) goto L107;
        return false;
    L92:
        if (r20 == false) goto L163;
        if (r21 == false) goto L163;
        if (this.f492h.equals(r7.f492h) == true) goto L98;
        return false;
    L83:
        if (r18 == false) goto L163;
        if (r19 == false) goto L163;
        if (this.f484b == r7.f484b) goto L89;
        return false;
    L74:
        if (r16 == false) goto L163;
        if (r17 == false) goto L163;
        if (this.f491g.equals(r7.f491g) == true) goto L80;
        return false;
    L65:
        if (r14 == false) goto L163;
        if (r15 == false) goto L163;
        if (this.f490f.equals(r7.f490f) == true) goto L71;
        return false;
    L56:
        if (r12 == false) goto L163;
        if (r13 == false) goto L163;
        if (this.f489e.equals(r7.f489e) == true) goto L62;
        return false;
    L47:
        if (r10 == false) goto L163;
        if (r11 == false) goto L163;
        if (this.f488d.equals(r7.f488d) == true) goto L53;
        return false;
    L35:
        if (r8 == false) goto L163;
        if (r9 == false) goto L163;
        if (this.f487c.equals(r7.f487c) == true) goto L42;
        return false;
    L26:
        if (r5 == false) goto L163;
        if (r6 == false) goto L163;
        if (this.f485b.equals(r7.f485b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L163;
        if (r4 == false) goto L163;
        if (this.f480a.m476a(r7.f480a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L163;
        if (r2 == false) goto L163;
        if (this.f481a.equals(r7.f481a) == true) goto L14;
        return false;
    }

    public String b() {
        return this.f490f;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        m525a();
        r3.a(f477a);
        if (this.f481a == null) goto L8;
        if (m526a() == false) goto L8;
        r3.a(a);
        r3.a(this.f481a);
        r3.b();
    L8:
        if (this.f480a == null) goto L13;
        if (m528b() == false) goto L13;
        r3.a(b);
        this.f480a.b(r3);
        r3.b();
    L13:
        if (this.f485b == null) goto L16;
        r3.a(c);
        r3.a(this.f485b);
        r3.b();
    L16:
        if (this.f487c == null) goto L18;
        r3.a(d);
        r3.a(this.f487c);
        r3.b();
    L18:
        r3.a(e);
        r3.a(this.f479a);
        r3.b();
        if (this.f488d == null) goto L24;
        if (f() == false) goto L24;
        r3.a(f);
        r3.a(this.f488d);
        r3.b();
    L24:
        if (this.f489e == null) goto L29;
        if (g() == false) goto L29;
        r3.a(g);
        r3.a(this.f489e);
        r3.b();
    L29:
        if (this.f490f == null) goto L34;
        if (h() == false) goto L34;
        r3.a(h);
        r3.a(this.f490f);
        r3.b();
    L34:
        if (this.f491g == null) goto L39;
        if (i() == false) goto L39;
        r3.a(i);
        r3.a(this.f491g);
        r3.b();
    L39:
        if (j() == false) goto L42;
        r3.a(j);
        r3.a(this.f484b);
        r3.b();
    L42:
        if (this.f492h == null) goto L47;
        if (k() == false) goto L47;
        r3.a(k);
        r3.a(this.f492h);
        r3.b();
    L47:
        if (this.f493i == null) goto L52;
        if (l() == false) goto L52;
        r3.a(l);
        r3.a(this.f493i);
        r3.b();
    L52:
        if (m() == false) goto L55;
        r3.a(m);
        r3.a(this.f486c);
        r3.b();
    L55:
        if (this.f494j == null) goto L60;
        if (n() == false) goto L60;
        r3.a(n);
        r3.a(this.f494j);
        r3.b();
    L60:
        if (o() == false) goto L63;
        r3.a(o);
        r3.mo576a(this.f478a);
        r3.b();
    L63:
        if (this.f495k == null) goto L68;
        if (p() == false) goto L68;
        r3.a(p);
        r3.a(this.f495k);
        r3.b();
    L68:
        if (q() == false) goto L71;
        r3.a(q);
        r3.mo576a(this.f483b);
        r3.b();
    L71:
        if (this.f496l != null) goto L73;
    L75:
        r3.c();
        r3.mo575a();
        return;
    L73:
        if (r() == false) goto L75;
        r3.a(r);
        r3.a(this.f496l);
        r3.b();
        goto L75
    }

    public void b(boolean r3) {
        this.f482a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m528b() {
        if (this.f480a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String c() {
        return this.f491g;
    }

    public void c(boolean r3) {
        this.f482a.set(2, r3);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m529c() {
        if (this.f485b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dv) r1);
    }

    public void d(boolean r3) {
        this.f482a.set(3, r3);
    }

    public boolean d() {
        if (this.f487c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void e(boolean r3) {
        this.f482a.set(4, r3);
    }

    public boolean e() {
        return this.f482a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dv) == true) goto L8;
        return false;
    L8:
        return m527a((dv) r3);
    }

    public boolean f() {
        if (this.f488d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f489e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f490f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f491g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        return this.f482a.get(1);
    }

    public boolean k() {
        if (this.f492h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.f493i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        return this.f482a.get(2);
    }

    public boolean n() {
        if (this.f494j == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean o() {
        return this.f482a.get(3);
    }

    public boolean p() {
        if (this.f495k == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean q() {
        return this.f482a.get(4);
    }

    public boolean r() {
        if (this.f496l == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionRegistrationResult(");
        boolean r2 = false;
        if (m526a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f481a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (m528b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f480a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f485b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f487c;
        if (r6 != null) goto L28;
        r0.append("null");
    L29:
        r0.append(", ");
        r0.append("errorCode:");
        r0.append(this.f479a);
        if (f() == false) goto L36;
        r0.append(", ");
        r0.append("reason:");
        String r7 = this.f488d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (g() == false) goto L42;
        r0.append(", ");
        r0.append("regId:");
        String r8 = this.f489e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L42
    L40:
        r0.append(r8);
    L42:
        if (i() == false) goto L48;
        r0.append(", ");
        r0.append("packageName:");
        String r9 = this.f491g;
        if (r9 != null) goto L46;
        r0.append("null");
        goto L48
    L46:
        r0.append(r9);
    L48:
        if (j() == false) goto L51;
        r0.append(", ");
        r0.append("registeredAt:");
        r0.append(this.f484b);
    L51:
        if (k() == false) goto L57;
        r0.append(", ");
        r0.append("aliasName:");
        String r10 = this.f492h;
        if (r10 != null) goto L55;
        r0.append("null");
        goto L57
    L55:
        r0.append(r10);
    L57:
        if (l() == false) goto L63;
        r0.append(", ");
        r0.append("clientId:");
        String r11 = this.f493i;
        if (r11 != null) goto L61;
        r0.append("null");
        goto L63
    L61:
        r0.append(r11);
    L63:
        if (m() == false) goto L66;
        r0.append(", ");
        r0.append("costTime:");
        r0.append(this.f486c);
    L66:
        if (n() == false) goto L72;
        r0.append(", ");
        r0.append("appVersion:");
        String r12 = this.f494j;
        if (r12 != null) goto L70;
        r0.append("null");
        goto L72
    L70:
        r0.append(r12);
    L72:
        if (o() == false) goto L75;
        r0.append(", ");
        r0.append("pushSdkVersionCode:");
        r0.append(this.f478a);
    L75:
        if (p() == false) goto L81;
        r0.append(", ");
        r0.append("hybridPushEndpoint:");
        String r13 = this.f495k;
        if (r13 != null) goto L79;
        r0.append("null");
        goto L81
    L79:
        r0.append(r13);
    L81:
        if (q() == false) goto L84;
        r0.append(", ");
        r0.append("appVersionCode:");
        r0.append(this.f483b);
    L84:
        if (r() == false) goto L89;
        r0.append(", ");
        r0.append("region:");
        String r14 = this.f496l;
        if (r14 != null) goto L88;
        r0.append("null");
        goto L89
    L88:
        r0.append(r14);
    L89:
        r0.append(")");
        return r0.toString();
    L28:
        r0.append(r6);
        goto L29
    L24:
        r0.append(com.xiaomi.push.service.aw.a(r5));
        goto L25
    L17:
        r0.append(r4);
        goto L19
    L18:
        r2 = r3;
        goto L19
    L7:
        r0.append(r1);
        goto L8
    L9:
        r3 = true;
        goto L11
    }
}
