package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class dl implements ef<dl, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f353a = null;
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
    private static final em s = null;
    private static final em t = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f354a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f355a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f356a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dx f357a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f358a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f359a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f360a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f361a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f362a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f363b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public short f364b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f365c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f366d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f367e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f368f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f369g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f370h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f371i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f372j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f373k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f374l;

    static {
        f353a = new eu("XmPushActionAckMessage");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 10, 5);
        f = new em("", (byte) 11, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 12, 8);
        i = new em("", (byte) 11, 9);
        j = new em("", (byte) 11, 10);
        k = new em("", (byte) 2, 11);
        l = new em("", (byte) 11, 12);
        m = new em("", (byte) 11, 13);
        n = new em("", (byte) 11, 14);
        o = new em("", (byte) 6, 15);
        p = new em("", (byte) 6, 16);
        q = new em("", (byte) 11, 20);
        r = new em("", (byte) 11, 21);
        s = new em("", (byte) 8, 22);
        t = new em("", (byte) 13, 23);
    }

    public dl() {
        this.f359a = new BitSet(5);
        this.f362a = false;
    }

    public int a(dl r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m477a()).compareTo(Boolean.valueOf(r5.m477a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m477a() == false) goto L14;
        int r1 = eg.a(this.f358a, r5.f358a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r5.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r3 = eg.a(this.f356a, r5.f356a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f363b, r5.f363b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f365c, r5.f365c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f355a, r5.f355a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f366d, r5.f366d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f367e, r5.f367e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f357a, r5.f357a);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f368f, r5.f368f);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f369g, r5.f369g);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f362a, r5.f362a);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r5.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f370h, r5.f370h);
        if (r24 == 0) goto L102;
        return r24;
    L102:
        int r25 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(r5.m()));
        if (r25 == 0) goto L106;
        return r25;
    L106:
        if (m() == false) goto L110;
        int r26 = eg.a(this.f371i, r5.f371i);
        if (r26 == 0) goto L110;
        return r26;
    L110:
        int r27 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(r5.n()));
        if (r27 == 0) goto L114;
        return r27;
    L114:
        if (n() == false) goto L118;
        int r28 = eg.a(this.f372j, r5.f372j);
        if (r28 == 0) goto L118;
        return r28;
    L118:
        int r29 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(r5.o()));
        if (r29 == 0) goto L122;
        return r29;
    L122:
        if (o() == false) goto L126;
        int r30 = eg.a(this.f361a, r5.f361a);
        if (r30 == 0) goto L126;
        return r30;
    L126:
        int r31 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(r5.p()));
        if (r31 == 0) goto L130;
        return r31;
    L130:
        if (p() == false) goto L134;
        int r32 = eg.a(this.f364b, r5.f364b);
        if (r32 == 0) goto L134;
        return r32;
    L134:
        int r33 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(r5.q()));
        if (r33 == 0) goto L138;
        return r33;
    L138:
        if (q() == false) goto L142;
        int r34 = eg.a(this.f373k, r5.f373k);
        if (r34 == 0) goto L142;
        return r34;
    L142:
        int r35 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(r5.r()));
        if (r35 == 0) goto L146;
        return r35;
    L146:
        if (r() == false) goto L150;
        int r36 = eg.a(this.f374l, r5.f374l);
        if (r36 == 0) goto L150;
        return r36;
    L150:
        int r37 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(r5.s()));
        if (r37 == 0) goto L154;
        return r37;
    L154:
        if (s() == false) goto L158;
        int r38 = eg.a(this.f354a, r5.f354a);
        if (r38 == 0) goto L158;
        return r38;
    L158:
        int r39 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(r5.t()));
        if (r39 == 0) goto L162;
        return r39;
    L162:
        if (t() == false) goto L166;
        int r40 = eg.a(this.f360a, r5.f360a);
        if (r40 == 0) goto L168;
        return r40;
    L168:
        return 0;
    L166:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public dl a(long r1) {
        this.f355a = r1;
        a(true);
        return this;
    }

    public dl a(String r1) {
        this.f363b = r1;
        return this;
    }

    public dl a(short r1) {
        this.f361a = r1;
        c(true);
        return this;
    }

    public void a() {
        if (this.f363b == null) goto L10;
        if (this.f365c == null) goto L8;
        return;
    L8:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L10:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r8) {
        r8.mo571a();
    L3:
        em r0 = r8.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L59;
            case 2: goto L57;
            case 3: goto L55;
            case 4: goto L53;
            case 5: goto L51;
            case 6: goto L48;
            case 7: goto L46;
            case 8: goto L44;
            case 9: goto L42;
            case 10: goto L40;
            case 11: goto L38;
            case 12: goto L36;
            case 13: goto L34;
            case 14: goto L32;
            case 15: goto L30;
            case 16: goto L28;
            case 17: goto L13;
            case 18: goto L13;
            case 19: goto L13;
            case 20: goto L26;
            case 21: goto L24;
            case 22: goto L22;
            case 23: goto L15;
            default: goto L13;
        };
    L13:
        es.a(r8, r1);
    L61:
        r8.g();
        goto L3
    L24:
        if (r1 != 11) goto L13;
        this.f374l = r8.mo572a();
        goto L61
    L26:
        if (r1 != 11) goto L13;
        this.f373k = r8.mo572a();
        goto L61
    L28:
        if (r1 != 6) goto L13;
        this.f364b = r8.mo574a();
        d(true);
        goto L61
    L30:
        if (r1 != 6) goto L13;
        this.f361a = r8.mo574a();
        c(true);
        goto L61
    L32:
        if (r1 != 11) goto L13;
        this.f372j = r8.mo572a();
        goto L61
    L34:
        if (r1 != 11) goto L13;
        this.f371i = r8.mo572a();
        goto L61
    L36:
        if (r1 != 11) goto L13;
        this.f370h = r8.mo572a();
        goto L61
    L38:
        if (r1 != 2) goto L13;
        this.f362a = r8.mo577a();
        b(true);
        goto L61
    L40:
        if (r1 != 11) goto L13;
        this.f369g = r8.mo572a();
        goto L61
    L42:
        if (r1 != 11) goto L13;
        this.f368f = r8.mo572a();
        goto L61
    L44:
        if (r1 != 12) goto L13;
        dx r2 = new dx();
        this.f357a = r2;
        r2.a(r8);
        goto L61
    L46:
        if (r1 != 11) goto L13;
        this.f367e = r8.mo572a();
        goto L61
    L48:
        if (r1 != 11) goto L13;
        this.f366d = r8.mo572a();
        goto L61
    L53:
        if (r1 != 11) goto L13;
        this.f365c = r8.mo572a();
        goto L61
    L55:
        if (r1 != 11) goto L13;
        this.f363b = r8.mo572a();
        goto L61
    L57:
        if (r1 != 12) goto L13;
        dk r3 = new dk();
        this.f356a = r3;
        r3.a(r8);
        goto L61
    L59:
        if (r1 != 11) goto L13;
        this.f358a = r8.mo572a();
        goto L61
    L15:
        if (r1 != 13) goto L13;
        eo r4 = r8.mo569a();
        this.f360a = new HashMap(r4.f597a * 2);
        int r5 = 0;
    L18:
        if (r5 >= r4.f597a) goto L20;
        this.f360a.put(r8.mo572a(), r8.mo572a());
        r5 = r5 + 1;
        goto L18
    L20:
        r8.h();
        goto L61
    L22:
        if (r1 != 8) goto L13;
        this.f354a = r8.mo565a();
        e(true);
        goto L61
    L51:
        if (r1 != 10) goto L13;
        this.f355a = r8.mo566a();
        a(true);
        goto L61
    L5:
        r8.f();
        if (e() == false) goto L10;
        a();
        return;
    L10:
        throw new eq("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f359a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m477a() {
        if (this.f358a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m478a(dl r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m477a();
        boolean r2 = r7.m477a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = b();
        boolean r4 = r7.b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = c();
        boolean r6 = r7.c();
        if (r5 == true) goto L26;
        if (r6 == true) goto L26;
    L32:
        boolean r8 = d();
        boolean r9 = r7.d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L42:
        if (this.f355a == r7.f355a) goto L44;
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
    L161:
        boolean r36 = s();
        boolean r37 = r7.s();
        if (r36 == true) goto L164;
        if (r37 == true) goto L164;
    L170:
        boolean r38 = t();
        boolean r39 = r7.t();
        if (r38 == true) goto L173;
        if (r39 == true) goto L173;
        return true;
    L173:
        if (r38 == false) goto L181;
        if (r39 == false) goto L181;
        if (this.f360a.equals(r7.f360a) == true) goto L182;
        return false;
    L182:
        return true;
    L181:
        return false;
    L164:
        if (r36 == false) goto L181;
        if (r37 == false) goto L181;
        if (this.f354a == r7.f354a) goto L170;
        return false;
    L155:
        if (r34 == false) goto L181;
        if (r35 == false) goto L181;
        if (this.f374l.equals(r7.f374l) == true) goto L161;
        return false;
    L146:
        if (r32 == false) goto L181;
        if (r33 == false) goto L181;
        if (this.f373k.equals(r7.f373k) == true) goto L152;
        return false;
    L137:
        if (r30 == false) goto L181;
        if (r31 == false) goto L181;
        if (this.f364b == r7.f364b) goto L143;
        return false;
    L128:
        if (r28 == false) goto L181;
        if (r29 == false) goto L181;
        if (this.f361a == r7.f361a) goto L134;
        return false;
    L119:
        if (r26 == false) goto L181;
        if (r27 == false) goto L181;
        if (this.f372j.equals(r7.f372j) == true) goto L125;
        return false;
    L110:
        if (r24 == false) goto L181;
        if (r25 == false) goto L181;
        if (this.f371i.equals(r7.f371i) == true) goto L116;
        return false;
    L101:
        if (r22 == false) goto L181;
        if (r23 == false) goto L181;
        if (this.f370h.equals(r7.f370h) == true) goto L107;
        return false;
    L92:
        if (r20 == false) goto L181;
        if (r21 == false) goto L181;
        if (this.f362a == r7.f362a) goto L98;
        return false;
    L83:
        if (r18 == false) goto L181;
        if (r19 == false) goto L181;
        if (this.f369g.equals(r7.f369g) == true) goto L89;
        return false;
    L74:
        if (r16 == false) goto L181;
        if (r17 == false) goto L181;
        if (this.f368f.equals(r7.f368f) == true) goto L80;
        return false;
    L65:
        if (r14 == false) goto L181;
        if (r15 == false) goto L181;
        if (this.f357a.m535a(r7.f357a) == true) goto L71;
        return false;
    L56:
        if (r12 == false) goto L181;
        if (r13 == false) goto L181;
        if (this.f367e.equals(r7.f367e) == true) goto L62;
        return false;
    L47:
        if (r10 == false) goto L181;
        if (r11 == false) goto L181;
        if (this.f366d.equals(r7.f366d) == true) goto L53;
        return false;
    L35:
        if (r8 == false) goto L181;
        if (r9 == false) goto L181;
        if (this.f365c.equals(r7.f365c) == true) goto L42;
        return false;
    L26:
        if (r5 == false) goto L181;
        if (r6 == false) goto L181;
        if (this.f363b.equals(r7.f363b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L181;
        if (r4 == false) goto L181;
        if (this.f356a.m476a(r7.f356a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L181;
        if (r2 == false) goto L181;
        if (this.f358a.equals(r7.f358a) == true) goto L14;
        return false;
    }

    public dl b(String r1) {
        this.f365c = r1;
        return this;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        a();
        r4.a(f353a);
        if (this.f358a == null) goto L8;
        if (m477a() == false) goto L8;
        r4.a(a);
        r4.a(this.f358a);
        r4.b();
    L8:
        if (this.f356a == null) goto L13;
        if (b() == false) goto L13;
        r4.a(b);
        this.f356a.b(r4);
        r4.b();
    L13:
        if (this.f363b == null) goto L16;
        r4.a(c);
        r4.a(this.f363b);
        r4.b();
    L16:
        if (this.f365c == null) goto L18;
        r4.a(d);
        r4.a(this.f365c);
        r4.b();
    L18:
        r4.a(e);
        r4.a(this.f355a);
        r4.b();
        if (this.f366d == null) goto L24;
        if (f() == false) goto L24;
        r4.a(f);
        r4.a(this.f366d);
        r4.b();
    L24:
        if (this.f367e == null) goto L29;
        if (g() == false) goto L29;
        r4.a(g);
        r4.a(this.f367e);
        r4.b();
    L29:
        if (this.f357a == null) goto L34;
        if (h() == false) goto L34;
        r4.a(h);
        this.f357a.b(r4);
        r4.b();
    L34:
        if (this.f368f == null) goto L39;
        if (i() == false) goto L39;
        r4.a(i);
        r4.a(this.f368f);
        r4.b();
    L39:
        if (this.f369g == null) goto L44;
        if (j() == false) goto L44;
        r4.a(j);
        r4.a(this.f369g);
        r4.b();
    L44:
        if (k() == false) goto L47;
        r4.a(k);
        r4.a(this.f362a);
        r4.b();
    L47:
        if (this.f370h == null) goto L52;
        if (l() == false) goto L52;
        r4.a(l);
        r4.a(this.f370h);
        r4.b();
    L52:
        if (this.f371i == null) goto L57;
        if (m() == false) goto L57;
        r4.a(m);
        r4.a(this.f371i);
        r4.b();
    L57:
        if (this.f372j == null) goto L62;
        if (n() == false) goto L62;
        r4.a(n);
        r4.a(this.f372j);
        r4.b();
    L62:
        if (o() == false) goto L65;
        r4.a(o);
        r4.a(this.f361a);
        r4.b();
    L65:
        if (p() == false) goto L68;
        r4.a(p);
        r4.a(this.f364b);
        r4.b();
    L68:
        if (this.f373k == null) goto L73;
        if (q() == false) goto L73;
        r4.a(q);
        r4.a(this.f373k);
        r4.b();
    L73:
        if (this.f374l == null) goto L78;
        if (r() == false) goto L78;
        r4.a(r);
        r4.a(this.f374l);
        r4.b();
    L78:
        if (s() == false) goto L81;
        r4.a(s);
        r4.mo576a(this.f354a);
        r4.b();
    L81:
        if (this.f360a != null) goto L83;
    L89:
        r4.c();
        r4.mo575a();
        return;
    L83:
        if (t() == false) goto L89;
        r4.a(t);
        r4.a(new eo((byte) 11, (byte) 11, this.f360a.size()));
        Iterator<Map.Entry<String, String>> r0 = this.f360a.entrySet().iterator();
    L86:
        if (r0.hasNext() == false) goto L88;
        Map.Entry<String, String> r1 = r0.next();
        r4.a(r1.getKey());
        r4.a(r1.getValue());
        goto L86
    L88:
        r4.d();
        r4.b();
        goto L89
    }

    public void b(boolean r3) {
        this.f359a.set(1, r3);
    }

    public boolean b() {
        if (this.f356a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public dl c(String r1) {
        this.f366d = r1;
        return this;
    }

    public void c(boolean r3) {
        this.f359a.set(2, r3);
    }

    public boolean c() {
        if (this.f363b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dl) r1);
    }

    public dl d(String r1) {
        this.f367e = r1;
        return this;
    }

    public void d(boolean r3) {
        this.f359a.set(3, r3);
    }

    public boolean d() {
        if (this.f365c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void e(boolean r3) {
        this.f359a.set(4, r3);
    }

    public boolean e() {
        return this.f359a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dl) == true) goto L8;
        return false;
    L8:
        return m478a((dl) r3);
    }

    public boolean f() {
        if (this.f366d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f367e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f357a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f368f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (this.f369g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        return this.f359a.get(1);
    }

    public boolean l() {
        if (this.f370h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        if (this.f371i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean n() {
        if (this.f372j == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean o() {
        return this.f359a.get(2);
    }

    public boolean p() {
        return this.f359a.get(3);
    }

    public boolean q() {
        if (this.f373k == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean r() {
        if (this.f374l == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean s() {
        return this.f359a.get(4);
    }

    public boolean t() {
        if (this.f360a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionAckMessage(");
        boolean r2 = false;
        if (m477a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f358a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f356a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f363b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f365c;
        if (r6 != null) goto L28;
        r0.append("null");
    L29:
        r0.append(", ");
        r0.append("messageTs:");
        r0.append(this.f355a);
        if (f() == false) goto L36;
        r0.append(", ");
        r0.append("topic:");
        String r7 = this.f366d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (g() == false) goto L42;
        r0.append(", ");
        r0.append("aliasName:");
        String r8 = this.f367e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L42
    L40:
        r0.append(r8);
    L42:
        if (h() == false) goto L48;
        r0.append(", ");
        r0.append("request:");
        dx r9 = this.f357a;
        if (r9 != null) goto L46;
        r0.append("null");
        goto L48
    L46:
        r0.append(r9);
    L48:
        if (i() == false) goto L54;
        r0.append(", ");
        r0.append("packageName:");
        String r10 = this.f368f;
        if (r10 != null) goto L52;
        r0.append("null");
        goto L54
    L52:
        r0.append(r10);
    L54:
        if (j() == false) goto L60;
        r0.append(", ");
        r0.append("category:");
        String r11 = this.f369g;
        if (r11 != null) goto L58;
        r0.append("null");
        goto L60
    L58:
        r0.append(r11);
    L60:
        if (k() == false) goto L63;
        r0.append(", ");
        r0.append("isOnline:");
        r0.append(this.f362a);
    L63:
        if (l() == false) goto L69;
        r0.append(", ");
        r0.append("regId:");
        String r12 = this.f370h;
        if (r12 != null) goto L67;
        r0.append("null");
        goto L69
    L67:
        r0.append(r12);
    L69:
        if (m() == false) goto L75;
        r0.append(", ");
        r0.append("callbackUrl:");
        String r13 = this.f371i;
        if (r13 != null) goto L73;
        r0.append("null");
        goto L75
    L73:
        r0.append(r13);
    L75:
        if (n() == false) goto L81;
        r0.append(", ");
        r0.append("userAccount:");
        String r14 = this.f372j;
        if (r14 != null) goto L79;
        r0.append("null");
        goto L81
    L79:
        r0.append(r14);
    L81:
        if (o() == false) goto L84;
        r0.append(", ");
        r0.append("deviceStatus:");
        r0.append(this.f361a);
    L84:
        if (p() == false) goto L87;
        r0.append(", ");
        r0.append("geoMsgStatus:");
        r0.append(this.f364b);
    L87:
        if (q() == false) goto L93;
        r0.append(", ");
        r0.append("imeiMd5:");
        String r15 = this.f373k;
        if (r15 != null) goto L91;
        r0.append("null");
        goto L93
    L91:
        r0.append(r15);
    L93:
        if (r() == false) goto L99;
        r0.append(", ");
        r0.append("deviceId:");
        String r16 = this.f374l;
        if (r16 != null) goto L97;
        r0.append("null");
        goto L99
    L97:
        r0.append(r16);
    L99:
        if (s() == false) goto L102;
        r0.append(", ");
        r0.append("passThrough:");
        r0.append(this.f354a);
    L102:
        if (t() == false) goto L107;
        r0.append(", ");
        r0.append("extra:");
        Map<String, String> r17 = this.f360a;
        if (r17 != null) goto L106;
        r0.append("null");
        goto L107
    L106:
        r0.append(r17);
    L107:
        r0.append(")");
        return r0.toString();
    L28:
        r0.append(r6);
        goto L29
    L24:
        r0.append(r5);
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
