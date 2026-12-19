package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ec implements ef<ec, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f565a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;
    private static final em h = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f566a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f567a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f568a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f569b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f570c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f571d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f572e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f573f;

    static {
        f565a = new eu("XmPushActionUnSubscription");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 11, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 15, 8);
    }

    public ec() {
    }

    public int a(ec r3) {
        if (getClass().equals(r3.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m555a()).compareTo(Boolean.valueOf(r3.m555a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m555a() == false) goto L14;
        int r1 = eg.a(this.f567a, r3.f567a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r3.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r4 = eg.a(this.f566a, r3.f566a);
        if (r4 == 0) goto L22;
        return r4;
    L22:
        int r5 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r3.c()));
        if (r5 == 0) goto L26;
        return r5;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f569b, r3.f569b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r3.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f570c, r3.f570c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r3.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f571d, r3.f571d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r3.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f572e, r3.f572e);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r3.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f573f, r3.f573f);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r3.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f568a, r3.f568a);
        if (r16 == 0) goto L72;
        return r16;
    L72:
        return 0;
    L70:
        return 0;
    L5:
        return getClass().getName().compareTo(r3.getClass().getName());
    }

    public ec a(String r1) {
        this.f569b = r1;
        return this;
    }

    public void a() {
        if (this.f569b == null) goto L14;
        if (this.f570c == null) goto L12;
        if (this.f571d == null) goto L10;
        return;
    L10:
        throw new eq("Required field 'topic' was not present! Struct: " + toString());
    L12:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L14:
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
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L21;
            case 6: goto L19;
            case 7: goto L17;
            case 8: goto L11;
            default: goto L9;
        };
    L9:
        es.a(r5, r1);
    L32:
        r5.g();
        goto L3
    L17:
        if (r1 != 11) goto L9;
        this.f573f = r5.mo572a();
        goto L32
    L19:
        if (r1 != 11) goto L9;
        this.f572e = r5.mo572a();
        goto L32
    L21:
        if (r1 != 11) goto L9;
        this.f571d = r5.mo572a();
        goto L32
    L23:
        if (r1 != 11) goto L9;
        this.f570c = r5.mo572a();
        goto L32
    L25:
        if (r1 != 11) goto L9;
        this.f569b = r5.mo572a();
        goto L32
    L30:
        if (r1 != 11) goto L9;
        this.f567a = r5.mo572a();
        goto L32
    L11:
        if (r1 != 15) goto L9;
        en r2 = r5.mo568a();
        this.f568a = new ArrayList(r2.f596a);
        int r3 = 0;
    L14:
        if (r3 >= r2.f596a) goto L16;
        String r4 = r5.mo572a();
        this.f568a.add(r4);
        r3 = r3 + 1;
        goto L14
    L16:
        r5.i();
        goto L32
    L28:
        if (r1 != 12) goto L9;
        dk r6 = new dk();
        this.f566a = r6;
        r6.a(r5);
        goto L32
    L5:
        r5.f();
        a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m555a() {
        if (this.f567a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m556a(ec r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        boolean r1 = m555a();
        boolean r2 = r4.m555a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = b();
        boolean r5 = r4.b();
        if (r3 == true) goto L17;
        if (r5 == true) goto L17;
    L23:
        boolean r6 = c();
        boolean r7 = r4.c();
        if (r6 == true) goto L26;
        if (r7 == true) goto L26;
    L32:
        boolean r8 = d();
        boolean r9 = r4.d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L41:
        boolean r10 = e();
        boolean r11 = r4.e();
        if (r10 == true) goto L44;
        if (r11 == true) goto L44;
    L50:
        boolean r12 = f();
        boolean r13 = r4.f();
        if (r12 == true) goto L53;
        if (r13 == true) goto L53;
    L59:
        boolean r14 = g();
        boolean r15 = r4.g();
        if (r14 == true) goto L62;
        if (r15 == true) goto L62;
    L68:
        boolean r16 = h();
        boolean r17 = r4.h();
        if (r16 == true) goto L71;
        if (r17 == true) goto L71;
        return true;
    L71:
        if (r16 == false) goto L79;
        if (r17 == false) goto L79;
        if (this.f568a.equals(r4.f568a) == true) goto L80;
        return false;
    L80:
        return true;
    L79:
        return false;
    L62:
        if (r14 == false) goto L79;
        if (r15 == false) goto L79;
        if (this.f573f.equals(r4.f573f) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L79;
        if (r13 == false) goto L79;
        if (this.f572e.equals(r4.f572e) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L79;
        if (r11 == false) goto L79;
        if (this.f571d.equals(r4.f571d) == true) goto L50;
        return false;
    L35:
        if (r8 == false) goto L79;
        if (r9 == false) goto L79;
        if (this.f570c.equals(r4.f570c) == true) goto L41;
        return false;
    L26:
        if (r6 == false) goto L79;
        if (r7 == false) goto L79;
        if (this.f569b.equals(r4.f569b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L79;
        if (r5 == false) goto L79;
        if (this.f566a.m476a(r4.f566a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L79;
        if (r2 == false) goto L79;
        if (this.f567a.equals(r4.f567a) == true) goto L14;
        return false;
    }

    public ec b(String r1) {
        this.f570c = r1;
        return this;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        a();
        r4.a(f565a);
        if (this.f567a == null) goto L8;
        if (m555a() == false) goto L8;
        r4.a(a);
        r4.a(this.f567a);
        r4.b();
    L8:
        if (this.f566a == null) goto L13;
        if (b() == false) goto L13;
        r4.a(b);
        this.f566a.b(r4);
        r4.b();
    L13:
        if (this.f569b == null) goto L16;
        r4.a(c);
        r4.a(this.f569b);
        r4.b();
    L16:
        if (this.f570c == null) goto L19;
        r4.a(d);
        r4.a(this.f570c);
        r4.b();
    L19:
        if (this.f571d == null) goto L22;
        r4.a(e);
        r4.a(this.f571d);
        r4.b();
    L22:
        if (this.f572e == null) goto L27;
        if (f() == false) goto L27;
        r4.a(f);
        r4.a(this.f572e);
        r4.b();
    L27:
        if (this.f573f == null) goto L32;
        if (g() == false) goto L32;
        r4.a(g);
        r4.a(this.f573f);
        r4.b();
    L32:
        if (this.f568a != null) goto L34;
    L40:
        r4.c();
        r4.mo575a();
        return;
    L34:
        if (h() == false) goto L40;
        r4.a(h);
        r4.a(new en((byte) 11, this.f568a.size()));
        Iterator<String> r0 = this.f568a.iterator();
    L37:
        if (r0.hasNext() == false) goto L39;
        r4.a(r0.next());
        goto L37
    L39:
        r4.e();
        r4.b();
        goto L40
    }

    public boolean b() {
        if (this.f566a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public ec c(String r1) {
        this.f571d = r1;
        return this;
    }

    public boolean c() {
        if (this.f569b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((ec) r1);
    }

    public ec d(String r1) {
        this.f572e = r1;
        return this;
    }

    public boolean d() {
        if (this.f570c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public ec e(String r1) {
        this.f573f = r1;
        return this;
    }

    public boolean e() {
        if (this.f571d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof ec) == true) goto L8;
        return false;
    L8:
        return m556a((ec) r3);
    }

    public boolean f() {
        if (this.f572e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f573f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f568a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionUnSubscription(");
        boolean r2 = false;
        if (m555a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f567a;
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
        dk r4 = this.f566a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f569b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f570c;
        if (r6 != null) goto L28;
        r0.append("null");
    L29:
        r0.append(", ");
        r0.append("topic:");
        String r7 = this.f571d;
        if (r7 != null) goto L32;
        r0.append("null");
    L34:
        if (f() == false) goto L40;
        r0.append(", ");
        r0.append("packageName:");
        String r8 = this.f572e;
        if (r8 != null) goto L38;
        r0.append("null");
        goto L40
    L38:
        r0.append(r8);
    L40:
        if (g() == false) goto L46;
        r0.append(", ");
        r0.append("category:");
        String r9 = this.f573f;
        if (r9 != null) goto L44;
        r0.append("null");
        goto L46
    L44:
        r0.append(r9);
    L46:
        if (h() == false) goto L51;
        r0.append(", ");
        r0.append("aliases:");
        List<String> r10 = this.f568a;
        if (r10 != null) goto L50;
        r0.append("null");
        goto L51
    L50:
        r0.append(r10);
    L51:
        r0.append(")");
        return r0.toString();
    L32:
        r0.append(r7);
        goto L34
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
