package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public class Cdo implements ef<Cdo, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f391a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;
    private static final em g = null;
    private static final em h = null;
    private static final em i = null;
    private static final em j = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f392a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f393a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f394a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f395a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f396a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f397a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f398b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f399b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f400c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f401d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f402e;

    static {
        f391a = new eu("XmPushActionCommand");
        a = new em("", (byte) 12, 2);
        b = new em("", (byte) 11, 3);
        c = new em("", (byte) 11, 4);
        d = new em("", (byte) 11, 5);
        e = new em("", (byte) 15, 6);
        f = new em("", (byte) 11, 7);
        g = new em("", (byte) 11, 9);
        h = new em("", (byte) 2, 10);
        i = new em("", (byte) 2, 11);
        j = new em("", (byte) 10, 12);
    }

    public Cdo() {
        this.f395a = new BitSet(3);
        this.f397a = false;
        this.f399b = true;
    }

    public int a(Cdo r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m487a()).compareTo(Boolean.valueOf(r5.m487a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m487a() == false) goto L14;
        int r1 = eg.a(this.f393a, r5.f393a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r5.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r3 = eg.a(this.f394a, r5.f394a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f398b, r5.f398b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f400c, r5.f400c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f396a, r5.f396a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f401d, r5.f401d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f402e, r5.f402e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f397a, r5.f397a);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f399b, r5.f399b);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f392a, r5.f392a);
        if (r20 == 0) goto L88;
        return r20;
    L88:
        return 0;
    L86:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public Cdo a(String r1) {
        this.f394a = r1;
        return this;
    }

    public void a() {
        if (this.f394a == null) goto L14;
        if (this.f398b == null) goto L12;
        if (this.f400c == null) goto L10;
        return;
    L10:
        throw new eq("Required field 'cmdName' was not present! Struct: " + toString());
    L12:
        throw new eq("Required field 'appId' was not present! Struct: " + toString());
    L14:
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
            case 2: goto L35;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L22;
            case 7: goto L19;
            case 8: goto L9;
            case 9: goto L17;
            case 10: goto L15;
            case 11: goto L13;
            case 12: goto L11;
            default: goto L9;
        };
    L9:
        es.a(r6, r1);
    L37:
        r6.g();
        goto L3
    L13:
        if (r1 != 2) goto L9;
        this.f399b = r6.mo577a();
        b(true);
        goto L37
    L15:
        if (r1 != 2) goto L9;
        this.f397a = r6.mo577a();
        a(true);
        goto L37
    L17:
        if (r1 != 11) goto L9;
        this.f402e = r6.mo572a();
        goto L37
    L19:
        if (r1 != 11) goto L9;
        this.f401d = r6.mo572a();
        goto L37
    L28:
        if (r1 != 11) goto L9;
        this.f400c = r6.mo572a();
        goto L37
    L30:
        if (r1 != 11) goto L9;
        this.f398b = r6.mo572a();
        goto L37
    L32:
        if (r1 != 11) goto L9;
        this.f394a = r6.mo572a();
        goto L37
    L11:
        if (r1 != 10) goto L9;
        this.f392a = r6.mo566a();
        c(true);
        goto L37
    L22:
        if (r1 != 15) goto L9;
        en r2 = r6.mo568a();
        this.f396a = new ArrayList(r2.f596a);
        int r3 = 0;
    L25:
        if (r3 >= r2.f596a) goto L27;
        String r4 = r6.mo572a();
        this.f396a.add(r4);
        r3 = r3 + 1;
        goto L25
    L27:
        r6.i();
        goto L37
    L35:
        if (r1 != 12) goto L9;
        dk r5 = new dk();
        this.f393a = r5;
        r5.a(r6);
        goto L37
    L5:
        r6.f();
        a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m486a(String r2) {
        if (this.f396a != null) goto L5;
        this.f396a = new ArrayList();
    L5:
        this.f396a.add(r2);
    }

    public void a(boolean r3) {
        this.f395a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m487a() {
        if (this.f393a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m488a(Cdo r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        boolean r1 = m487a();
        boolean r2 = r6.m487a();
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
        return true;
    L89:
        if (r20 == false) goto L97;
        if (r21 == false) goto L97;
        if (this.f392a == r6.f392a) goto L98;
        return false;
    L98:
        return true;
    L97:
        return false;
    L80:
        if (r18 == false) goto L97;
        if (r19 == false) goto L97;
        if (this.f399b == r6.f399b) goto L86;
        return false;
    L71:
        if (r16 == false) goto L97;
        if (r17 == false) goto L97;
        if (this.f397a == r6.f397a) goto L77;
        return false;
    L62:
        if (r14 == false) goto L97;
        if (r15 == false) goto L97;
        if (this.f402e.equals(r6.f402e) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L97;
        if (r13 == false) goto L97;
        if (this.f401d.equals(r6.f401d) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L97;
        if (r11 == false) goto L97;
        if (this.f396a.equals(r6.f396a) == true) goto L50;
        return false;
    L35:
        if (r8 == false) goto L97;
        if (r9 == false) goto L97;
        if (this.f400c.equals(r6.f400c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L97;
        if (r7 == false) goto L97;
        if (this.f398b.equals(r6.f398b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L97;
        if (r4 == false) goto L97;
        if (this.f394a.equals(r6.f394a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L97;
        if (r2 == false) goto L97;
        if (this.f393a.m476a(r6.f393a) == true) goto L14;
        return false;
    }

    public Cdo b(String r1) {
        this.f398b = r1;
        return this;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        a();
        r4.a(f391a);
        if (this.f393a == null) goto L8;
        if (m487a() == false) goto L8;
        r4.a(a);
        this.f393a.b(r4);
        r4.b();
    L8:
        if (this.f394a == null) goto L11;
        r4.a(b);
        r4.a(this.f394a);
        r4.b();
    L11:
        if (this.f398b == null) goto L14;
        r4.a(c);
        r4.a(this.f398b);
        r4.b();
    L14:
        if (this.f400c == null) goto L17;
        r4.a(d);
        r4.a(this.f400c);
        r4.b();
    L17:
        if (this.f396a == null) goto L26;
        if (e() == false) goto L26;
        r4.a(e);
        r4.a(new en((byte) 11, this.f396a.size()));
        Iterator<String> r0 = this.f396a.iterator();
    L22:
        if (r0.hasNext() == false) goto L24;
        r4.a(r0.next());
        goto L22
    L24:
        r4.e();
        r4.b();
    L26:
        if (this.f401d == null) goto L31;
        if (f() == false) goto L31;
        r4.a(f);
        r4.a(this.f401d);
        r4.b();
    L31:
        if (this.f402e == null) goto L36;
        if (g() == false) goto L36;
        r4.a(g);
        r4.a(this.f402e);
        r4.b();
    L36:
        if (h() == false) goto L39;
        r4.a(h);
        r4.a(this.f397a);
        r4.b();
    L39:
        if (i() == false) goto L42;
        r4.a(i);
        r4.a(this.f399b);
        r4.b();
    L42:
        if (j() == false) goto L44;
        r4.a(j);
        r4.a(this.f392a);
        r4.b();
    L44:
        r4.c();
        r4.mo575a();
    }

    public void b(boolean r3) {
        this.f395a.set(1, r3);
    }

    public boolean b() {
        if (this.f394a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public Cdo c(String r1) {
        this.f400c = r1;
        return this;
    }

    public void c(boolean r3) {
        this.f395a.set(2, r3);
    }

    public boolean c() {
        if (this.f398b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((Cdo) r1);
    }

    public Cdo d(String r1) {
        this.f401d = r1;
        return this;
    }

    public boolean d() {
        if (this.f400c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public Cdo e(String r1) {
        this.f402e = r1;
        return this;
    }

    public boolean e() {
        if (this.f396a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof Cdo) == true) goto L8;
        return false;
    L8:
        return m488a((Cdo) r3);
    }

    public boolean f() {
        if (this.f401d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f402e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        return this.f395a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f395a.get(1);
    }

    public boolean j() {
        return this.f395a.get(2);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionCommand(");
        if (m487a() == false) goto L9;
        r0.append("target:");
        dk r1 = this.f393a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r2 = false;
    L11:
        if (r2 == true) goto L13;
        r0.append(", ");
    L13:
        r0.append("id:");
        String r3 = this.f394a;
        if (r3 != null) goto L16;
        r0.append("null");
    L17:
        r0.append(", ");
        r0.append("appId:");
        String r4 = this.f398b;
        if (r4 != null) goto L20;
        r0.append("null");
    L21:
        r0.append(", ");
        r0.append("cmdName:");
        String r5 = this.f400c;
        if (r5 != null) goto L24;
        r0.append("null");
    L26:
        if (e() == false) goto L32;
        r0.append(", ");
        r0.append("cmdArgs:");
        List<String> r6 = this.f396a;
        if (r6 != null) goto L30;
        r0.append("null");
        goto L32
    L30:
        r0.append(r6);
    L32:
        if (f() == false) goto L38;
        r0.append(", ");
        r0.append("packageName:");
        String r7 = this.f401d;
        if (r7 != null) goto L36;
        r0.append("null");
        goto L38
    L36:
        r0.append(r7);
    L38:
        if (g() == false) goto L44;
        r0.append(", ");
        r0.append("category:");
        String r8 = this.f402e;
        if (r8 != null) goto L42;
        r0.append("null");
        goto L44
    L42:
        r0.append(r8);
    L44:
        if (h() == false) goto L47;
        r0.append(", ");
        r0.append("updateCache:");
        r0.append(this.f397a);
    L47:
        if (i() == false) goto L50;
        r0.append(", ");
        r0.append("response2Client:");
        r0.append(this.f399b);
    L50:
        if (j() == false) goto L52;
        r0.append(", ");
        r0.append("createdTs:");
        r0.append(this.f392a);
    L52:
        r0.append(")");
        return r0.toString();
    L24:
        r0.append(r5);
        goto L26
    L20:
        r0.append(r4);
        goto L21
    L16:
        r0.append(r3);
        goto L17
    L7:
        r0.append(r1);
        goto L8
    L9:
        r2 = true;
        goto L11
    }
}
