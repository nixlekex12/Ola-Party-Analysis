package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class ea implements ef<ea, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f540a = null;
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

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f541a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f542a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f543a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f544a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f545a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f546b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f547c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f548d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f549e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f550f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f551g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f552h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f553i;

    static {
        f540a = new eu("XmPushActionUnRegistration");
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
        k = new em("", (byte) 2, 11);
        l = new em("", (byte) 10, 12);
    }

    public ea() {
        this.f544a = new BitSet(2);
        this.f545a = true;
    }

    public int a(ea r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m550a()).compareTo(Boolean.valueOf(r5.m550a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m550a() == false) goto L14;
        int r1 = eg.a(this.f543a, r5.f543a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r5.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r3 = eg.a(this.f542a, r5.f542a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f546b, r5.f546b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f547c, r5.f547c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f548d, r5.f548d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f549e, r5.f549e);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f550f, r5.f550f);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f551g, r5.f551g);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f552h, r5.f552h);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f553i, r5.f553i);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r5.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f545a, r5.f545a);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r5.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f541a, r5.f541a);
        if (r24 == 0) goto L104;
        return r24;
    L104:
        return 0;
    L102:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public ea a(String r1) {
        this.f546b = r1;
        return this;
    }

    public void a() {
        if (this.f546b == null) goto L10;
        if (this.f547c == null) goto L8;
        return;
    L8:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L10:
        throw new eq("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r5) {
        r5.mo571a();
    L3:
        em r0 = r5.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L35;
            case 2: goto L33;
            case 3: goto L30;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L22;
            case 8: goto L20;
            case 9: goto L18;
            case 10: goto L16;
            case 11: goto L14;
            case 12: goto L11;
            default: goto L9;
        };
    L9:
        es.a(r5, r1);
    L37:
        r5.g();
        goto L3
    L16:
        if (r1 != 11) goto L9;
        this.f553i = r5.mo572a();
        goto L37
    L18:
        if (r1 != 11) goto L9;
        this.f552h = r5.mo572a();
        goto L37
    L20:
        if (r1 != 11) goto L9;
        this.f551g = r5.mo572a();
        goto L37
    L22:
        if (r1 != 11) goto L9;
        this.f550f = r5.mo572a();
        goto L37
    L24:
        if (r1 != 11) goto L9;
        this.f549e = r5.mo572a();
        goto L37
    L26:
        if (r1 != 11) goto L9;
        this.f548d = r5.mo572a();
        goto L37
    L28:
        if (r1 != 11) goto L9;
        this.f547c = r5.mo572a();
        goto L37
    L30:
        if (r1 != 11) goto L9;
        this.f546b = r5.mo572a();
        goto L37
    L35:
        if (r1 != 11) goto L9;
        this.f543a = r5.mo572a();
        goto L37
    L11:
        if (r1 != 10) goto L9;
        this.f541a = r5.mo566a();
        b(true);
        goto L37
    L14:
        if (r1 != 2) goto L9;
        this.f545a = r5.mo577a();
        a(true);
        goto L37
    L33:
        if (r1 != 12) goto L9;
        dk r2 = new dk();
        this.f542a = r2;
        r2.a(r5);
        goto L37
    L5:
        r5.f();
        a();
    }

    public void a(boolean r3) {
        this.f544a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m550a() {
        if (this.f543a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m551a(ea r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        boolean r1 = m550a();
        boolean r2 = r6.m550a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = b();
        boolean r4 = r6.b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = c();
        boolean r7 = r6.c();
        if (r5 == true) goto L26;
        if (r7 == true) goto L26;
    L32:
        boolean r8 = d();
        boolean r9 = r6.d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L41:
        boolean r10 = e();
        boolean r11 = r6.e();
        if (r10 == true) goto L44;
        if (r11 == true) goto L44;
    L50:
        boolean r12 = f();
        boolean r13 = r6.f();
        if (r12 == true) goto L53;
        if (r13 == true) goto L53;
    L59:
        boolean r14 = g();
        boolean r15 = r6.g();
        if (r14 == true) goto L62;
        if (r15 == true) goto L62;
    L68:
        boolean r16 = h();
        boolean r17 = r6.h();
        if (r16 == true) goto L71;
        if (r17 == true) goto L71;
    L77:
        boolean r18 = i();
        boolean r19 = r6.i();
        if (r18 == true) goto L80;
        if (r19 == true) goto L80;
    L86:
        boolean r20 = j();
        boolean r21 = r6.j();
        if (r20 == true) goto L89;
        if (r21 == true) goto L89;
    L95:
        boolean r22 = k();
        boolean r23 = r6.k();
        if (r22 == true) goto L98;
        if (r23 == true) goto L98;
    L104:
        boolean r24 = l();
        boolean r25 = r6.l();
        if (r24 == true) goto L107;
        if (r25 == true) goto L107;
        return true;
    L107:
        if (r24 == false) goto L115;
        if (r25 == false) goto L115;
        if (this.f541a == r6.f541a) goto L116;
        return false;
    L116:
        return true;
    L115:
        return false;
    L98:
        if (r22 == false) goto L115;
        if (r23 == false) goto L115;
        if (this.f545a == r6.f545a) goto L104;
        return false;
    L89:
        if (r20 == false) goto L115;
        if (r21 == false) goto L115;
        if (this.f553i.equals(r6.f553i) == true) goto L95;
        return false;
    L80:
        if (r18 == false) goto L115;
        if (r19 == false) goto L115;
        if (this.f552h.equals(r6.f552h) == true) goto L86;
        return false;
    L71:
        if (r16 == false) goto L115;
        if (r17 == false) goto L115;
        if (this.f551g.equals(r6.f551g) == true) goto L77;
        return false;
    L62:
        if (r14 == false) goto L115;
        if (r15 == false) goto L115;
        if (this.f550f.equals(r6.f550f) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L115;
        if (r13 == false) goto L115;
        if (this.f549e.equals(r6.f549e) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L115;
        if (r11 == false) goto L115;
        if (this.f548d.equals(r6.f548d) == true) goto L50;
        return false;
    L35:
        if (r8 == false) goto L115;
        if (r9 == false) goto L115;
        if (this.f547c.equals(r6.f547c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L115;
        if (r7 == false) goto L115;
        if (this.f546b.equals(r6.f546b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L115;
        if (r4 == false) goto L115;
        if (this.f542a.m476a(r6.f542a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L115;
        if (r2 == false) goto L115;
        if (this.f543a.equals(r6.f543a) == true) goto L14;
        return false;
    }

    public ea b(String r1) {
        this.f547c = r1;
        return this;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        a();
        r3.a(f540a);
        if (this.f543a == null) goto L8;
        if (m550a() == false) goto L8;
        r3.a(a);
        r3.a(this.f543a);
        r3.b();
    L8:
        if (this.f542a == null) goto L13;
        if (b() == false) goto L13;
        r3.a(b);
        this.f542a.b(r3);
        r3.b();
    L13:
        if (this.f546b == null) goto L16;
        r3.a(c);
        r3.a(this.f546b);
        r3.b();
    L16:
        if (this.f547c == null) goto L19;
        r3.a(d);
        r3.a(this.f547c);
        r3.b();
    L19:
        if (this.f548d == null) goto L24;
        if (e() == false) goto L24;
        r3.a(e);
        r3.a(this.f548d);
        r3.b();
    L24:
        if (this.f549e == null) goto L29;
        if (f() == false) goto L29;
        r3.a(f);
        r3.a(this.f549e);
        r3.b();
    L29:
        if (this.f550f == null) goto L34;
        if (g() == false) goto L34;
        r3.a(g);
        r3.a(this.f550f);
        r3.b();
    L34:
        if (this.f551g == null) goto L39;
        if (h() == false) goto L39;
        r3.a(h);
        r3.a(this.f551g);
        r3.b();
    L39:
        if (this.f552h == null) goto L44;
        if (i() == false) goto L44;
        r3.a(i);
        r3.a(this.f552h);
        r3.b();
    L44:
        if (this.f553i == null) goto L49;
        if (j() == false) goto L49;
        r3.a(j);
        r3.a(this.f553i);
        r3.b();
    L49:
        if (k() == false) goto L52;
        r3.a(k);
        r3.a(this.f545a);
        r3.b();
    L52:
        if (l() == false) goto L54;
        r3.a(l);
        r3.a(this.f541a);
        r3.b();
    L54:
        r3.c();
        r3.mo575a();
    }

    public void b(boolean r3) {
        this.f544a.set(1, r3);
    }

    public boolean b() {
        if (this.f542a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public ea c(String r1) {
        this.f548d = r1;
        return this;
    }

    public boolean c() {
        if (this.f546b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((ea) r1);
    }

    public ea d(String r1) {
        this.f550f = r1;
        return this;
    }

    public boolean d() {
        if (this.f547c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public ea e(String r1) {
        this.f551g = r1;
        return this;
    }

    public boolean e() {
        if (this.f548d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof ea) == true) goto L8;
        return false;
    L8:
        return m551a((ea) r3);
    }

    public boolean f() {
        if (this.f549e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f550f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f551g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f552h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (this.f553i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        return this.f544a.get(0);
    }

    public boolean l() {
        return this.f544a.get(1);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionUnRegistration(");
        boolean r2 = false;
        if (m550a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f543a;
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
        dk r4 = this.f542a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f546b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f547c;
        if (r6 != null) goto L28;
        r0.append("null");
    L30:
        if (e() == false) goto L36;
        r0.append(", ");
        r0.append("regId:");
        String r7 = this.f548d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (f() == false) goto L42;
        r0.append(", ");
        r0.append("appVersion:");
        String r8 = this.f549e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L42
    L40:
        r0.append(r8);
    L42:
        if (g() == false) goto L48;
        r0.append(", ");
        r0.append("packageName:");
        String r9 = this.f550f;
        if (r9 != null) goto L46;
        r0.append("null");
        goto L48
    L46:
        r0.append(r9);
    L48:
        if (h() == false) goto L54;
        r0.append(", ");
        r0.append("token:");
        String r10 = this.f551g;
        if (r10 != null) goto L52;
        r0.append("null");
        goto L54
    L52:
        r0.append(r10);
    L54:
        if (i() == false) goto L60;
        r0.append(", ");
        r0.append("deviceId:");
        String r11 = this.f552h;
        if (r11 != null) goto L58;
        r0.append("null");
        goto L60
    L58:
        r0.append(r11);
    L60:
        if (j() == false) goto L66;
        r0.append(", ");
        r0.append("aliasName:");
        String r12 = this.f553i;
        if (r12 != null) goto L64;
        r0.append("null");
        goto L66
    L64:
        r0.append(r12);
    L66:
        if (k() == false) goto L69;
        r0.append(", ");
        r0.append("needAck:");
        r0.append(this.f545a);
    L69:
        if (l() == false) goto L71;
        r0.append(", ");
        r0.append("createdTs:");
        r0.append(this.f541a);
    L71:
        r0.append(")");
        return r0.toString();
    L28:
        r0.append(r6);
        goto L30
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
