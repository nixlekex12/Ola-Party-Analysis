package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class dp implements ef<dp, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f403a = null;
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
    public long f404a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f405a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f406a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f407a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f408a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f409a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f410b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f411c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f412d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f413e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f414f;

    static {
        f403a = new eu("XmPushActionCommandResult");
        a = new em("", (byte) 12, 2);
        b = new em("", (byte) 11, 3);
        c = new em("", (byte) 11, 4);
        d = new em("", (byte) 11, 5);
        e = new em("", (byte) 10, 7);
        f = new em("", (byte) 11, 8);
        g = new em("", (byte) 11, 9);
        h = new em("", (byte) 15, 10);
        i = new em("", (byte) 11, 12);
        j = new em("", (byte) 2, 13);
    }

    public dp() {
        this.f407a = new BitSet(2);
        this.f409a = true;
    }

    public int a(dp r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m491a()).compareTo(Boolean.valueOf(r5.m491a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m491a() == false) goto L14;
        int r1 = eg.a(this.f405a, r5.f405a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m493b()).compareTo(Boolean.valueOf(r5.m493b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m493b() == false) goto L22;
        int r3 = eg.a(this.f406a, r5.f406a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(m494c()).compareTo(Boolean.valueOf(r5.m494c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (m494c() == false) goto L30;
        int r6 = eg.a(this.f410b, r5.f410b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f411c, r5.f411c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f404a, r5.f404a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f412d, r5.f412d);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f413e, r5.f413e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f408a, r5.f408a);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f414f, r5.f414f);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f409a, r5.f409a);
        if (r20 == 0) goto L88;
        return r20;
    L88:
        return 0;
    L86:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public String a() {
        return this.f406a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public List<String> m489a() {
        return this.f408a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m490a() {
        if (this.f406a == null) goto L14;
        if (this.f410b == null) goto L12;
        if (this.f411c == null) goto L10;
        return;
    L10:
        throw new eq("Required field 'cmdName' was not present! Struct: " + toString());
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
            case 2: goto L40;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L33;
            case 6: goto L13;
            case 7: goto L31;
            case 8: goto L28;
            case 9: goto L26;
            case 10: goto L20;
            case 11: goto L13;
            case 12: goto L17;
            case 13: goto L15;
            default: goto L13;
        };
    L13:
        es.a(r5, r1);
    L42:
        r5.g();
        goto L3
    L17:
        if (r1 != 11) goto L13;
        this.f414f = r5.mo572a();
        goto L42
    L26:
        if (r1 != 11) goto L13;
        this.f413e = r5.mo572a();
        goto L42
    L28:
        if (r1 != 11) goto L13;
        this.f412d = r5.mo572a();
        goto L42
    L33:
        if (r1 != 11) goto L13;
        this.f411c = r5.mo572a();
        goto L42
    L35:
        if (r1 != 11) goto L13;
        this.f410b = r5.mo572a();
        goto L42
    L37:
        if (r1 != 11) goto L13;
        this.f406a = r5.mo572a();
        goto L42
    L15:
        if (r1 != 2) goto L13;
        this.f409a = r5.mo577a();
        b(true);
        goto L42
    L20:
        if (r1 != 15) goto L13;
        en r2 = r5.mo568a();
        this.f408a = new ArrayList(r2.f596a);
        int r3 = 0;
    L23:
        if (r3 >= r2.f596a) goto L25;
        this.f408a.add(r5.mo572a());
        r3 = r3 + 1;
        goto L23
    L25:
        r5.i();
        goto L42
    L31:
        if (r1 != 10) goto L13;
        this.f404a = r5.mo566a();
        a(true);
        goto L42
    L40:
        if (r1 != 12) goto L13;
        dk r4 = new dk();
        this.f405a = r4;
        r4.a(r5);
        goto L42
    L5:
        r5.f();
        if (e() == false) goto L10;
        m490a();
        return;
    L10:
        throw new eq("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f407a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m491a() {
        if (this.f405a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m492a(dp r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m491a();
        boolean r2 = r7.m491a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m493b();
        boolean r4 = r7.m493b();
        if (r3 == true) goto L17;
        if (r4 == true) goto L17;
    L23:
        boolean r5 = m494c();
        boolean r6 = r7.m494c();
        if (r5 == true) goto L26;
        if (r6 == true) goto L26;
    L32:
        boolean r8 = d();
        boolean r9 = r7.d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L42:
        if (this.f404a == r7.f404a) goto L44;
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
    L80:
        boolean r18 = j();
        boolean r19 = r7.j();
        if (r18 == true) goto L83;
        if (r19 == true) goto L83;
        return true;
    L83:
        if (r18 == false) goto L91;
        if (r19 == false) goto L91;
        if (this.f409a == r7.f409a) goto L92;
        return false;
    L92:
        return true;
    L91:
        return false;
    L74:
        if (r16 == false) goto L91;
        if (r17 == false) goto L91;
        if (this.f414f.equals(r7.f414f) == true) goto L80;
        return false;
    L65:
        if (r14 == false) goto L91;
        if (r15 == false) goto L91;
        if (this.f408a.equals(r7.f408a) == true) goto L71;
        return false;
    L56:
        if (r12 == false) goto L91;
        if (r13 == false) goto L91;
        if (this.f413e.equals(r7.f413e) == true) goto L62;
        return false;
    L47:
        if (r10 == false) goto L91;
        if (r11 == false) goto L91;
        if (this.f412d.equals(r7.f412d) == true) goto L53;
        return false;
    L35:
        if (r8 == false) goto L91;
        if (r9 == false) goto L91;
        if (this.f411c.equals(r7.f411c) == true) goto L42;
        return false;
    L26:
        if (r5 == false) goto L91;
        if (r6 == false) goto L91;
        if (this.f410b.equals(r7.f410b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L91;
        if (r4 == false) goto L91;
        if (this.f406a.equals(r7.f406a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L91;
        if (r2 == false) goto L91;
        if (this.f405a.m476a(r7.f405a) == true) goto L14;
        return false;
    }

    public String b() {
        return this.f411c;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m490a();
        r4.a(f403a);
        if (this.f405a == null) goto L8;
        if (m491a() == false) goto L8;
        r4.a(a);
        this.f405a.b(r4);
        r4.b();
    L8:
        if (this.f406a == null) goto L11;
        r4.a(b);
        r4.a(this.f406a);
        r4.b();
    L11:
        if (this.f410b == null) goto L14;
        r4.a(c);
        r4.a(this.f410b);
        r4.b();
    L14:
        if (this.f411c == null) goto L16;
        r4.a(d);
        r4.a(this.f411c);
        r4.b();
    L16:
        r4.a(e);
        r4.a(this.f404a);
        r4.b();
        if (this.f412d == null) goto L22;
        if (f() == false) goto L22;
        r4.a(f);
        r4.a(this.f412d);
        r4.b();
    L22:
        if (this.f413e == null) goto L27;
        if (g() == false) goto L27;
        r4.a(g);
        r4.a(this.f413e);
        r4.b();
    L27:
        if (this.f408a == null) goto L36;
        if (h() == false) goto L36;
        r4.a(h);
        r4.a(new en((byte) 11, this.f408a.size()));
        Iterator<String> r0 = this.f408a.iterator();
    L32:
        if (r0.hasNext() == false) goto L34;
        r4.a(r0.next());
        goto L32
    L34:
        r4.e();
        r4.b();
    L36:
        if (this.f414f == null) goto L41;
        if (i() == false) goto L41;
        r4.a(i);
        r4.a(this.f414f);
        r4.b();
    L41:
        if (j() == false) goto L43;
        r4.a(j);
        r4.a(this.f409a);
        r4.b();
    L43:
        r4.c();
        r4.mo575a();
    }

    public void b(boolean r3) {
        this.f407a.set(1, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m493b() {
        if (this.f406a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String c() {
        return this.f414f;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m494c() {
        if (this.f410b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dp) r1);
    }

    public boolean d() {
        if (this.f411c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.f407a.get(0);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dp) == true) goto L8;
        return false;
    L8:
        return m492a((dp) r3);
    }

    public boolean f() {
        if (this.f412d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f413e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f408a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f414f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        return this.f407a.get(1);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionCommandResult(");
        if (m491a() == false) goto L9;
        r0.append("target:");
        dk r1 = this.f405a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r2 = false;
    L11:
        if (r2 == true) goto L13;
        r0.append(", ");
    L13:
        r0.append("id:");
        String r3 = this.f406a;
        if (r3 != null) goto L16;
        r0.append("null");
    L17:
        r0.append(", ");
        r0.append("appId:");
        String r4 = this.f410b;
        if (r4 != null) goto L20;
        r0.append("null");
    L21:
        r0.append(", ");
        r0.append("cmdName:");
        String r5 = this.f411c;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("errorCode:");
        r0.append(this.f404a);
        if (f() == false) goto L32;
        r0.append(", ");
        r0.append("reason:");
        String r6 = this.f412d;
        if (r6 != null) goto L30;
        r0.append("null");
        goto L32
    L30:
        r0.append(r6);
    L32:
        if (g() == false) goto L38;
        r0.append(", ");
        r0.append("packageName:");
        String r7 = this.f413e;
        if (r7 != null) goto L36;
        r0.append("null");
        goto L38
    L36:
        r0.append(r7);
    L38:
        if (h() == false) goto L44;
        r0.append(", ");
        r0.append("cmdArgs:");
        List<String> r8 = this.f408a;
        if (r8 != null) goto L42;
        r0.append("null");
        goto L44
    L42:
        r0.append(r8);
    L44:
        if (i() == false) goto L50;
        r0.append(", ");
        r0.append("category:");
        String r9 = this.f414f;
        if (r9 != null) goto L48;
        r0.append("null");
        goto L50
    L48:
        r0.append(r9);
    L50:
        if (j() == false) goto L52;
        r0.append(", ");
        r0.append("response2Client:");
        r0.append(this.f409a);
    L52:
        r0.append(")");
        return r0.toString();
    L24:
        r0.append(r5);
        goto L25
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
