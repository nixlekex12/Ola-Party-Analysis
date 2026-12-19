package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dg implements ef<dg, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f299a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f300a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f301a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f302a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f303a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f304a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f305b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f306b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f307c;

    static {
        f299a = new eu("OnlineConfigItem");
        a = new em("", (byte) 8, 1);
        b = new em("", (byte) 8, 2);
        c = new em("", (byte) 2, 3);
        d = new em("", (byte) 8, 4);
        e = new em("", (byte) 10, 5);
        f = new em("", (byte) 11, 6);
        g = new em("", (byte) 2, 7);
    }

    public dg() {
        this.f303a = new BitSet(6);
    }

    public int a() {
        return this.f300a;
    }

    public int a(dg r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m452a()).compareTo(Boolean.valueOf(r5.m452a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m452a() == false) goto L14;
        int r1 = eg.a(this.f300a, r5.f300a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m454b()).compareTo(Boolean.valueOf(r5.m454b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m454b() == false) goto L22;
        int r3 = eg.a(this.f305b, r5.f305b);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m455c()).compareTo(Boolean.valueOf(r5.m455c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m455c() == false) goto L30;
        int r6 = eg.a(this.f304a, r5.f304a);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f307c, r5.f307c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f301a, r5.f301a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f302a, r5.f302a);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (h() == false) goto L62;
        int r14 = eg.a(this.f306b, r5.f306b);
        if (r14 == 0) goto L64;
        return r14;
    L64:
        return 0;
    L62:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m449a() {
        return this.f301a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m450a() {
        return this.f302a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m451a() {
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r6) {
        r6.mo571a();
    L3:
        em r0 = r6.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L13;
            case 7: goto L10;
            default: goto L9;
        };
    L9:
        es.a(r6, r1);
    L26:
        r6.g();
        goto L3
    L10:
        if (r1 != 2) goto L9;
        this.f306b = r6.mo577a();
        f(true);
        goto L26
    L18:
        if (r1 != 8) goto L9;
        this.f307c = r6.mo565a();
        d(true);
        goto L26
    L20:
        if (r1 != 2) goto L9;
        this.f304a = r6.mo577a();
        c(true);
        goto L26
    L22:
        if (r1 != 8) goto L9;
        this.f305b = r6.mo565a();
        b(true);
        goto L26
    L24:
        if (r1 != 8) goto L9;
        this.f300a = r6.mo565a();
        a(true);
        goto L26
    L13:
        if (r1 != 11) goto L9;
        this.f302a = r6.mo572a();
        goto L26
    L16:
        if (r1 != 10) goto L9;
        this.f301a = r6.mo566a();
        e(true);
        goto L26
    L5:
        r6.f();
        m451a();
    }

    public void a(boolean r3) {
        this.f303a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m452a() {
        return this.f303a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m453a(dg r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m452a();
        boolean r2 = r7.m452a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m454b();
        boolean r4 = r7.m454b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m455c();
        boolean r6 = r7.m455c();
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
        boolean r14 = h();
        boolean r15 = r7.h();
        if (r14 == true) goto L62;
        if (r15 == true) goto L62;
        return true;
    L62:
        if (r14 == false) goto L70;
        if (r15 == false) goto L70;
        if (this.f306b == r7.f306b) goto L71;
        return false;
    L71:
        return true;
    L70:
        return false;
    L53:
        if (r12 == false) goto L70;
        if (r13 == false) goto L70;
        if (this.f302a.equals(r7.f302a) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L70;
        if (r11 == false) goto L70;
        if (this.f301a == r7.f301a) goto L50;
        return false;
    L35:
        if (r8 == false) goto L70;
        if (r9 == false) goto L70;
        if (this.f307c == r7.f307c) goto L41;
        return false;
    L26:
        if (r5 == false) goto L70;
        if (r6 == false) goto L70;
        if (this.f304a == r7.f304a) goto L32;
        return false;
    L17:
        if (r3 == false) goto L70;
        if (r4 == false) goto L70;
        if (this.f305b == r7.f305b) goto L23;
        return false;
    L8:
        if (r1 == false) goto L70;
        if (r2 == false) goto L70;
        if (this.f300a == r7.f300a) goto L14;
        return false;
    }

    public int b() {
        return this.f305b;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        m451a();
        r3.a(f299a);
        if (m452a() == false) goto L6;
        r3.a(a);
        r3.mo576a(this.f300a);
        r3.b();
    L6:
        if (m454b() == false) goto L9;
        r3.a(b);
        r3.mo576a(this.f305b);
        r3.b();
    L9:
        if (m455c() == false) goto L12;
        r3.a(c);
        r3.a(this.f304a);
        r3.b();
    L12:
        if (d() == false) goto L15;
        r3.a(d);
        r3.mo576a(this.f307c);
        r3.b();
    L15:
        if (e() == false) goto L18;
        r3.a(e);
        r3.a(this.f301a);
        r3.b();
    L18:
        if (this.f302a == null) goto L23;
        if (f() == false) goto L23;
        r3.a(f);
        r3.a(this.f302a);
        r3.b();
    L23:
        if (h() == false) goto L25;
        r3.a(g);
        r3.a(this.f306b);
        r3.b();
    L25:
        r3.c();
        r3.mo575a();
    }

    public void b(boolean r3) {
        this.f303a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m454b() {
        return this.f303a.get(1);
    }

    public int c() {
        return this.f307c;
    }

    public void c(boolean r3) {
        this.f303a.set(2, r3);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m455c() {
        return this.f303a.get(2);
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dg) r1);
    }

    public void d(boolean r3) {
        this.f303a.set(3, r3);
    }

    public boolean d() {
        return this.f303a.get(3);
    }

    public void e(boolean r3) {
        this.f303a.set(4, r3);
    }

    public boolean e() {
        return this.f303a.get(4);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dg) == true) goto L8;
        return false;
    L8:
        return m453a((dg) r3);
    }

    public void f(boolean r3) {
        this.f303a.set(5, r3);
    }

    public boolean f() {
        if (this.f302a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        return this.f306b;
    }

    public boolean h() {
        return this.f303a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("OnlineConfigItem(");
        boolean r2 = false;
        if (m452a() == false) goto L5;
        r0.append("key:");
        r0.append(this.f300a);
        boolean r1 = false;
    L7:
        if (m454b() == false) goto L12;
        if (r1 == true) goto L10;
        r0.append(", ");
    L10:
        r0.append("type:");
        r0.append(this.f305b);
        r1 = false;
    L12:
        if (m455c() == false) goto L17;
        if (r1 == true) goto L15;
        r0.append(", ");
    L15:
        r0.append("clear:");
        r0.append(this.f304a);
        r1 = false;
    L17:
        if (d() == false) goto L22;
        if (r1 == true) goto L20;
        r0.append(", ");
    L20:
        r0.append("intValue:");
        r0.append(this.f307c);
        r1 = false;
    L22:
        if (e() == false) goto L27;
        if (r1 == true) goto L25;
        r0.append(", ");
    L25:
        r0.append("longValue:");
        r0.append(this.f301a);
        r1 = false;
    L27:
        if (f() == false) goto L34;
        if (r1 == true) goto L30;
        r0.append(", ");
    L30:
        r0.append("stringValue:");
        String r3 = this.f302a;
        if (r3 != null) goto L33;
        r3 = "null";
    L33:
        r0.append(r3);
    L36:
        if (h() == false) goto L40;
        if (r2 == true) goto L39;
        r0.append(", ");
    L39:
        r0.append("boolValue:");
        r0.append(this.f306b);
    L40:
        r0.append(")");
        return r0.toString();
    L34:
        r2 = r1;
        goto L36
    L5:
        r1 = true;
        goto L7
    }
}
