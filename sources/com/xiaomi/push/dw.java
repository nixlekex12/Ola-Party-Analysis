package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dw implements ef<dw, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f497a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f498a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f499a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f500a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f501a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f502b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f503c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f504d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f505e;

    static {
        f497a = new eu("XmPushActionSendFeedbackResult");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 10, 6);
        f = new em("", (byte) 11, 7);
        g = new em("", (byte) 11, 8);
    }

    public dw() {
        this.f501a = new BitSet(1);
    }

    public int a(dw r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m530a()).compareTo(Boolean.valueOf(r5.m530a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m530a() == false) goto L14;
        int r1 = eg.a(this.f500a, r5.f500a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r5.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r3 = eg.a(this.f499a, r5.f499a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f502b, r5.f502b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f503c, r5.f503c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f498a, r5.f498a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f504d, r5.f504d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f505e, r5.f505e);
        if (r14 == 0) goto L64;
        return r14;
    L64:
        return 0;
    L62:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public void a() {
        if (this.f502b == null) goto L10;
        if (this.f503c == null) goto L8;
        return;
    L8:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L10:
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
            case 5: goto L13;
            case 6: goto L19;
            case 7: goto L16;
            case 8: goto L14;
            default: goto L13;
        };
    L13:
        es.a(r4, r1);
    L30:
        r4.g();
        goto L3
    L14:
        if (r1 != 11) goto L13;
        this.f505e = r4.mo572a();
        goto L30
    L16:
        if (r1 != 11) goto L13;
        this.f504d = r4.mo572a();
        goto L30
    L21:
        if (r1 != 11) goto L13;
        this.f503c = r4.mo572a();
        goto L30
    L23:
        if (r1 != 11) goto L13;
        this.f502b = r4.mo572a();
        goto L30
    L28:
        if (r1 != 11) goto L13;
        this.f500a = r4.mo572a();
        goto L30
    L19:
        if (r1 != 10) goto L13;
        this.f498a = r4.mo566a();
        a(true);
        goto L30
    L26:
        if (r1 != 12) goto L13;
        dk r2 = new dk();
        this.f499a = r2;
        r2.a(r4);
        goto L30
    L5:
        r4.f();
        if (e() == false) goto L10;
        a();
        return;
    L10:
        throw new eq("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f501a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m530a() {
        if (this.f500a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m531a(dw r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m530a();
        boolean r2 = r7.m530a();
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
        if (this.f498a == r7.f498a) goto L44;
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
        return true;
    L56:
        if (r12 == false) goto L64;
        if (r13 == false) goto L64;
        if (this.f505e.equals(r7.f505e) == true) goto L65;
        return false;
    L65:
        return true;
    L64:
        return false;
    L47:
        if (r10 == false) goto L64;
        if (r11 == false) goto L64;
        if (this.f504d.equals(r7.f504d) == true) goto L53;
        return false;
    L35:
        if (r8 == false) goto L64;
        if (r9 == false) goto L64;
        if (this.f503c.equals(r7.f503c) == true) goto L42;
        return false;
    L26:
        if (r5 == false) goto L64;
        if (r6 == false) goto L64;
        if (this.f502b.equals(r7.f502b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L64;
        if (r4 == false) goto L64;
        if (this.f499a.m476a(r7.f499a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L64;
        if (r2 == false) goto L64;
        if (this.f500a.equals(r7.f500a) == true) goto L14;
        return false;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        a();
        r3.a(f497a);
        if (this.f500a == null) goto L8;
        if (m530a() == false) goto L8;
        r3.a(a);
        r3.a(this.f500a);
        r3.b();
    L8:
        if (this.f499a == null) goto L13;
        if (b() == false) goto L13;
        r3.a(b);
        this.f499a.b(r3);
        r3.b();
    L13:
        if (this.f502b == null) goto L16;
        r3.a(c);
        r3.a(this.f502b);
        r3.b();
    L16:
        if (this.f503c == null) goto L18;
        r3.a(d);
        r3.a(this.f503c);
        r3.b();
    L18:
        r3.a(e);
        r3.a(this.f498a);
        r3.b();
        if (this.f504d == null) goto L24;
        if (f() == false) goto L24;
        r3.a(f);
        r3.a(this.f504d);
        r3.b();
    L24:
        if (this.f505e != null) goto L26;
    L28:
        r3.c();
        r3.mo575a();
        return;
    L26:
        if (g() == false) goto L28;
        r3.a(g);
        r3.a(this.f505e);
        r3.b();
        goto L28
    }

    public boolean b() {
        if (this.f499a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean c() {
        if (this.f502b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dw) r1);
    }

    public boolean d() {
        if (this.f503c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.f501a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dw) == true) goto L8;
        return false;
    L8:
        return m531a((dw) r3);
    }

    public boolean f() {
        if (this.f504d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f505e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean r2 = false;
        if (m530a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f500a;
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
        dk r4 = this.f499a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f502b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f503c;
        if (r6 != null) goto L28;
        r0.append("null");
    L29:
        r0.append(", ");
        r0.append("errorCode:");
        r0.append(this.f498a);
        if (f() == false) goto L36;
        r0.append(", ");
        r0.append("reason:");
        String r7 = this.f504d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (g() == false) goto L41;
        r0.append(", ");
        r0.append("category:");
        String r8 = this.f505e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L41
    L40:
        r0.append(r8);
    L41:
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
