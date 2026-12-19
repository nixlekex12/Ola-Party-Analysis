package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class di implements ef<di, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f328a = null;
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

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f329a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f330a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f331a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f332a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f333a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f334a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f335b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f336b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Map<String, String> f337b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f338c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f339c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public Map<String, String> f340c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f341d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f342e;

    static {
        f328a = new eu("PushMetaInfo");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 10, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 8, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 8, 8);
        i = new em("", (byte) 8, 9);
        j = new em("", (byte) 13, 10);
        k = new em("", (byte) 13, 11);
        l = new em("", (byte) 2, 12);
        m = new em("", (byte) 13, 13);
    }

    public di() {
        this.f332a = new BitSet(5);
        this.f334a = false;
    }

    public di(di r5) {
        BitSet r0 = new BitSet(5);
        this.f332a = r0;
        r0.clear();
        this.f332a.or(r5.f332a);
        if (r5.m467a() == false) goto L5;
        this.f331a = r5.f331a;
    L5:
        this.f330a = r5.f330a;
        if (r5.m473c() == false) goto L9;
        this.f336b = r5.f336b;
    L9:
        if (r5.m474d() == false) goto L12;
        this.f339c = r5.f339c;
    L12:
        if (r5.e() == false) goto L14;
        this.f341d = r5.f341d;
    L14:
        this.f329a = r5.f329a;
        if (r5.g() == false) goto L17;
        this.f342e = r5.f342e;
    L17:
        this.f335b = r5.f335b;
        this.f338c = r5.f338c;
        if (r5.j() == false) goto L25;
        HashMap r1 = new HashMap();
        Iterator<Map.Entry<String, String>> r2 = r5.f333a.entrySet().iterator();
    L21:
        if (r2.hasNext() == false) goto L23;
        Map.Entry<String, String> r3 = r2.next();
        r1.put(r3.getKey(), r3.getValue());
        goto L21
    L23:
        this.f333a = r1;
    L25:
        if (r5.k() == false) goto L31;
        HashMap r4 = new HashMap();
        Iterator<Map.Entry<String, String>> r6 = r5.f337b.entrySet().iterator();
    L28:
        if (r6.hasNext() == false) goto L30;
        Map.Entry<String, String> r7 = r6.next();
        r4.put(r7.getKey(), r7.getValue());
        goto L28
    L30:
        this.f337b = r4;
    L31:
        this.f334a = r5.f334a;
        if (r5.n() == false) goto L42;
        HashMap r8 = new HashMap();
        Iterator<Map.Entry<String, String>> r9 = r5.f340c.entrySet().iterator();
    L35:
        if (r9.hasNext() == false) goto L37;
        Map.Entry<String, String> r10 = r9.next();
        r8.put(r10.getKey(), r10.getValue());
        goto L35
    L37:
        this.f340c = r8;
        return;
    }

    public int a() {
        return this.f329a;
    }

    public int a(di r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m467a()).compareTo(Boolean.valueOf(r5.m467a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m467a() == false) goto L14;
        int r1 = eg.a(this.f331a, r5.f331a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m471b()).compareTo(Boolean.valueOf(r5.m471b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m471b() == false) goto L22;
        int r3 = eg.a(this.f330a, r5.f330a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m473c()).compareTo(Boolean.valueOf(r5.m473c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m473c() == false) goto L30;
        int r6 = eg.a(this.f336b, r5.f336b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(m474d()).compareTo(Boolean.valueOf(r5.m474d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (m474d() == false) goto L38;
        int r8 = eg.a(this.f339c, r5.f339c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f341d, r5.f341d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f329a, r5.f329a);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f342e, r5.f342e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f335b, r5.f335b);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f338c, r5.f338c);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f333a, r5.f333a);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f337b, r5.f337b);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(r5.m()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (m() == false) goto L102;
        int r24 = eg.a(this.f334a, r5.f334a);
        if (r24 == 0) goto L102;
        return r24;
    L102:
        int r25 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(r5.n()));
        if (r25 == 0) goto L106;
        return r25;
    L106:
        if (n() == false) goto L110;
        int r26 = eg.a(this.f340c, r5.f340c);
        if (r26 == 0) goto L112;
        return r26;
    L112:
        return 0;
    L110:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m462a() {
        return this.f330a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public di m463a() {
        return new di(this);
    }

    public di a(int r1) {
        this.f329a = r1;
        b(true);
        return this;
    }

    public di a(String r1) {
        this.f331a = r1;
        return this;
    }

    public di a(Map<String, String> r1) {
        this.f333a = r1;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m464a() {
        return this.f331a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m465a() {
        return this.f333a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m466a() {
        if (this.f331a == null) goto L6;
        return;
    L6:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r9) {
        r9.mo571a();
    L3:
        em r0 = r9.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        int r2 = 0;
        switch(r0.f595a) {
            case 1: goto L49;
            case 2: goto L47;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L38;
            case 7: goto L36;
            case 8: goto L34;
            case 9: goto L32;
            case 10: goto L26;
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L14;
            default: goto L13;
        };
    L13:
        es.a(r9, r1);
    L51:
        r9.g();
        goto L3
    L14:
        if (r1 != 13) goto L13;
        eo r3 = r9.mo569a();
        this.f340c = new HashMap(r3.f597a * 2);
    L17:
        if (r2 >= r3.f597a) goto L31;
        this.f340c.put(r9.mo572a(), r9.mo572a());
        r2 = r2 + 1;
    L31:
        r9.h();
        goto L51
    L19:
        if (r1 != 2) goto L13;
        this.f334a = r9.mo577a();
        e(true);
        goto L51
    L21:
        if (r1 != 13) goto L13;
        eo r4 = r9.mo569a();
        this.f337b = new HashMap(r4.f597a * 2);
    L24:
        if (r2 >= r4.f597a) goto L31;
        this.f337b.put(r9.mo572a(), r9.mo572a());
        r2 = r2 + 1;
        goto L24
    L26:
        if (r1 != 13) goto L13;
        eo r5 = r9.mo569a();
        this.f333a = new HashMap(r5.f597a * 2);
    L29:
        if (r2 >= r5.f597a) goto L31;
        this.f333a.put(r9.mo572a(), r9.mo572a());
        r2 = r2 + 1;
        goto L29
    L32:
        if (r1 != 8) goto L13;
        this.f338c = r9.mo565a();
        d(true);
        goto L51
    L34:
        if (r1 != 8) goto L13;
        this.f335b = r9.mo565a();
        c(true);
        goto L51
    L36:
        if (r1 != 11) goto L13;
        this.f342e = r9.mo572a();
        goto L51
    L38:
        if (r1 != 8) goto L13;
        this.f329a = r9.mo565a();
        b(true);
        goto L51
    L40:
        if (r1 != 11) goto L13;
        this.f341d = r9.mo572a();
        goto L51
    L42:
        if (r1 != 11) goto L13;
        this.f339c = r9.mo572a();
        goto L51
    L44:
        if (r1 != 11) goto L13;
        this.f336b = r9.mo572a();
        goto L51
    L49:
        if (r1 != 11) goto L13;
        this.f331a = r9.mo572a();
        goto L51
    L47:
        if (r1 != 10) goto L13;
        this.f330a = r9.mo566a();
        a(true);
        goto L51
    L5:
        r9.f();
        if (m471b() == false) goto L10;
        m466a();
        return;
    L10:
        throw new eq("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
    }

    public void a(String r2, String r3) {
        if (this.f333a != null) goto L5;
        this.f333a = new HashMap();
    L5:
        this.f333a.put(r2, r3);
    }

    public void a(boolean r3) {
        this.f332a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m467a() {
        if (this.f331a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m468a(di r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m467a();
        boolean r2 = r7.m467a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L15:
        if (this.f330a == r7.f330a) goto L17;
        return false;
    L17:
        boolean r3 = m473c();
        boolean r4 = r7.m473c();
        if (r3 == true) goto L20;
        if (r4 == true) goto L20;
    L26:
        boolean r5 = m474d();
        boolean r6 = r7.m474d();
        if (r5 == true) goto L29;
        if (r6 == true) goto L29;
    L35:
        boolean r8 = e();
        boolean r9 = r7.e();
        if (r8 == true) goto L38;
        if (r9 == true) goto L38;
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
        boolean r22 = m();
        boolean r23 = r7.m();
        if (r22 == true) goto L101;
        if (r23 == true) goto L101;
    L107:
        boolean r24 = n();
        boolean r25 = r7.n();
        if (r24 == true) goto L110;
        if (r25 == true) goto L110;
        return true;
    L110:
        if (r24 == false) goto L118;
        if (r25 == false) goto L118;
        if (this.f340c.equals(r7.f340c) == true) goto L119;
        return false;
    L119:
        return true;
    L118:
        return false;
    L101:
        if (r22 == false) goto L118;
        if (r23 == false) goto L118;
        if (this.f334a == r7.f334a) goto L107;
        return false;
    L92:
        if (r20 == false) goto L118;
        if (r21 == false) goto L118;
        if (this.f337b.equals(r7.f337b) == true) goto L98;
        return false;
    L83:
        if (r18 == false) goto L118;
        if (r19 == false) goto L118;
        if (this.f333a.equals(r7.f333a) == true) goto L89;
        return false;
    L74:
        if (r16 == false) goto L118;
        if (r17 == false) goto L118;
        if (this.f338c == r7.f338c) goto L80;
        return false;
    L65:
        if (r14 == false) goto L118;
        if (r15 == false) goto L118;
        if (this.f335b == r7.f335b) goto L71;
        return false;
    L56:
        if (r12 == false) goto L118;
        if (r13 == false) goto L118;
        if (this.f342e.equals(r7.f342e) == true) goto L62;
        return false;
    L47:
        if (r10 == false) goto L118;
        if (r11 == false) goto L118;
        if (this.f329a == r7.f329a) goto L53;
        return false;
    L38:
        if (r8 == false) goto L118;
        if (r9 == false) goto L118;
        if (this.f341d.equals(r7.f341d) == true) goto L44;
        return false;
    L29:
        if (r5 == false) goto L118;
        if (r6 == false) goto L118;
        if (this.f339c.equals(r7.f339c) == true) goto L35;
        return false;
    L20:
        if (r3 == false) goto L118;
        if (r4 == false) goto L118;
        if (this.f336b.equals(r7.f336b) == true) goto L26;
        return false;
    L8:
        if (r1 == false) goto L118;
        if (r2 == false) goto L118;
        if (this.f331a.equals(r7.f331a) == true) goto L15;
        return false;
    }

    public int b() {
        return this.f335b;
    }

    public di b(int r1) {
        this.f335b = r1;
        c(true);
        return this;
    }

    public di b(String r1) {
        this.f336b = r1;
        return this;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m469b() {
        return this.f336b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public Map<String, String> m470b() {
        return this.f337b;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r5) {
        m466a();
        r5.a(f328a);
        if (this.f331a == null) goto L5;
        r5.a(a);
        r5.a(this.f331a);
        r5.b();
    L5:
        r5.a(b);
        r5.a(this.f330a);
        r5.b();
        if (this.f336b == null) goto L11;
        if (m473c() == false) goto L11;
        r5.a(c);
        r5.a(this.f336b);
        r5.b();
    L11:
        if (this.f339c == null) goto L16;
        if (m474d() == false) goto L16;
        r5.a(d);
        r5.a(this.f339c);
        r5.b();
    L16:
        if (this.f341d == null) goto L21;
        if (e() == false) goto L21;
        r5.a(e);
        r5.a(this.f341d);
        r5.b();
    L21:
        if (f() == false) goto L24;
        r5.a(f);
        r5.mo576a(this.f329a);
        r5.b();
    L24:
        if (this.f342e == null) goto L29;
        if (g() == false) goto L29;
        r5.a(g);
        r5.a(this.f342e);
        r5.b();
    L29:
        if (h() == false) goto L32;
        r5.a(h);
        r5.mo576a(this.f335b);
        r5.b();
    L32:
        if (i() == false) goto L35;
        r5.a(i);
        r5.mo576a(this.f338c);
        r5.b();
    L35:
        if (this.f333a == null) goto L44;
        if (j() == false) goto L44;
        r5.a(j);
        r5.a(new eo((byte) 11, (byte) 11, this.f333a.size()));
        Iterator<Map.Entry<String, String>> r0 = this.f333a.entrySet().iterator();
    L40:
        if (r0.hasNext() == false) goto L42;
        Map.Entry<String, String> r2 = r0.next();
        r5.a(r2.getKey());
        r5.a(r2.getValue());
        goto L40
    L42:
        r5.d();
        r5.b();
    L44:
        if (this.f337b == null) goto L53;
        if (k() == false) goto L53;
        r5.a(k);
        r5.a(new eo((byte) 11, (byte) 11, this.f337b.size()));
        Iterator<Map.Entry<String, String>> r1 = this.f337b.entrySet().iterator();
    L49:
        if (r1.hasNext() == false) goto L51;
        Map.Entry<String, String> r3 = r1.next();
        r5.a(r3.getKey());
        r5.a(r3.getValue());
        goto L49
    L51:
        r5.d();
        r5.b();
    L53:
        if (m() == false) goto L56;
        r5.a(l);
        r5.a(this.f334a);
        r5.b();
    L56:
        if (this.f340c != null) goto L58;
    L64:
        r5.c();
        r5.mo575a();
        return;
    L58:
        if (n() == false) goto L64;
        r5.a(m);
        r5.a(new eo((byte) 11, (byte) 11, this.f340c.size()));
        Iterator<Map.Entry<String, String>> r4 = this.f340c.entrySet().iterator();
    L61:
        if (r4.hasNext() == false) goto L63;
        Map.Entry<String, String> r6 = r4.next();
        r5.a(r6.getKey());
        r5.a(r6.getValue());
        goto L61
    L63:
        r5.d();
        r5.b();
        goto L64
    }

    public void b(boolean r3) {
        this.f332a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m471b() {
        return this.f332a.get(0);
    }

    public int c() {
        return this.f338c;
    }

    public di c(int r1) {
        this.f338c = r1;
        d(true);
        return this;
    }

    public di c(String r1) {
        this.f339c = r1;
        return this;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m472c() {
        return this.f339c;
    }

    public void c(boolean r3) {
        this.f332a.set(2, r3);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m473c() {
        if (this.f336b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((di) r1);
    }

    public di d(String r1) {
        this.f341d = r1;
        return this;
    }

    public String d() {
        return this.f341d;
    }

    public void d(boolean r3) {
        this.f332a.set(3, r3);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m474d() {
        if (this.f339c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void e(boolean r3) {
        this.f332a.set(4, r3);
    }

    public boolean e() {
        if (this.f341d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof di) == true) goto L8;
        return false;
    L8:
        return m468a((di) r3);
    }

    public boolean f() {
        return this.f332a.get(1);
    }

    public boolean g() {
        if (this.f342e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        return this.f332a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f332a.get(3);
    }

    public boolean j() {
        if (this.f333a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        if (this.f337b == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        return this.f334a;
    }

    public boolean m() {
        return this.f332a.get(4);
    }

    public boolean n() {
        if (this.f340c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("PushMetaInfo(");
        r0.append("id:");
        String r1 = this.f331a;
        if (r1 != null) goto L5;
        r0.append("null");
    L6:
        r0.append(", ");
        r0.append("messageTs:");
        r0.append(this.f330a);
        if (m473c() == false) goto L13;
        r0.append(", ");
        r0.append("topic:");
        String r3 = this.f336b;
        if (r3 != null) goto L11;
        r0.append("null");
        goto L13
    L11:
        r0.append(r3);
    L13:
        if (m474d() == false) goto L19;
        r0.append(", ");
        r0.append("title:");
        String r4 = this.f339c;
        if (r4 != null) goto L17;
        r0.append("null");
        goto L19
    L17:
        r0.append(r4);
    L19:
        if (e() == false) goto L25;
        r0.append(", ");
        r0.append("description:");
        String r5 = this.f341d;
        if (r5 != null) goto L23;
        r0.append("null");
        goto L25
    L23:
        r0.append(r5);
    L25:
        if (f() == false) goto L28;
        r0.append(", ");
        r0.append("notifyType:");
        r0.append(this.f329a);
    L28:
        if (g() == false) goto L34;
        r0.append(", ");
        r0.append("url:");
        String r6 = this.f342e;
        if (r6 != null) goto L32;
        r0.append("null");
        goto L34
    L32:
        r0.append(r6);
    L34:
        if (h() == false) goto L37;
        r0.append(", ");
        r0.append("passThrough:");
        r0.append(this.f335b);
    L37:
        if (i() == false) goto L40;
        r0.append(", ");
        r0.append("notifyId:");
        r0.append(this.f338c);
    L40:
        if (j() == false) goto L46;
        r0.append(", ");
        r0.append("extra:");
        Map<String, String> r7 = this.f333a;
        if (r7 != null) goto L44;
        r0.append("null");
        goto L46
    L44:
        r0.append(r7);
    L46:
        if (k() == false) goto L52;
        r0.append(", ");
        r0.append("internal:");
        Map<String, String> r8 = this.f337b;
        if (r8 != null) goto L50;
        r0.append("null");
        goto L52
    L50:
        r0.append(r8);
    L52:
        if (m() == false) goto L55;
        r0.append(", ");
        r0.append("ignoreRegInfo:");
        r0.append(this.f334a);
    L55:
        if (n() == false) goto L60;
        r0.append(", ");
        r0.append("apsProperFields:");
        Map<String, String> r2 = this.f340c;
        if (r2 != null) goto L59;
        r0.append("null");
        goto L60
    L59:
        r0.append(r2);
    L60:
        r0.append(")");
        return r0.toString();
    L5:
        r0.append(com.xiaomi.push.service.aw.a(r1));
        goto L6
    }
}
