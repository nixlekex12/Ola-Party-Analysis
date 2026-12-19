package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class eb implements ef<eb, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f554a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;
    private static final em h = null;
    private static final em i = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f555a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f556a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f557a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f558a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f559b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f560b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f561c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f562c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f563d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f564e;

    static {
        f554a = new eu("XmPushActionUnRegistrationResult");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 10, 6);
        f = new em("", (byte) 11, 7);
        g = new em("", (byte) 11, 8);
        h = new em("", (byte) 10, 9);
        i = new em("", (byte) 10, 10);
    }

    public eb() {
        this.f558a = new BitSet(3);
    }

    public int a(eb r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m553a()).compareTo(Boolean.valueOf(r5.m553a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m553a() == false) goto L14;
        int r1 = eg.a(this.f557a, r5.f557a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r5.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r3 = eg.a(this.f556a, r5.f556a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f560b, r5.f560b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f562c, r5.f562c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f555a, r5.f555a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f563d, r5.f563d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f564e, r5.f564e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f559b, r5.f559b);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f561c, r5.f561c);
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
        return this.f564e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m552a() {
        if (this.f560b == null) goto L10;
        if (this.f562c == null) goto L8;
        return;
    L8:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L10:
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
            case 1: goto L31;
            case 2: goto L29;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L13;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            default: goto L13;
        };
    L13:
        es.a(r6, r1);
    L33:
        r6.g();
        goto L3
    L14:
        if (r1 != 10) goto L13;
        this.f561c = r6.mo566a();
        c(true);
        goto L33
    L16:
        if (r1 != 10) goto L13;
        this.f559b = r6.mo566a();
        b(true);
        goto L33
    L18:
        if (r1 != 11) goto L13;
        this.f564e = r6.mo572a();
        goto L33
    L20:
        if (r1 != 11) goto L13;
        this.f563d = r6.mo572a();
        goto L33
    L22:
        if (r1 != 10) goto L13;
        this.f555a = r6.mo566a();
        a(true);
        goto L33
    L24:
        if (r1 != 11) goto L13;
        this.f562c = r6.mo572a();
        goto L33
    L26:
        if (r1 != 11) goto L13;
        this.f560b = r6.mo572a();
        goto L33
    L31:
        if (r1 != 11) goto L13;
        this.f557a = r6.mo572a();
        goto L33
    L29:
        if (r1 != 12) goto L13;
        dk r2 = new dk();
        this.f556a = r2;
        r2.a(r6);
        goto L33
    L5:
        r6.f();
        if (e() == false) goto L10;
        m552a();
        return;
    L10:
        throw new eq("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f558a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m553a() {
        if (this.f557a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m554a(eb r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m553a();
        boolean r2 = r7.m553a();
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
        if (this.f555a == r7.f555a) goto L44;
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
        return true;
    L74:
        if (r16 == false) goto L82;
        if (r17 == false) goto L82;
        if (this.f561c == r7.f561c) goto L83;
        return false;
    L83:
        return true;
    L82:
        return false;
    L65:
        if (r14 == false) goto L82;
        if (r15 == false) goto L82;
        if (this.f559b == r7.f559b) goto L71;
        return false;
    L56:
        if (r12 == false) goto L82;
        if (r13 == false) goto L82;
        if (this.f564e.equals(r7.f564e) == true) goto L62;
        return false;
    L47:
        if (r10 == false) goto L82;
        if (r11 == false) goto L82;
        if (this.f563d.equals(r7.f563d) == true) goto L53;
        return false;
    L35:
        if (r8 == false) goto L82;
        if (r9 == false) goto L82;
        if (this.f562c.equals(r7.f562c) == true) goto L42;
        return false;
    L26:
        if (r5 == false) goto L82;
        if (r6 == false) goto L82;
        if (this.f560b.equals(r7.f560b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L82;
        if (r4 == false) goto L82;
        if (this.f556a.m476a(r7.f556a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L82;
        if (r2 == false) goto L82;
        if (this.f557a.equals(r7.f557a) == true) goto L14;
        return false;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        m552a();
        r3.a(f554a);
        if (this.f557a == null) goto L8;
        if (m553a() == false) goto L8;
        r3.a(a);
        r3.a(this.f557a);
        r3.b();
    L8:
        if (this.f556a == null) goto L13;
        if (b() == false) goto L13;
        r3.a(b);
        this.f556a.b(r3);
        r3.b();
    L13:
        if (this.f560b == null) goto L16;
        r3.a(c);
        r3.a(this.f560b);
        r3.b();
    L16:
        if (this.f562c == null) goto L18;
        r3.a(d);
        r3.a(this.f562c);
        r3.b();
    L18:
        r3.a(e);
        r3.a(this.f555a);
        r3.b();
        if (this.f563d == null) goto L24;
        if (f() == false) goto L24;
        r3.a(f);
        r3.a(this.f563d);
        r3.b();
    L24:
        if (this.f564e == null) goto L29;
        if (g() == false) goto L29;
        r3.a(g);
        r3.a(this.f564e);
        r3.b();
    L29:
        if (h() == false) goto L32;
        r3.a(h);
        r3.a(this.f559b);
        r3.b();
    L32:
        if (i() == false) goto L34;
        r3.a(i);
        r3.a(this.f561c);
        r3.b();
    L34:
        r3.c();
        r3.mo575a();
    }

    public void b(boolean r3) {
        this.f558a.set(1, r3);
    }

    public boolean b() {
        if (this.f556a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void c(boolean r3) {
        this.f558a.set(2, r3);
    }

    public boolean c() {
        if (this.f560b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((eb) r1);
    }

    public boolean d() {
        if (this.f562c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.f558a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof eb) == true) goto L8;
        return false;
    L8:
        return m554a((eb) r3);
    }

    public boolean f() {
        if (this.f563d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f564e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        return this.f558a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f558a.get(2);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean r2 = false;
        if (m553a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f557a;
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
        dk r4 = this.f556a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f560b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f562c;
        if (r6 != null) goto L28;
        r0.append("null");
    L29:
        r0.append(", ");
        r0.append("errorCode:");
        r0.append(this.f555a);
        if (f() == false) goto L36;
        r0.append(", ");
        r0.append("reason:");
        String r7 = this.f563d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (g() == false) goto L42;
        r0.append(", ");
        r0.append("packageName:");
        String r8 = this.f564e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L42
    L40:
        r0.append(r8);
    L42:
        if (h() == false) goto L45;
        r0.append(", ");
        r0.append("unRegisteredAt:");
        r0.append(this.f559b);
    L45:
        if (i() == false) goto L47;
        r0.append(", ");
        r0.append("costTime:");
        r0.append(this.f561c);
    L47:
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
