package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dz implements ef<dz, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f529a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;
    private static final em h = null;
    private static final em i = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f530a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f531a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f532a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f533a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f534b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f535c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f536d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f537e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f538f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f539g;

    static {
        f529a = new eu("XmPushActionSubscriptionResult");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 10, 6);
        f = new em("", (byte) 11, 7);
        g = new em("", (byte) 11, 8);
        h = new em("", (byte) 11, 9);
        i = new em("", (byte) 11, 10);
    }

    public dz() {
        this.f533a = new BitSet(1);
    }

    public int a(dz r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m544a()).compareTo(Boolean.valueOf(r5.m544a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m544a() == false) goto L14;
        int r1 = eg.a(this.f532a, r5.f532a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m546b()).compareTo(Boolean.valueOf(r5.m546b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m546b() == false) goto L22;
        int r3 = eg.a(this.f531a, r5.f531a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m547c()).compareTo(Boolean.valueOf(r5.m547c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m547c() == false) goto L30;
        int r6 = eg.a(this.f534b, r5.f534b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f535c, r5.f535c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f530a, r5.f530a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f536d, r5.f536d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f537e, r5.f537e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f538f, r5.f538f);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f539g, r5.f539g);
        if (r18 == 0) goto L80;
        return r18;
    L80:
        return 0;
    L78:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public String a() {
        return this.f534b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m543a() {
        if (this.f534b == null) goto L6;
        return;
    L6:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r4) {
        r4.mo571a();
    L3:
        em r0 = r4.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L23;
            case 4: goto L21;
            case 5: goto L9;
            case 6: goto L19;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            default: goto L9;
        };
    L9:
        es.a(r4, r1);
    L30:
        r4.g();
        goto L3
    L10:
        if (r1 != 11) goto L9;
        this.f539g = r4.mo572a();
        goto L30
    L12:
        if (r1 != 11) goto L9;
        this.f538f = r4.mo572a();
        goto L30
    L14:
        if (r1 != 11) goto L9;
        this.f537e = r4.mo572a();
        goto L30
    L16:
        if (r1 != 11) goto L9;
        this.f536d = r4.mo572a();
        goto L30
    L21:
        if (r1 != 11) goto L9;
        this.f535c = r4.mo572a();
        goto L30
    L23:
        if (r1 != 11) goto L9;
        this.f534b = r4.mo572a();
        goto L30
    L28:
        if (r1 != 11) goto L9;
        this.f532a = r4.mo572a();
        goto L30
    L19:
        if (r1 != 10) goto L9;
        this.f530a = r4.mo566a();
        a(true);
        goto L30
    L26:
        if (r1 != 12) goto L9;
        dk r2 = new dk();
        this.f531a = r2;
        r2.a(r4);
        goto L30
    L5:
        r4.f();
        m543a();
    }

    public void a(boolean r3) {
        this.f533a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m544a() {
        if (this.f532a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m545a(dz r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m544a();
        boolean r2 = r7.m544a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m546b();
        boolean r4 = r7.m546b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m547c();
        boolean r6 = r7.m547c();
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
        return true;
    L80:
        if (r18 == false) goto L88;
        if (r19 == false) goto L88;
        if (this.f539g.equals(r7.f539g) == true) goto L89;
        return false;
    L89:
        return true;
    L88:
        return false;
    L71:
        if (r16 == false) goto L88;
        if (r17 == false) goto L88;
        if (this.f538f.equals(r7.f538f) == true) goto L77;
        return false;
    L62:
        if (r14 == false) goto L88;
        if (r15 == false) goto L88;
        if (this.f537e.equals(r7.f537e) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L88;
        if (r13 == false) goto L88;
        if (this.f536d.equals(r7.f536d) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L88;
        if (r11 == false) goto L88;
        if (this.f530a == r7.f530a) goto L50;
        return false;
    L35:
        if (r8 == false) goto L88;
        if (r9 == false) goto L88;
        if (this.f535c.equals(r7.f535c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L88;
        if (r6 == false) goto L88;
        if (this.f534b.equals(r7.f534b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L88;
        if (r4 == false) goto L88;
        if (this.f531a.m476a(r7.f531a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L88;
        if (r2 == false) goto L88;
        if (this.f532a.equals(r7.f532a) == true) goto L14;
        return false;
    }

    public String b() {
        return this.f537e;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        m543a();
        r3.a(f529a);
        if (this.f532a == null) goto L8;
        if (m544a() == false) goto L8;
        r3.a(a);
        r3.a(this.f532a);
        r3.b();
    L8:
        if (this.f531a == null) goto L13;
        if (m546b() == false) goto L13;
        r3.a(b);
        this.f531a.b(r3);
        r3.b();
    L13:
        if (this.f534b == null) goto L16;
        r3.a(c);
        r3.a(this.f534b);
        r3.b();
    L16:
        if (this.f535c == null) goto L21;
        if (d() == false) goto L21;
        r3.a(d);
        r3.a(this.f535c);
        r3.b();
    L21:
        if (e() == false) goto L24;
        r3.a(e);
        r3.a(this.f530a);
        r3.b();
    L24:
        if (this.f536d == null) goto L29;
        if (f() == false) goto L29;
        r3.a(f);
        r3.a(this.f536d);
        r3.b();
    L29:
        if (this.f537e == null) goto L34;
        if (g() == false) goto L34;
        r3.a(g);
        r3.a(this.f537e);
        r3.b();
    L34:
        if (this.f538f == null) goto L39;
        if (h() == false) goto L39;
        r3.a(h);
        r3.a(this.f538f);
        r3.b();
    L39:
        if (this.f539g != null) goto L41;
    L43:
        r3.c();
        r3.mo575a();
        return;
    L41:
        if (i() == false) goto L43;
        r3.a(i);
        r3.a(this.f539g);
        r3.b();
        goto L43
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m546b() {
        if (this.f531a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String c() {
        return this.f539g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m547c() {
        if (this.f534b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dz) r1);
    }

    public boolean d() {
        if (this.f535c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.f533a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dz) == true) goto L8;
        return false;
    L8:
        return m545a((dz) r3);
    }

    public boolean f() {
        if (this.f536d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f537e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f538f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f539g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean r2 = false;
        if (m544a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f532a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (m546b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f531a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f534b;
        if (r5 != null) goto L24;
        r0.append("null");
    L26:
        if (d() == false) goto L32;
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f535c;
        if (r6 != null) goto L30;
        r0.append("null");
        goto L32
    L30:
        r0.append(r6);
    L32:
        if (e() == false) goto L35;
        r0.append(", ");
        r0.append("errorCode:");
        r0.append(this.f530a);
    L35:
        if (f() == false) goto L41;
        r0.append(", ");
        r0.append("reason:");
        String r7 = this.f536d;
        if (r7 != null) goto L39;
        r0.append("null");
        goto L41
    L39:
        r0.append(r7);
    L41:
        if (g() == false) goto L47;
        r0.append(", ");
        r0.append("topic:");
        String r8 = this.f537e;
        if (r8 != null) goto L45;
        r0.append("null");
        goto L47
    L45:
        r0.append(r8);
    L47:
        if (h() == false) goto L53;
        r0.append(", ");
        r0.append("packageName:");
        String r9 = this.f538f;
        if (r9 != null) goto L51;
        r0.append("null");
        goto L53
    L51:
        r0.append(r9);
    L53:
        if (i() == false) goto L58;
        r0.append(", ");
        r0.append("category:");
        String r10 = this.f539g;
        if (r10 != null) goto L57;
        r0.append("null");
        goto L58
    L57:
        r0.append(r10);
    L58:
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
