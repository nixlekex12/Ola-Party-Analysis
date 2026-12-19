package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class du implements ef<du, Object>, Serializable, Cloneable {
    private static final em A = null;
    private static final em B = null;
    private static final em C = null;
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f446a = null;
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
    private static final em u = null;
    private static final em v = null;
    private static final em w = null;
    private static final em x = null;
    private static final em y = null;
    private static final em z = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f447a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f448a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dj f449a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f450a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f451a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f452a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f453a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f454a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f455b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f456b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f457b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f458b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f459c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f460c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f461c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f462d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f463e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f464f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f465g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f466h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f467i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f468j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f469k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f470l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public String f471m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public String f472n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public String f473o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public String f474p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public String f475q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public String f476r;

    static {
        f446a = new eu("XmPushActionRegistration");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 11, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 11, 8);
        i = new em("", (byte) 11, 9);
        j = new em("", (byte) 11, 10);
        k = new em("", (byte) 11, 11);
        l = new em("", (byte) 11, 12);
        m = new em("", (byte) 8, 13);
        n = new em("", (byte) 8, 14);
        o = new em("", (byte) 11, 15);
        p = new em("", (byte) 11, 16);
        q = new em("", (byte) 11, 17);
        r = new em("", (byte) 11, 18);
        s = new em("", (byte) 8, 19);
        t = new em("", (byte) 8, 20);
        u = new em("", (byte) 2, 21);
        v = new em("", (byte) 10, 22);
        w = new em("", (byte) 10, 23);
        x = new em("", (byte) 11, 24);
        y = new em("", (byte) 11, 25);
        z = new em("", (byte) 2, 26);
        A = new em("", (byte) 13, 100);
        B = new em("", (byte) 2, 101);
        C = new em("", (byte) 11, 102);
    }

    public du() {
        this.f452a = new BitSet(8);
        this.f454a = true;
        this.f461c = false;
        this.f458b = false;
    }

    public boolean A() {
        if (this.f453a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean B() {
        return this.f452a.get(7);
    }

    public boolean C() {
        if (this.f476r == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int a(du r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m520a()).compareTo(Boolean.valueOf(r5.m520a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m520a() == false) goto L14;
        int r1 = eg.a(this.f451a, r5.f451a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m522b()).compareTo(Boolean.valueOf(r5.m522b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m522b() == false) goto L22;
        int r3 = eg.a(this.f450a, r5.f450a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m523c()).compareTo(Boolean.valueOf(r5.m523c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m523c() == false) goto L30;
        int r6 = eg.a(this.f457b, r5.f457b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f460c, r5.f460c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f462d, r5.f462d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f463e, r5.f463e);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f464f, r5.f464f);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f465g, r5.f465g);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f466h, r5.f466h);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f467i, r5.f467i);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f468j, r5.f468j);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r5.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f469k, r5.f469k);
        if (r24 == 0) goto L102;
        return r24;
    L102:
        int r25 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(r5.m()));
        if (r25 == 0) goto L106;
        return r25;
    L106:
        if (m() == false) goto L110;
        int r26 = eg.a(this.f447a, r5.f447a);
        if (r26 == 0) goto L110;
        return r26;
    L110:
        int r27 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(r5.n()));
        if (r27 == 0) goto L114;
        return r27;
    L114:
        if (n() == false) goto L118;
        int r28 = eg.a(this.f455b, r5.f455b);
        if (r28 == 0) goto L118;
        return r28;
    L118:
        int r29 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(r5.o()));
        if (r29 == 0) goto L122;
        return r29;
    L122:
        if (o() == false) goto L126;
        int r30 = eg.a(this.f470l, r5.f470l);
        if (r30 == 0) goto L126;
        return r30;
    L126:
        int r31 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(r5.p()));
        if (r31 == 0) goto L130;
        return r31;
    L130:
        if (p() == false) goto L134;
        int r32 = eg.a(this.f471m, r5.f471m);
        if (r32 == 0) goto L134;
        return r32;
    L134:
        int r33 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(r5.q()));
        if (r33 == 0) goto L138;
        return r33;
    L138:
        if (q() == false) goto L142;
        int r34 = eg.a(this.f472n, r5.f472n);
        if (r34 == 0) goto L142;
        return r34;
    L142:
        int r35 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(r5.r()));
        if (r35 == 0) goto L146;
        return r35;
    L146:
        if (r() == false) goto L150;
        int r36 = eg.a(this.f473o, r5.f473o);
        if (r36 == 0) goto L150;
        return r36;
    L150:
        int r37 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(r5.s()));
        if (r37 == 0) goto L154;
        return r37;
    L154:
        if (s() == false) goto L158;
        int r38 = eg.a(this.f459c, r5.f459c);
        if (r38 == 0) goto L158;
        return r38;
    L158:
        int r39 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(r5.t()));
        if (r39 == 0) goto L162;
        return r39;
    L162:
        if (t() == false) goto L166;
        int r40 = eg.a(this.f449a, r5.f449a);
        if (r40 == 0) goto L166;
        return r40;
    L166:
        int r41 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(r5.u()));
        if (r41 == 0) goto L170;
        return r41;
    L170:
        if (u() == false) goto L174;
        int r42 = eg.a(this.f454a, r5.f454a);
        if (r42 == 0) goto L174;
        return r42;
    L174:
        int r43 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(r5.v()));
        if (r43 == 0) goto L178;
        return r43;
    L178:
        if (v() == false) goto L182;
        int r44 = eg.a(this.f448a, r5.f448a);
        if (r44 == 0) goto L182;
        return r44;
    L182:
        int r45 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(r5.w()));
        if (r45 == 0) goto L186;
        return r45;
    L186:
        if (w() == false) goto L190;
        int r46 = eg.a(this.f456b, r5.f456b);
        if (r46 == 0) goto L190;
        return r46;
    L190:
        int r47 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(r5.x()));
        if (r47 == 0) goto L194;
        return r47;
    L194:
        if (x() == false) goto L198;
        int r48 = eg.a(this.f474p, r5.f474p);
        if (r48 == 0) goto L198;
        return r48;
    L198:
        int r49 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(r5.y()));
        if (r49 == 0) goto L202;
        return r49;
    L202:
        if (y() == false) goto L206;
        int r50 = eg.a(this.f475q, r5.f475q);
        if (r50 == 0) goto L206;
        return r50;
    L206:
        int r51 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(r5.z()));
        if (r51 == 0) goto L210;
        return r51;
    L210:
        if (z() == false) goto L214;
        int r52 = eg.a(this.f458b, r5.f458b);
        if (r52 == 0) goto L214;
        return r52;
    L214:
        int r53 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(r5.A()));
        if (r53 == 0) goto L218;
        return r53;
    L218:
        if (A() == false) goto L222;
        int r54 = eg.a(this.f453a, r5.f453a);
        if (r54 == 0) goto L222;
        return r54;
    L222:
        int r55 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(r5.B()));
        if (r55 == 0) goto L226;
        return r55;
    L226:
        if (B() == false) goto L230;
        int r56 = eg.a(this.f461c, r5.f461c);
        if (r56 == 0) goto L230;
        return r56;
    L230:
        int r57 = Boolean.valueOf(C()).compareTo(Boolean.valueOf(r5.C()));
        if (r57 == 0) goto L234;
        return r57;
    L234:
        if (C() == false) goto L238;
        int r58 = eg.a(this.f476r, r5.f476r);
        if (r58 == 0) goto L240;
        return r58;
    L240:
        return 0;
    L238:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public du a(int r1) {
        this.f447a = r1;
        a(true);
        return this;
    }

    public du a(dj r1) {
        this.f449a = r1;
        return this;
    }

    public du a(String r1) {
        this.f457b = r1;
        return this;
    }

    public String a() {
        return this.f457b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m519a() {
        if (this.f457b == null) goto L14;
        if (this.f460c == null) goto L12;
        if (this.f464f == null) goto L10;
        return;
    L10:
        throw new eq("Required field 'token' was not present! Struct: " + toString());
    L12:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L14:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r8) {
        r8.mo571a();
    L3:
        em r0 = r8.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        short r2 = r0.f595a;
        switch(r2) {
            case 1: goto L73;
            case 2: goto L71;
            case 3: goto L68;
            case 4: goto L66;
            case 5: goto L64;
            case 6: goto L62;
            case 7: goto L60;
            case 8: goto L58;
            case 9: goto L56;
            case 10: goto L54;
            case 11: goto L52;
            case 12: goto L50;
            case 13: goto L48;
            case 14: goto L46;
            case 15: goto L44;
            case 16: goto L42;
            case 17: goto L40;
            case 18: goto L38;
            case 19: goto L36;
            case 20: goto L34;
            case 21: goto L32;
            case 22: goto L30;
            case 23: goto L28;
            case 24: goto L26;
            case 25: goto L24;
            case 26: goto L22;
            default: goto L9;
        };
    L9:
        switch(r2) {
            case 100: goto L16;
            case 101: goto L13;
            case 102: goto L11;
            default: goto L10;
        };
    L10:
        es.a(r8, r1);
    L75:
        r8.g();
        goto L3
    L11:
        if (r1 != 11) goto L10;
        this.f476r = r8.mo572a();
        goto L75
    L13:
        if (r1 != 2) goto L10;
        this.f461c = r8.mo577a();
        h(true);
        goto L75
    L16:
        if (r1 != 13) goto L10;
        eo r3 = r8.mo569a();
        this.f453a = new HashMap(r3.f597a * 2);
        int r4 = 0;
    L19:
        if (r4 >= r3.f597a) goto L21;
        String r5 = r8.mo572a();
        String r6 = r8.mo572a();
        this.f453a.put(r5, r6);
        r4 = r4 + 1;
        goto L19
    L21:
        r8.h();
        goto L75
    L22:
        if (r1 != 2) goto L10;
        this.f458b = r8.mo577a();
        g(true);
        goto L75
    L24:
        if (r1 != 11) goto L10;
        this.f475q = r8.mo572a();
        goto L75
    L26:
        if (r1 != 11) goto L10;
        this.f474p = r8.mo572a();
        goto L75
    L28:
        if (r1 != 10) goto L10;
        this.f456b = r8.mo566a();
        f(true);
        goto L75
    L30:
        if (r1 != 10) goto L10;
        this.f448a = r8.mo566a();
        e(true);
        goto L75
    L32:
        if (r1 != 2) goto L10;
        this.f454a = r8.mo577a();
        d(true);
        goto L75
    L34:
        if (r1 != 8) goto L10;
        this.f449a = dj.a(r8.mo565a());
        goto L75
    L36:
        if (r1 != 8) goto L10;
        this.f459c = r8.mo565a();
        c(true);
        goto L75
    L38:
        if (r1 != 11) goto L10;
        this.f473o = r8.mo572a();
        goto L75
    L40:
        if (r1 != 11) goto L10;
        this.f472n = r8.mo572a();
        goto L75
    L42:
        if (r1 != 11) goto L10;
        this.f471m = r8.mo572a();
        goto L75
    L44:
        if (r1 != 11) goto L10;
        this.f470l = r8.mo572a();
        goto L75
    L46:
        if (r1 != 8) goto L10;
        this.f455b = r8.mo565a();
        b(true);
        goto L75
    L48:
        if (r1 != 8) goto L10;
        this.f447a = r8.mo565a();
        a(true);
        goto L75
    L50:
        if (r1 != 11) goto L10;
        this.f469k = r8.mo572a();
        goto L75
    L52:
        if (r1 != 11) goto L10;
        this.f468j = r8.mo572a();
        goto L75
    L54:
        if (r1 != 11) goto L10;
        this.f467i = r8.mo572a();
        goto L75
    L56:
        if (r1 != 11) goto L10;
        this.f466h = r8.mo572a();
        goto L75
    L58:
        if (r1 != 11) goto L10;
        this.f465g = r8.mo572a();
        goto L75
    L60:
        if (r1 != 11) goto L10;
        this.f464f = r8.mo572a();
        goto L75
    L62:
        if (r1 != 11) goto L10;
        this.f463e = r8.mo572a();
        goto L75
    L64:
        if (r1 != 11) goto L10;
        this.f462d = r8.mo572a();
        goto L75
    L66:
        if (r1 != 11) goto L10;
        this.f460c = r8.mo572a();
        goto L75
    L68:
        if (r1 != 11) goto L10;
        this.f457b = r8.mo572a();
        goto L75
    L73:
        if (r1 != 11) goto L10;
        this.f451a = r8.mo572a();
        goto L75
    L71:
        if (r1 != 12) goto L10;
        dk r7 = new dk();
        this.f450a = r7;
        r7.a(r8);
        goto L75
    L5:
        r8.f();
        m519a();
    }

    public void a(boolean r3) {
        this.f452a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m520a() {
        if (this.f451a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m521a(du r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m520a();
        boolean r2 = r7.m520a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m522b();
        boolean r4 = r7.m522b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m523c();
        boolean r6 = r7.m523c();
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
    L167:
        boolean r38 = s();
        boolean r39 = r7.s();
        if (r38 == true) goto L170;
        if (r39 == true) goto L170;
    L176:
        boolean r40 = t();
        boolean r41 = r7.t();
        if (r40 == true) goto L179;
        if (r41 == true) goto L179;
    L185:
        boolean r42 = u();
        boolean r43 = r7.u();
        if (r42 == true) goto L188;
        if (r43 == true) goto L188;
    L194:
        boolean r44 = v();
        boolean r45 = r7.v();
        if (r44 == true) goto L197;
        if (r45 == true) goto L197;
    L203:
        boolean r46 = w();
        boolean r47 = r7.w();
        if (r46 == true) goto L206;
        if (r47 == true) goto L206;
    L212:
        boolean r48 = x();
        boolean r49 = r7.x();
        if (r48 == true) goto L215;
        if (r49 == true) goto L215;
    L221:
        boolean r50 = y();
        boolean r51 = r7.y();
        if (r50 == true) goto L224;
        if (r51 == true) goto L224;
    L230:
        boolean r52 = z();
        boolean r53 = r7.z();
        if (r52 == true) goto L233;
        if (r53 == true) goto L233;
    L239:
        boolean r54 = A();
        boolean r55 = r7.A();
        if (r54 == true) goto L242;
        if (r55 == true) goto L242;
    L248:
        boolean r56 = B();
        boolean r57 = r7.B();
        if (r56 == true) goto L251;
        if (r57 == true) goto L251;
    L257:
        boolean r58 = C();
        boolean r59 = r7.C();
        if (r58 == true) goto L260;
        if (r59 == true) goto L260;
        return true;
    L260:
        if (r58 == false) goto L268;
        if (r59 == false) goto L268;
        if (this.f476r.equals(r7.f476r) == true) goto L269;
        return false;
    L269:
        return true;
    L268:
        return false;
    L251:
        if (r56 == false) goto L268;
        if (r57 == false) goto L268;
        if (this.f461c == r7.f461c) goto L257;
        return false;
    L242:
        if (r54 == false) goto L268;
        if (r55 == false) goto L268;
        if (this.f453a.equals(r7.f453a) == true) goto L248;
        return false;
    L233:
        if (r52 == false) goto L268;
        if (r53 == false) goto L268;
        if (this.f458b == r7.f458b) goto L239;
        return false;
    L224:
        if (r50 == false) goto L268;
        if (r51 == false) goto L268;
        if (this.f475q.equals(r7.f475q) == true) goto L230;
        return false;
    L215:
        if (r48 == false) goto L268;
        if (r49 == false) goto L268;
        if (this.f474p.equals(r7.f474p) == true) goto L221;
        return false;
    L206:
        if (r46 == false) goto L268;
        if (r47 == false) goto L268;
        if (this.f456b == r7.f456b) goto L212;
        return false;
    L197:
        if (r44 == false) goto L268;
        if (r45 == false) goto L268;
        if (this.f448a == r7.f448a) goto L203;
        return false;
    L188:
        if (r42 == false) goto L268;
        if (r43 == false) goto L268;
        if (this.f454a == r7.f454a) goto L194;
        return false;
    L179:
        if (r40 == false) goto L268;
        if (r41 == false) goto L268;
        if (this.f449a.equals(r7.f449a) == true) goto L185;
        return false;
    L170:
        if (r38 == false) goto L268;
        if (r39 == false) goto L268;
        if (this.f459c == r7.f459c) goto L176;
        return false;
    L161:
        if (r36 == false) goto L268;
        if (r37 == false) goto L268;
        if (this.f473o.equals(r7.f473o) == true) goto L167;
        return false;
    L152:
        if (r34 == false) goto L268;
        if (r35 == false) goto L268;
        if (this.f472n.equals(r7.f472n) == true) goto L158;
        return false;
    L143:
        if (r32 == false) goto L268;
        if (r33 == false) goto L268;
        if (this.f471m.equals(r7.f471m) == true) goto L149;
        return false;
    L134:
        if (r30 == false) goto L268;
        if (r31 == false) goto L268;
        if (this.f470l.equals(r7.f470l) == true) goto L140;
        return false;
    L125:
        if (r28 == false) goto L268;
        if (r29 == false) goto L268;
        if (this.f455b == r7.f455b) goto L131;
        return false;
    L116:
        if (r26 == false) goto L268;
        if (r27 == false) goto L268;
        if (this.f447a == r7.f447a) goto L122;
        return false;
    L107:
        if (r24 == false) goto L268;
        if (r25 == false) goto L268;
        if (this.f469k.equals(r7.f469k) == true) goto L113;
        return false;
    L98:
        if (r22 == false) goto L268;
        if (r23 == false) goto L268;
        if (this.f468j.equals(r7.f468j) == true) goto L104;
        return false;
    L89:
        if (r20 == false) goto L268;
        if (r21 == false) goto L268;
        if (this.f467i.equals(r7.f467i) == true) goto L95;
        return false;
    L80:
        if (r18 == false) goto L268;
        if (r19 == false) goto L268;
        if (this.f466h.equals(r7.f466h) == true) goto L86;
        return false;
    L71:
        if (r16 == false) goto L268;
        if (r17 == false) goto L268;
        if (this.f465g.equals(r7.f465g) == true) goto L77;
        return false;
    L62:
        if (r14 == false) goto L268;
        if (r15 == false) goto L268;
        if (this.f464f.equals(r7.f464f) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L268;
        if (r13 == false) goto L268;
        if (this.f463e.equals(r7.f463e) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L268;
        if (r11 == false) goto L268;
        if (this.f462d.equals(r7.f462d) == true) goto L50;
        return false;
    L35:
        if (r8 == false) goto L268;
        if (r9 == false) goto L268;
        if (this.f460c.equals(r7.f460c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L268;
        if (r6 == false) goto L268;
        if (this.f457b.equals(r7.f457b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L268;
        if (r4 == false) goto L268;
        if (this.f450a.m476a(r7.f450a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L268;
        if (r2 == false) goto L268;
        if (this.f451a.equals(r7.f451a) == true) goto L14;
        return false;
    }

    public du b(int r1) {
        this.f455b = r1;
        b(true);
        return this;
    }

    public du b(String r1) {
        this.f460c = r1;
        return this;
    }

    public String b() {
        return this.f460c;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m519a();
        r4.a(f446a);
        if (this.f451a == null) goto L8;
        if (m520a() == false) goto L8;
        r4.a(a);
        r4.a(this.f451a);
        r4.b();
    L8:
        if (this.f450a == null) goto L13;
        if (m522b() == false) goto L13;
        r4.a(b);
        this.f450a.b(r4);
        r4.b();
    L13:
        if (this.f457b == null) goto L16;
        r4.a(c);
        r4.a(this.f457b);
        r4.b();
    L16:
        if (this.f460c == null) goto L19;
        r4.a(d);
        r4.a(this.f460c);
        r4.b();
    L19:
        if (this.f462d == null) goto L24;
        if (e() == false) goto L24;
        r4.a(e);
        r4.a(this.f462d);
        r4.b();
    L24:
        if (this.f463e == null) goto L29;
        if (f() == false) goto L29;
        r4.a(f);
        r4.a(this.f463e);
        r4.b();
    L29:
        if (this.f464f == null) goto L32;
        r4.a(g);
        r4.a(this.f464f);
        r4.b();
    L32:
        if (this.f465g == null) goto L37;
        if (h() == false) goto L37;
        r4.a(h);
        r4.a(this.f465g);
        r4.b();
    L37:
        if (this.f466h == null) goto L42;
        if (i() == false) goto L42;
        r4.a(i);
        r4.a(this.f466h);
        r4.b();
    L42:
        if (this.f467i == null) goto L47;
        if (j() == false) goto L47;
        r4.a(j);
        r4.a(this.f467i);
        r4.b();
    L47:
        if (this.f468j == null) goto L52;
        if (k() == false) goto L52;
        r4.a(k);
        r4.a(this.f468j);
        r4.b();
    L52:
        if (this.f469k == null) goto L57;
        if (l() == false) goto L57;
        r4.a(l);
        r4.a(this.f469k);
        r4.b();
    L57:
        if (m() == false) goto L60;
        r4.a(m);
        r4.mo576a(this.f447a);
        r4.b();
    L60:
        if (n() == false) goto L63;
        r4.a(n);
        r4.mo576a(this.f455b);
        r4.b();
    L63:
        if (this.f470l == null) goto L68;
        if (o() == false) goto L68;
        r4.a(o);
        r4.a(this.f470l);
        r4.b();
    L68:
        if (this.f471m == null) goto L73;
        if (p() == false) goto L73;
        r4.a(p);
        r4.a(this.f471m);
        r4.b();
    L73:
        if (this.f472n == null) goto L78;
        if (q() == false) goto L78;
        r4.a(q);
        r4.a(this.f472n);
        r4.b();
    L78:
        if (this.f473o == null) goto L83;
        if (r() == false) goto L83;
        r4.a(r);
        r4.a(this.f473o);
        r4.b();
    L83:
        if (s() == false) goto L86;
        r4.a(s);
        r4.mo576a(this.f459c);
        r4.b();
    L86:
        if (this.f449a == null) goto L91;
        if (t() == false) goto L91;
        r4.a(t);
        r4.mo576a(this.f449a.a());
        r4.b();
    L91:
        if (u() == false) goto L94;
        r4.a(u);
        r4.a(this.f454a);
        r4.b();
    L94:
        if (v() == false) goto L97;
        r4.a(v);
        r4.a(this.f448a);
        r4.b();
    L97:
        if (w() == false) goto L100;
        r4.a(w);
        r4.a(this.f456b);
        r4.b();
    L100:
        if (this.f474p == null) goto L105;
        if (x() == false) goto L105;
        r4.a(x);
        r4.a(this.f474p);
        r4.b();
    L105:
        if (this.f475q == null) goto L110;
        if (y() == false) goto L110;
        r4.a(y);
        r4.a(this.f475q);
        r4.b();
    L110:
        if (z() == false) goto L113;
        r4.a(z);
        r4.a(this.f458b);
        r4.b();
    L113:
        if (this.f453a == null) goto L122;
        if (A() == false) goto L122;
        r4.a(A);
        r4.a(new eo((byte) 11, (byte) 11, this.f453a.size()));
        Iterator<Map.Entry<String, String>> r0 = this.f453a.entrySet().iterator();
    L118:
        if (r0.hasNext() == false) goto L120;
        Map.Entry<String, String> r1 = r0.next();
        r4.a(r1.getKey());
        r4.a(r1.getValue());
        goto L118
    L120:
        r4.d();
        r4.b();
    L122:
        if (B() == false) goto L125;
        r4.a(B);
        r4.a(this.f461c);
        r4.b();
    L125:
        if (this.f476r != null) goto L127;
    L129:
        r4.c();
        r4.mo575a();
        return;
    L127:
        if (C() == false) goto L129;
        r4.a(C);
        r4.a(this.f476r);
        r4.b();
        goto L129
    }

    public void b(boolean r3) {
        this.f452a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m522b() {
        if (this.f450a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public du c(int r1) {
        this.f459c = r1;
        c(true);
        return this;
    }

    public du c(String r1) {
        this.f462d = r1;
        return this;
    }

    public String c() {
        return this.f464f;
    }

    public void c(boolean r3) {
        this.f452a.set(2, r3);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m523c() {
        if (this.f457b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((du) r1);
    }

    public du d(String r1) {
        this.f463e = r1;
        return this;
    }

    public void d(boolean r3) {
        this.f452a.set(3, r3);
    }

    public boolean d() {
        if (this.f460c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public du e(String r1) {
        this.f464f = r1;
        return this;
    }

    public void e(boolean r3) {
        this.f452a.set(4, r3);
    }

    public boolean e() {
        if (this.f462d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof du) == true) goto L8;
        return false;
    L8:
        return m521a((du) r3);
    }

    public du f(String r1) {
        this.f465g = r1;
        return this;
    }

    public void f(boolean r3) {
        this.f452a.set(5, r3);
    }

    public boolean f() {
        if (this.f463e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public du g(String r1) {
        this.f466h = r1;
        return this;
    }

    public void g(boolean r3) {
        this.f452a.set(6, r3);
    }

    public boolean g() {
        if (this.f464f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public du h(String r1) {
        this.f469k = r1;
        return this;
    }

    public void h(boolean r3) {
        this.f452a.set(7, r3);
    }

    public boolean h() {
        if (this.f465g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f466h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (this.f467i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        if (this.f468j == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.f469k == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        return this.f452a.get(0);
    }

    public boolean n() {
        return this.f452a.get(1);
    }

    public boolean o() {
        if (this.f470l == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean p() {
        if (this.f471m == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean q() {
        if (this.f472n == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean r() {
        if (this.f473o == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean s() {
        return this.f452a.get(2);
    }

    public boolean t() {
        if (this.f449a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionRegistration(");
        boolean r2 = false;
        if (m520a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f451a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (m522b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f450a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f457b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f460c;
        if (r6 != null) goto L28;
        r0.append("null");
    L30:
        if (e() == false) goto L36;
        r0.append(", ");
        r0.append("appVersion:");
        String r7 = this.f462d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (f() == false) goto L41;
        r0.append(", ");
        r0.append("packageName:");
        String r8 = this.f463e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L41
    L40:
        r0.append(r8);
    L41:
        r0.append(", ");
        r0.append("token:");
        String r9 = this.f464f;
        if (r9 != null) goto L44;
        r0.append("null");
    L46:
        if (h() == false) goto L52;
        r0.append(", ");
        r0.append("deviceId:");
        String r10 = this.f465g;
        if (r10 != null) goto L50;
        r0.append("null");
        goto L52
    L50:
        r0.append(r10);
    L52:
        if (i() == false) goto L58;
        r0.append(", ");
        r0.append("aliasName:");
        String r11 = this.f466h;
        if (r11 != null) goto L56;
        r0.append("null");
        goto L58
    L56:
        r0.append(r11);
    L58:
        if (j() == false) goto L64;
        r0.append(", ");
        r0.append("sdkVersion:");
        String r12 = this.f467i;
        if (r12 != null) goto L62;
        r0.append("null");
        goto L64
    L62:
        r0.append(r12);
    L64:
        if (k() == false) goto L70;
        r0.append(", ");
        r0.append("regId:");
        String r13 = this.f468j;
        if (r13 != null) goto L68;
        r0.append("null");
        goto L70
    L68:
        r0.append(r13);
    L70:
        if (l() == false) goto L76;
        r0.append(", ");
        r0.append("pushSdkVersionName:");
        String r14 = this.f469k;
        if (r14 != null) goto L74;
        r0.append("null");
        goto L76
    L74:
        r0.append(r14);
    L76:
        if (m() == false) goto L79;
        r0.append(", ");
        r0.append("pushSdkVersionCode:");
        r0.append(this.f447a);
    L79:
        if (n() == false) goto L82;
        r0.append(", ");
        r0.append("appVersionCode:");
        r0.append(this.f455b);
    L82:
        if (o() == false) goto L88;
        r0.append(", ");
        r0.append("androidId:");
        String r15 = this.f470l;
        if (r15 != null) goto L86;
        r0.append("null");
        goto L88
    L86:
        r0.append(r15);
    L88:
        if (p() == false) goto L94;
        r0.append(", ");
        r0.append("imei:");
        String r16 = this.f471m;
        if (r16 != null) goto L92;
        r0.append("null");
        goto L94
    L92:
        r0.append(r16);
    L94:
        if (q() == false) goto L100;
        r0.append(", ");
        r0.append("serial:");
        String r17 = this.f472n;
        if (r17 != null) goto L98;
        r0.append("null");
        goto L100
    L98:
        r0.append(r17);
    L100:
        if (r() == false) goto L106;
        r0.append(", ");
        r0.append("imeiMd5:");
        String r18 = this.f473o;
        if (r18 != null) goto L104;
        r0.append("null");
        goto L106
    L104:
        r0.append(r18);
    L106:
        if (s() == false) goto L109;
        r0.append(", ");
        r0.append("spaceId:");
        r0.append(this.f459c);
    L109:
        if (t() == false) goto L115;
        r0.append(", ");
        r0.append("reason:");
        dj r19 = this.f449a;
        if (r19 != null) goto L113;
        r0.append("null");
        goto L115
    L113:
        r0.append(r19);
    L115:
        if (u() == false) goto L118;
        r0.append(", ");
        r0.append("validateToken:");
        r0.append(this.f454a);
    L118:
        if (v() == false) goto L121;
        r0.append(", ");
        r0.append("miid:");
        r0.append(this.f448a);
    L121:
        if (w() == false) goto L124;
        r0.append(", ");
        r0.append("createdTs:");
        r0.append(this.f456b);
    L124:
        if (x() == false) goto L130;
        r0.append(", ");
        r0.append("subImei:");
        String r20 = this.f474p;
        if (r20 != null) goto L128;
        r0.append("null");
        goto L130
    L128:
        r0.append(r20);
    L130:
        if (y() == false) goto L136;
        r0.append(", ");
        r0.append("subImeiMd5:");
        String r21 = this.f475q;
        if (r21 != null) goto L134;
        r0.append("null");
        goto L136
    L134:
        r0.append(r21);
    L136:
        if (z() == false) goto L139;
        r0.append(", ");
        r0.append("isHybridFrame:");
        r0.append(this.f458b);
    L139:
        if (A() == false) goto L145;
        r0.append(", ");
        r0.append("connectionAttrs:");
        Map<String, String> r22 = this.f453a;
        if (r22 != null) goto L143;
        r0.append("null");
        goto L145
    L143:
        r0.append(r22);
    L145:
        if (B() == false) goto L148;
        r0.append(", ");
        r0.append("cleanOldRegInfo:");
        r0.append(this.f461c);
    L148:
        if (C() == false) goto L153;
        r0.append(", ");
        r0.append("oldRegId:");
        String r23 = this.f476r;
        if (r23 != null) goto L152;
        r0.append("null");
        goto L153
    L152:
        r0.append(r23);
    L153:
        r0.append(")");
        return r0.toString();
    L44:
        r0.append(r9);
        goto L46
    L28:
        r0.append(r6);
        goto L30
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

    public boolean u() {
        return this.f452a.get(3);
    }

    public boolean v() {
        return this.f452a.get(4);
    }

    public boolean w() {
        return this.f452a.get(5);
    }

    public boolean x() {
        if (this.f474p == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean y() {
        if (this.f475q == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean z() {
        return this.f452a.get(6);
    }
}
