package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class dm implements ef<dm, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f375a = null;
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
    public long f376a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f377a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f378a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f379a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f380a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f381b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f382c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f383d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f384e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f385f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f386g;

    static {
        f375a = new eu("XmPushActionAckNotification");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 10, 7);
        g = new em("", (byte) 11, 8);
        h = new em("", (byte) 13, 9);
        i = new em("", (byte) 11, 10);
        j = new em("", (byte) 11, 11);
    }

    public dm() {
        this.f379a = new BitSet(1);
        this.f376a = 0;
    }

    public int a(dm r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m481a()).compareTo(Boolean.valueOf(r5.m481a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m481a() == false) goto L14;
        int r1 = eg.a(this.f378a, r5.f378a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m483b()).compareTo(Boolean.valueOf(r5.m483b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m483b() == false) goto L22;
        int r3 = eg.a(this.f377a, r5.f377a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f381b, r5.f381b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f382c, r5.f382c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f383d, r5.f383d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f376a, r5.f376a);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r5.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f384e, r5.f384e);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r5.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f380a, r5.f380a);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r5.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f385f, r5.f385f);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r5.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f386g, r5.f386g);
        if (r20 == 0) goto L88;
        return r20;
    L88:
        return 0;
    L86:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public dm a(long r1) {
        this.f376a = r1;
        a(true);
        return this;
    }

    public dm a(dk r1) {
        this.f377a = r1;
        return this;
    }

    public dm a(String r1) {
        this.f381b = r1;
        return this;
    }

    public String a() {
        return this.f381b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m479a() {
        return this.f380a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m480a() {
        if (this.f381b == null) goto L6;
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
            case 1: goto L35;
            case 2: goto L33;
            case 3: goto L30;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L9;
            case 7: goto L24;
            case 8: goto L21;
            case 9: goto L15;
            case 10: goto L12;
            case 11: goto L10;
            default: goto L9;
        };
    L9:
        es.a(r6, r1);
    L37:
        r6.g();
        goto L3
    L10:
        if (r1 != 11) goto L9;
        this.f386g = r6.mo572a();
        goto L37
    L12:
        if (r1 != 11) goto L9;
        this.f385f = r6.mo572a();
        goto L37
    L21:
        if (r1 != 11) goto L9;
        this.f384e = r6.mo572a();
        goto L37
    L26:
        if (r1 != 11) goto L9;
        this.f383d = r6.mo572a();
        goto L37
    L28:
        if (r1 != 11) goto L9;
        this.f382c = r6.mo572a();
        goto L37
    L30:
        if (r1 != 11) goto L9;
        this.f381b = r6.mo572a();
        goto L37
    L35:
        if (r1 != 11) goto L9;
        this.f378a = r6.mo572a();
        goto L37
    L15:
        if (r1 != 13) goto L9;
        eo r2 = r6.mo569a();
        this.f380a = new HashMap(r2.f597a * 2);
        int r3 = 0;
    L18:
        if (r3 >= r2.f597a) goto L20;
        String r4 = r6.mo572a();
        String r5 = r6.mo572a();
        this.f380a.put(r4, r5);
        r3 = r3 + 1;
        goto L18
    L20:
        r6.h();
        goto L37
    L24:
        if (r1 != 10) goto L9;
        this.f376a = r6.mo566a();
        a(true);
        goto L37
    L33:
        if (r1 != 12) goto L9;
        dk r7 = new dk();
        this.f377a = r7;
        r7.a(r6);
        goto L37
    L5:
        r6.f();
        m480a();
    }

    public void a(boolean r3) {
        this.f379a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m481a() {
        if (this.f378a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m482a(dm r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = m481a();
        boolean r2 = r7.m481a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m483b();
        boolean r4 = r7.m483b();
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
    L86:
        boolean r20 = j();
        boolean r21 = r7.j();
        if (r20 == true) goto L89;
        if (r21 == true) goto L89;
        return true;
    L89:
        if (r20 == false) goto L97;
        if (r21 == false) goto L97;
        if (this.f386g.equals(r7.f386g) == true) goto L98;
        return false;
    L98:
        return true;
    L97:
        return false;
    L80:
        if (r18 == false) goto L97;
        if (r19 == false) goto L97;
        if (this.f385f.equals(r7.f385f) == true) goto L86;
        return false;
    L71:
        if (r16 == false) goto L97;
        if (r17 == false) goto L97;
        if (this.f380a.equals(r7.f380a) == true) goto L77;
        return false;
    L62:
        if (r14 == false) goto L97;
        if (r15 == false) goto L97;
        if (this.f384e.equals(r7.f384e) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L97;
        if (r13 == false) goto L97;
        if (this.f376a == r7.f376a) goto L59;
        return false;
    L44:
        if (r10 == false) goto L97;
        if (r11 == false) goto L97;
        if (this.f383d.equals(r7.f383d) == true) goto L50;
        return false;
    L35:
        if (r8 == false) goto L97;
        if (r9 == false) goto L97;
        if (this.f382c.equals(r7.f382c) == true) goto L41;
        return false;
    L26:
        if (r5 == false) goto L97;
        if (r6 == false) goto L97;
        if (this.f381b.equals(r7.f381b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L97;
        if (r4 == false) goto L97;
        if (this.f377a.m476a(r7.f377a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L97;
        if (r2 == false) goto L97;
        if (this.f378a.equals(r7.f378a) == true) goto L14;
        return false;
    }

    public dm b(String r1) {
        this.f382c = r1;
        return this;
    }

    public String b() {
        return this.f383d;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m480a();
        r4.a(f375a);
        if (this.f378a == null) goto L8;
        if (m481a() == false) goto L8;
        r4.a(a);
        r4.a(this.f378a);
        r4.b();
    L8:
        if (this.f377a == null) goto L13;
        if (m483b() == false) goto L13;
        r4.a(b);
        this.f377a.b(r4);
        r4.b();
    L13:
        if (this.f381b == null) goto L16;
        r4.a(c);
        r4.a(this.f381b);
        r4.b();
    L16:
        if (this.f382c == null) goto L21;
        if (d() == false) goto L21;
        r4.a(d);
        r4.a(this.f382c);
        r4.b();
    L21:
        if (this.f383d == null) goto L26;
        if (e() == false) goto L26;
        r4.a(e);
        r4.a(this.f383d);
        r4.b();
    L26:
        if (f() == false) goto L29;
        r4.a(f);
        r4.a(this.f376a);
        r4.b();
    L29:
        if (this.f384e == null) goto L34;
        if (g() == false) goto L34;
        r4.a(g);
        r4.a(this.f384e);
        r4.b();
    L34:
        if (this.f380a == null) goto L43;
        if (h() == false) goto L43;
        r4.a(h);
        r4.a(new eo((byte) 11, (byte) 11, this.f380a.size()));
        Iterator<Map.Entry<String, String>> r0 = this.f380a.entrySet().iterator();
    L39:
        if (r0.hasNext() == false) goto L41;
        Map.Entry<String, String> r1 = r0.next();
        r4.a(r1.getKey());
        r4.a(r1.getValue());
        goto L39
    L41:
        r4.d();
        r4.b();
    L43:
        if (this.f385f == null) goto L48;
        if (i() == false) goto L48;
        r4.a(i);
        r4.a(this.f385f);
        r4.b();
    L48:
        if (this.f386g != null) goto L50;
    L52:
        r4.c();
        r4.mo575a();
        return;
    L50:
        if (j() == false) goto L52;
        r4.a(j);
        r4.a(this.f386g);
        r4.b();
        goto L52
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m483b() {
        if (this.f377a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public dm c(String r1) {
        this.f383d = r1;
        return this;
    }

    public boolean c() {
        if (this.f381b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dm) r1);
    }

    public dm d(String r1) {
        this.f384e = r1;
        return this;
    }

    public boolean d() {
        if (this.f382c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public dm e(String r1) {
        this.f385f = r1;
        return this;
    }

    public boolean e() {
        if (this.f383d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dm) == true) goto L8;
        return false;
    L8:
        return m482a((dm) r3);
    }

    public boolean f() {
        return this.f379a.get(0);
    }

    public boolean g() {
        if (this.f384e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f380a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        if (this.f385f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (this.f386g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionAckNotification(");
        boolean r2 = false;
        if (m481a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f378a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (m483b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f377a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f381b;
        if (r5 != null) goto L24;
        r0.append("null");
    L26:
        if (d() == false) goto L32;
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f382c;
        if (r6 != null) goto L30;
        r0.append("null");
        goto L32
    L30:
        r0.append(r6);
    L32:
        if (e() == false) goto L38;
        r0.append(", ");
        r0.append("type:");
        String r7 = this.f383d;
        if (r7 != null) goto L36;
        r0.append("null");
        goto L38
    L36:
        r0.append(r7);
    L38:
        if (f() == false) goto L41;
        r0.append(", ");
        r0.append("errorCode:");
        r0.append(this.f376a);
    L41:
        if (g() == false) goto L47;
        r0.append(", ");
        r0.append("reason:");
        String r8 = this.f384e;
        if (r8 != null) goto L45;
        r0.append("null");
        goto L47
    L45:
        r0.append(r8);
    L47:
        if (h() == false) goto L53;
        r0.append(", ");
        r0.append("extra:");
        Map<String, String> r9 = this.f380a;
        if (r9 != null) goto L51;
        r0.append("null");
        goto L53
    L51:
        r0.append(r9);
    L53:
        if (i() == false) goto L59;
        r0.append(", ");
        r0.append("packageName:");
        String r10 = this.f385f;
        if (r10 != null) goto L57;
        r0.append("null");
        goto L59
    L57:
        r0.append(r10);
    L59:
        if (j() == false) goto L64;
        r0.append(", ");
        r0.append("category:");
        String r11 = this.f386g;
        if (r11 != null) goto L63;
        r0.append("null");
        goto L64
    L63:
        r0.append(r11);
    L64:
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
