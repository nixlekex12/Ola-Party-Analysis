package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dq implements ef<dq, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f415a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;
    private static final em h = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cz f416a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public di f417a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f418a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f419a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f420a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f421a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f422a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f423b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f424b;

    static {
        f415a = new eu("XmPushActionContainer");
        a = new em("", (byte) 8, 1);
        b = new em("", (byte) 2, 2);
        c = new em("", (byte) 2, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 11, 6);
        g = new em("", (byte) 12, 7);
        h = new em("", (byte) 12, 8);
    }

    public dq() {
        this.f421a = new BitSet(2);
        this.f422a = true;
        this.f424b = true;
    }

    public int a(dq r3) {
        if (getClass().equals(r3.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m499a()).compareTo(Boolean.valueOf(r3.m499a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m499a() == false) goto L14;
        int r1 = eg.a(this.f416a, r3.f416a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r3.c()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (c() == false) goto L22;
        int r4 = eg.a(this.f422a, r3.f422a);
        if (r4 == 0) goto L22;
        return r4;
    L22:
        int r5 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r3.d()));
        if (r5 == 0) goto L26;
        return r5;
    L26:
        if (d() == false) goto L30;
        int r6 = eg.a(this.f424b, r3.f424b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r3.e()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (e() == false) goto L38;
        int r8 = eg.a(this.f420a, r3.f420a);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r3.f()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (f() == false) goto L46;
        int r10 = eg.a(this.f419a, r3.f419a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r3.g()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (g() == false) goto L54;
        int r12 = eg.a(this.f423b, r3.f423b);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r3.h()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (h() == false) goto L62;
        int r14 = eg.a(this.f418a, r3.f418a);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r3.i()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (i() == false) goto L70;
        int r16 = eg.a(this.f417a, r3.f417a);
        if (r16 == 0) goto L72;
        return r16;
    L72:
        return 0;
    L70:
        return 0;
    L5:
        return getClass().getName().compareTo(r3.getClass().getName());
    }

    public cz a() {
        return this.f416a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public di m495a() {
        return this.f417a;
    }

    public dq a(cz r1) {
        this.f416a = r1;
        return this;
    }

    public dq a(di r1) {
        this.f417a = r1;
        return this;
    }

    public dq a(dk r1) {
        this.f418a = r1;
        return this;
    }

    public dq a(String r1) {
        this.f419a = r1;
        return this;
    }

    public dq a(ByteBuffer r1) {
        this.f420a = r1;
        return this;
    }

    public dq a(boolean r1) {
        this.f422a = r1;
        m498a(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m496a() {
        return this.f419a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m497a() {
        if (this.f416a == null) goto L14;
        if (this.f420a == null) goto L12;
        if (this.f418a == null) goto L10;
        return;
    L10:
        throw new eq("Required field 'target' was not present! Struct: " + toString());
    L12:
        throw new eq("Required field 'pushAction' was not present! Struct: " + toString());
    L14:
        throw new eq("Required field 'action' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r7) {
        r7.mo571a();
    L3:
        em r0 = r7.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        switch(r0.f595a) {
            case 1: goto L33;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L24;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            default: goto L17;
        };
    L17:
        es.a(r7, r1);
    L35:
        r7.g();
        goto L3
    L18:
        if (r1 != 12) goto L17;
        di r2 = new di();
        this.f417a = r2;
        r2.a(r7);
        goto L35
    L20:
        if (r1 != 12) goto L17;
        dk r3 = new dk();
        this.f418a = r3;
        r3.a(r7);
        goto L35
    L22:
        if (r1 != 11) goto L17;
        this.f423b = r7.mo572a();
        goto L35
    L24:
        if (r1 != 11) goto L17;
        this.f419a = r7.mo572a();
        goto L35
    L26:
        if (r1 != 11) goto L17;
        this.f420a = r7.mo573a();
        goto L35
    L28:
        if (r1 != 2) goto L17;
        this.f424b = r7.mo577a();
        m502b(true);
        goto L35
    L30:
        if (r1 != 2) goto L17;
        this.f422a = r7.mo577a();
        m498a(true);
        goto L35
    L33:
        if (r1 != 8) goto L17;
        this.f416a = cz.a(r7.mo565a());
        goto L35
    L5:
        r7.f();
        if (c() == false) goto L14;
        if (d() == false) goto L12;
        m497a();
        return;
    L12:
        throw new eq("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
    L14:
        throw new eq("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m498a(boolean r3) {
        this.f421a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m499a() {
        if (this.f416a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m500a(dq r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        boolean r1 = m499a();
        boolean r2 = r4.m499a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L15:
        if (this.f422a == r4.f422a) goto L18;
        return false;
    L18:
        if (this.f424b == r4.f424b) goto L20;
        return false;
    L20:
        boolean r3 = e();
        boolean r5 = r4.e();
        if (r3 == true) goto L23;
        if (r5 == true) goto L23;
    L29:
        boolean r6 = f();
        boolean r7 = r4.f();
        if (r6 == true) goto L32;
        if (r7 == true) goto L32;
    L38:
        boolean r8 = g();
        boolean r9 = r4.g();
        if (r8 == true) goto L41;
        if (r9 == true) goto L41;
    L47:
        boolean r10 = h();
        boolean r11 = r4.h();
        if (r10 == true) goto L50;
        if (r11 == true) goto L50;
    L56:
        boolean r12 = i();
        boolean r13 = r4.i();
        if (r12 == true) goto L59;
        if (r13 == true) goto L59;
        return true;
    L59:
        if (r12 == false) goto L67;
        if (r13 == false) goto L67;
        if (this.f417a.m468a(r4.f417a) == true) goto L68;
        return false;
    L68:
        return true;
    L67:
        return false;
    L50:
        if (r10 == false) goto L67;
        if (r11 == false) goto L67;
        if (this.f418a.m476a(r4.f418a) == true) goto L56;
        return false;
    L41:
        if (r8 == false) goto L67;
        if (r9 == false) goto L67;
        if (this.f423b.equals(r4.f423b) == true) goto L47;
        return false;
    L32:
        if (r6 == false) goto L67;
        if (r7 == false) goto L67;
        if (this.f419a.equals(r4.f419a) == true) goto L38;
        return false;
    L23:
        if (r3 == false) goto L67;
        if (r5 == false) goto L67;
        if (this.f420a.equals(r4.f420a) == true) goto L29;
        return false;
    L8:
        if (r1 == false) goto L67;
        if (r2 == false) goto L67;
        if (this.f416a.equals(r4.f416a) == true) goto L15;
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m501a() {
        a(eg.a(this.f420a));
        return this.f420a.array();
    }

    public dq b(String r1) {
        this.f423b = r1;
        return this;
    }

    public dq b(boolean r1) {
        this.f424b = r1;
        m502b(true);
        return this;
    }

    public String b() {
        return this.f423b;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r2) {
        m497a();
        r2.a(f415a);
        if (this.f416a == null) goto L5;
        r2.a(a);
        r2.mo576a(this.f416a.a());
        r2.b();
    L5:
        r2.a(b);
        r2.a(this.f422a);
        r2.b();
        r2.a(c);
        r2.a(this.f424b);
        r2.b();
        if (this.f420a == null) goto L9;
        r2.a(d);
        r2.a(this.f420a);
        r2.b();
    L9:
        if (this.f419a == null) goto L14;
        if (f() == false) goto L14;
        r2.a(e);
        r2.a(this.f419a);
        r2.b();
    L14:
        if (this.f423b == null) goto L19;
        if (g() == false) goto L19;
        r2.a(f);
        r2.a(this.f423b);
        r2.b();
    L19:
        if (this.f418a == null) goto L22;
        r2.a(g);
        this.f418a.b(r2);
        r2.b();
    L22:
        if (this.f417a != null) goto L24;
    L26:
        r2.c();
        r2.mo575a();
        return;
    L24:
        if (i() == false) goto L26;
        r2.a(h);
        this.f417a.b(r2);
        r2.b();
        goto L26
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m502b(boolean r3) {
        this.f421a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m503b() {
        return this.f422a;
    }

    public boolean c() {
        return this.f421a.get(0);
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dq) r1);
    }

    public boolean d() {
        return this.f421a.get(1);
    }

    public boolean e() {
        if (this.f420a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dq) == true) goto L8;
        return false;
    L8:
        return m500a((dq) r3);
    }

    public boolean f() {
        if (this.f419a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f423b == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f418a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f417a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionContainer(");
        r0.append("action:");
        cz r1 = this.f416a;
        if (r1 != null) goto L5;
        r0.append("null");
    L6:
        r0.append(", ");
        r0.append("encryptAction:");
        r0.append(this.f422a);
        r0.append(", ");
        r0.append("isRequest:");
        r0.append(this.f424b);
        if (f() == false) goto L13;
        r0.append(", ");
        r0.append("appid:");
        String r3 = this.f419a;
        if (r3 != null) goto L11;
        r0.append("null");
        goto L13
    L11:
        r0.append(r3);
    L13:
        if (g() == false) goto L18;
        r0.append(", ");
        r0.append("packageName:");
        String r4 = this.f423b;
        if (r4 != null) goto L17;
        r0.append("null");
        goto L18
    L17:
        r0.append(r4);
    L18:
        r0.append(", ");
        r0.append("target:");
        dk r5 = this.f418a;
        if (r5 != null) goto L21;
        r0.append("null");
    L23:
        if (i() == false) goto L28;
        r0.append(", ");
        r0.append("metaInfo:");
        di r2 = this.f417a;
        if (r2 != null) goto L27;
        r0.append("null");
        goto L28
    L27:
        r0.append(r2);
    L28:
        r0.append(")");
        return r0.toString();
    L21:
        r0.append(r5);
        goto L23
    L5:
        r0.append(r1);
        goto L6
    }
}
