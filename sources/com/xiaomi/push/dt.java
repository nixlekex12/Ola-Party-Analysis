package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class dt implements ef<dt, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f429a = null;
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

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f430a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f431a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f432a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f433a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f434a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f435a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f436a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f437b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f438b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f439c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f440d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f441e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f442f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f443g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f444h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f445i;

    static {
        f429a = new eu("XmPushActionNotification");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 2, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 13, 8);
        i = new em("", (byte) 11, 9);
        j = new em("", (byte) 11, 10);
        k = new em("", (byte) 11, 12);
        l = new em("", (byte) 11, 13);
        m = new em("", (byte) 11, 14);
        n = new em("", (byte) 10, 15);
        o = new em("", (byte) 2, 20);
    }

    public dt() {
        this.f434a = new BitSet(3);
        this.f436a = true;
        this.f438b = false;
    }

    public dt(String r1, boolean r2) {
        this();
        this.f437b = r1;
        this.f436a = r2;
        m513a(true);
    }

    public int a(dt r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m514a()).compareTo(Boolean.valueOf(r5.m514a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m514a() == false) goto L14;
        int r1 = eg.a(this.f432a, r5.f432a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m517b()).compareTo(Boolean.valueOf(r5.m517b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m517b() == false) goto L22;
        int r3 = eg.a(this.f431a, r5.f431a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m518c()).compareTo(Boolean.valueOf(r5.m518c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m518c() == false) goto L30;
        int r6 = eg.a(this.f437b, r5.f437b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f439c, r5.f439c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f440d, r5.f440d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f436a, r5.f436a);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f441e, r5.f441e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f435a, r5.f435a);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f442f, r5.f442f);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f443g, r5.f443g);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f444h, r5.f444h);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r5.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f445i, r5.f445i);
        if (r24 == 0) goto L102;
        return r24;
    L102:
        int r25 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(r5.m()));
        if (r25 == 0) goto L106;
        return r25;
    L106:
        if (m() == false) goto L110;
        int r26 = eg.a(this.f433a, r5.f433a);
        if (r26 == 0) goto L110;
        return r26;
    L110:
        int r27 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(r5.n()));
        if (r27 == 0) goto L114;
        return r27;
    L114:
        if (n() == false) goto L118;
        int r28 = eg.a(this.f430a, r5.f430a);
        if (r28 == 0) goto L118;
        return r28;
    L118:
        int r29 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(r5.o()));
        if (r29 == 0) goto L122;
        return r29;
    L122:
        if (o() == false) goto L126;
        int r30 = eg.a(this.f438b, r5.f438b);
        if (r30 == 0) goto L128;
        return r30;
    L128:
        return 0;
    L126:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public dk a() {
        return this.f431a;
    }

    public dt a(String r1) {
        this.f437b = r1;
        return this;
    }

    public dt a(ByteBuffer r1) {
        this.f433a = r1;
        return this;
    }

    public dt a(Map<String, String> r1) {
        this.f435a = r1;
        return this;
    }

    public dt a(boolean r1) {
        this.f436a = r1;
        m513a(true);
        return this;
    }

    public dt a(byte[] r1) {
        a(ByteBuffer.wrap(r1));
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m510a() {
        return this.f437b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m511a() {
        return this.f435a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m512a() {
        if (this.f437b == null) goto L6;
        return;
    L6:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r6) {
        r6.mo571a();
    L3:
        em r0 = r6.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L49;
            case 2: goto L47;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L38;
            case 7: goto L36;
            case 8: goto L30;
            case 9: goto L27;
            case 10: goto L25;
            case 11: goto L13;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            case 15: goto L17;
            case 16: goto L13;
            case 17: goto L13;
            case 18: goto L13;
            case 19: goto L13;
            case 20: goto L14;
            default: goto L13;
        };
    L13:
        es.a(r6, r1);
    L51:
        r6.g();
        goto L3
    L14:
        if (r1 != 2) goto L13;
        this.f438b = r6.mo577a();
        c(true);
        goto L51
    L19:
        if (r1 != 11) goto L13;
        this.f433a = r6.mo573a();
        goto L51
    L21:
        if (r1 != 11) goto L13;
        this.f445i = r6.mo572a();
        goto L51
    L23:
        if (r1 != 11) goto L13;
        this.f444h = r6.mo572a();
        goto L51
    L25:
        if (r1 != 11) goto L13;
        this.f443g = r6.mo572a();
        goto L51
    L27:
        if (r1 != 11) goto L13;
        this.f442f = r6.mo572a();
        goto L51
    L36:
        if (r1 != 11) goto L13;
        this.f441e = r6.mo572a();
        goto L51
    L38:
        if (r1 != 2) goto L13;
        this.f436a = r6.mo577a();
        m513a(true);
        goto L51
    L40:
        if (r1 != 11) goto L13;
        this.f440d = r6.mo572a();
        goto L51
    L42:
        if (r1 != 11) goto L13;
        this.f439c = r6.mo572a();
        goto L51
    L44:
        if (r1 != 11) goto L13;
        this.f437b = r6.mo572a();
        goto L51
    L49:
        if (r1 != 11) goto L13;
        this.f432a = r6.mo572a();
        goto L51
    L17:
        if (r1 != 10) goto L13;
        this.f430a = r6.mo566a();
        b(true);
        goto L51
    L30:
        if (r1 != 13) goto L13;
        eo r2 = r6.mo569a();
        this.f435a = new HashMap(r2.f597a * 2);
        int r3 = 0;
    L33:
        if (r3 >= r2.f597a) goto L35;
        this.f435a.put(r6.mo572a(), r6.mo572a());
        r3 = r3 + 1;
        goto L33
    L35:
        r6.h();
        goto L51
    L47:
        if (r1 != 12) goto L13;
        dk r4 = new dk();
        this.f431a = r4;
        r4.a(r6);
        goto L51
    L5:
        r6.f();
        if (f() == false) goto L10;
        m512a();
        return;
    L10:
        throw new eq("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
    }

    public void a(String r2, String r3) {
        if (this.f435a != null) goto L5;
        this.f435a = new HashMap();
    L5:
        this.f435a.put(r2, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m513a(boolean r3) {
        this.f434a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m514a() {
        if (this.f432a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m515a(dt r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m514a();
        boolean r2 = r7.m514a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m517b();
        boolean r4 = r7.m517b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m518c();
        boolean r6 = r7.m518c();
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
    L51:
        if (this.f436a == r7.f436a) goto L53;
        return false;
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
        return true;
    L128:
        if (r28 == false) goto L136;
        if (r29 == false) goto L136;
        if (this.f438b == r7.f438b) goto L137;
        return false;
    L137:
        return true;
    L136:
        return false;
    L119:
        if (r26 == false) goto L136;
        if (r27 == false) goto L136;
        if (this.f430a == r7.f430a) goto L125;
        return false;
    L110:
        if (r24 == false) goto L136;
        if (r25 == false) goto L136;
        if (this.f433a.equals(r7.f433a) == true) goto L116;
        return false;
    L101:
        if (r22 == false) goto L136;
        if (r23 == false) goto L136;
        if (this.f445i.equals(r7.f445i) == true) goto L107;
        return false;
    L92:
        if (r20 == false) goto L136;
        if (r21 == false) goto L136;
        if (this.f444h.equals(r7.f444h) == true) goto L98;
        return false;
    L83:
        if (r18 == false) goto L136;
        if (r19 == false) goto L136;
        if (this.f443g.equals(r7.f443g) == true) goto L89;
        return false;
    L74:
        if (r16 == false) goto L136;
        if (r17 == false) goto L136;
        if (this.f442f.equals(r7.f442f) == true) goto L80;
        return false;
    L65:
        if (r14 == false) goto L136;
        if (r15 == false) goto L136;
        if (this.f435a.equals(r7.f435a) == true) goto L71;
        return false;
    L56:
        if (r12 == false) goto L136;
        if (r13 == false) goto L136;
        if (this.f441e.equals(r7.f441e) == true) goto L62;
        return false;
    L44:
        if (r10 == false) goto L136;
        if (r11 == false) goto L136;
        if (this.f440d.equals(r7.f440d) == true) goto L51;
        return false;
    L35:
        if (r8 == false) goto L136;
        if (r9 == false) goto L136;
        if (this.f439c.equals(r7.f439c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L136;
        if (r6 == false) goto L136;
        if (this.f437b.equals(r7.f437b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L136;
        if (r4 == false) goto L136;
        if (this.f431a.m476a(r7.f431a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L136;
        if (r2 == false) goto L136;
        if (this.f432a.equals(r7.f432a) == true) goto L14;
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m516a() {
        a(eg.a(this.f433a));
        return this.f433a.array();
    }

    public dt b(String r1) {
        this.f439c = r1;
        return this;
    }

    public String b() {
        return this.f439c;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m512a();
        r4.a(f429a);
        if (this.f432a == null) goto L8;
        if (m514a() == false) goto L8;
        r4.a(a);
        r4.a(this.f432a);
        r4.b();
    L8:
        if (this.f431a == null) goto L13;
        if (m517b() == false) goto L13;
        r4.a(b);
        this.f431a.b(r4);
        r4.b();
    L13:
        if (this.f437b == null) goto L16;
        r4.a(c);
        r4.a(this.f437b);
        r4.b();
    L16:
        if (this.f439c == null) goto L21;
        if (d() == false) goto L21;
        r4.a(d);
        r4.a(this.f439c);
        r4.b();
    L21:
        if (this.f440d != null) goto L23;
    L25:
        r4.a(f);
        r4.a(this.f436a);
        r4.b();
        if (this.f441e == null) goto L31;
        if (g() == false) goto L31;
        r4.a(g);
        r4.a(this.f441e);
        r4.b();
    L31:
        if (this.f435a == null) goto L40;
        if (h() == false) goto L40;
        r4.a(h);
        r4.a(new eo((byte) 11, (byte) 11, this.f435a.size()));
        Iterator<Map.Entry<String, String>> r0 = this.f435a.entrySet().iterator();
    L36:
        if (r0.hasNext() == false) goto L38;
        Map.Entry<String, String> r1 = r0.next();
        r4.a(r1.getKey());
        r4.a(r1.getValue());
        goto L36
    L38:
        r4.d();
        r4.b();
    L40:
        if (this.f442f == null) goto L45;
        if (i() == false) goto L45;
        r4.a(i);
        r4.a(this.f442f);
        r4.b();
    L45:
        if (this.f443g == null) goto L50;
        if (j() == false) goto L50;
        r4.a(j);
        r4.a(this.f443g);
        r4.b();
    L50:
        if (this.f444h == null) goto L55;
        if (k() == false) goto L55;
        r4.a(k);
        r4.a(this.f444h);
        r4.b();
    L55:
        if (this.f445i == null) goto L60;
        if (l() == false) goto L60;
        r4.a(l);
        r4.a(this.f445i);
        r4.b();
    L60:
        if (this.f433a == null) goto L65;
        if (m() == false) goto L65;
        r4.a(m);
        r4.a(this.f433a);
        r4.b();
    L65:
        if (n() == false) goto L68;
        r4.a(n);
        r4.a(this.f430a);
        r4.b();
    L68:
        if (o() == false) goto L70;
        r4.a(o);
        r4.a(this.f438b);
        r4.b();
    L70:
        r4.c();
        r4.mo575a();
        return;
    L23:
        if (e() == false) goto L25;
        r4.a(e);
        r4.a(this.f440d);
        r4.b();
        goto L25
    }

    public void b(boolean r3) {
        this.f434a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m517b() {
        if (this.f431a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public dt c(String r1) {
        this.f440d = r1;
        return this;
    }

    public String c() {
        return this.f442f;
    }

    public void c(boolean r3) {
        this.f434a.set(2, r3);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m518c() {
        if (this.f437b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dt) r1);
    }

    public dt d(String r1) {
        this.f442f = r1;
        return this;
    }

    public boolean d() {
        if (this.f439c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        if (this.f440d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dt) == true) goto L8;
        return false;
    L8:
        return m515a((dt) r3);
    }

    public boolean f() {
        return this.f434a.get(0);
    }

    public boolean g() {
        if (this.f441e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f435a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f442f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (this.f443g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        if (this.f444h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.f445i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        if (this.f433a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean n() {
        return this.f434a.get(1);
    }

    public boolean o() {
        return this.f434a.get(2);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionNotification(");
        boolean r2 = false;
        if (m514a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f432a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (m517b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f431a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f437b;
        if (r5 != null) goto L24;
        r0.append("null");
    L26:
        if (d() == false) goto L32;
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f439c;
        if (r6 != null) goto L30;
        r0.append("null");
        goto L32
    L30:
        r0.append(r6);
    L32:
        if (e() == false) goto L37;
        r0.append(", ");
        r0.append("type:");
        String r7 = this.f440d;
        if (r7 != null) goto L36;
        r0.append("null");
        goto L37
    L36:
        r0.append(r7);
    L37:
        r0.append(", ");
        r0.append("requireAck:");
        r0.append(this.f436a);
        if (g() == false) goto L44;
        r0.append(", ");
        r0.append("payload:");
        String r8 = this.f441e;
        if (r8 != null) goto L42;
        r0.append("null");
        goto L44
    L42:
        r0.append(r8);
    L44:
        if (h() == false) goto L50;
        r0.append(", ");
        r0.append("extra:");
        Map<String, String> r9 = this.f435a;
        if (r9 != null) goto L48;
        r0.append("null");
        goto L50
    L48:
        r0.append(r9);
    L50:
        if (i() == false) goto L56;
        r0.append(", ");
        r0.append("packageName:");
        String r10 = this.f442f;
        if (r10 != null) goto L54;
        r0.append("null");
        goto L56
    L54:
        r0.append(r10);
    L56:
        if (j() == false) goto L62;
        r0.append(", ");
        r0.append("category:");
        String r11 = this.f443g;
        if (r11 != null) goto L60;
        r0.append("null");
        goto L62
    L60:
        r0.append(r11);
    L62:
        if (k() == false) goto L68;
        r0.append(", ");
        r0.append("regId:");
        String r12 = this.f444h;
        if (r12 != null) goto L66;
        r0.append("null");
        goto L68
    L66:
        r0.append(r12);
    L68:
        if (l() == false) goto L74;
        r0.append(", ");
        r0.append("aliasName:");
        String r13 = this.f445i;
        if (r13 != null) goto L72;
        r0.append("null");
        goto L74
    L72:
        r0.append(r13);
    L74:
        if (m() == false) goto L80;
        r0.append(", ");
        r0.append("binaryExtra:");
        ByteBuffer r14 = this.f433a;
        if (r14 != null) goto L78;
        r0.append("null");
        goto L80
    L78:
        eg.a(r14, r0);
    L80:
        if (n() == false) goto L83;
        r0.append(", ");
        r0.append("createdTs:");
        r0.append(this.f430a);
    L83:
        if (o() == false) goto L85;
        r0.append(", ");
        r0.append("alreadyLogClickInXmq:");
        r0.append(this.f438b);
    L85:
        r0.append(")");
        return r0.toString();
    L24:
        r0.append(r5);
        goto L26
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
