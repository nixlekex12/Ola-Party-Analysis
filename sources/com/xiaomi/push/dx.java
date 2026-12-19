package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class dx implements ef<dx, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f506a = null;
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
    public dh f507a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f508a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f509a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f510a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f511a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f512a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f513b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f514c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f515d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f516e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f517f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f518g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f519h;

    static {
        f506a = new eu("XmPushActionSendMessage");
        a = new em("", (byte) 11, 1);
        b = new em("", (byte) 12, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 11, 5);
        f = new em("", (byte) 11, 6);
        g = new em("", (byte) 11, 7);
        h = new em("", (byte) 12, 8);
        i = new em("", (byte) 2, 9);
        j = new em("", (byte) 13, 10);
        k = new em("", (byte) 11, 11);
        l = new em("", (byte) 11, 12);
    }

    public dx() {
        this.f510a = new BitSet(1);
        this.f512a = true;
    }

    public int a(dx r3) {
        if (getClass().equals(r3.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m534a()).compareTo(Boolean.valueOf(r3.m534a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m534a() == false) goto L14;
        int r1 = eg.a(this.f509a, r3.f509a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(m536b()).compareTo(Boolean.valueOf(r3.m536b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (m536b() == false) goto L22;
        int r4 = eg.a(this.f508a, r3.f508a);
        if (r4 == 0) goto L22;
        return r4;
    L22:
        int r5 = Boolean.valueOf(m537c()).compareTo(Boolean.valueOf(r3.m537c()));
        if (r5 == 0) goto L26;
        return r5;
    L26:
        if (m537c() == false) goto L30;
        int r6 = eg.a(this.f513b, r3.f513b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(m538d()).compareTo(Boolean.valueOf(r3.m538d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (m538d() == false) goto L38;
        int r8 = eg.a(this.f514c, r3.f514c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(m539e()).compareTo(Boolean.valueOf(r3.m539e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (m539e() == false) goto L46;
        int r10 = eg.a(this.f515d, r3.f515d);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(m540f()).compareTo(Boolean.valueOf(r3.m540f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (m540f() == false) goto L54;
        int r12 = eg.a(this.f516e, r3.f516e);
        if (r12 == 0) goto L54;
        return r12;
    L54:
        int r13 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r3.g()));
        if (r13 == 0) goto L58;
        return r13;
    L58:
        if (g() == false) goto L62;
        int r14 = eg.a(this.f517f, r3.f517f);
        if (r14 == 0) goto L62;
        return r14;
    L62:
        int r15 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(r3.h()));
        if (r15 == 0) goto L66;
        return r15;
    L66:
        if (h() == false) goto L70;
        int r16 = eg.a(this.f507a, r3.f507a);
        if (r16 == 0) goto L70;
        return r16;
    L70:
        int r17 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(r3.i()));
        if (r17 == 0) goto L74;
        return r17;
    L74:
        if (i() == false) goto L78;
        int r18 = eg.a(this.f512a, r3.f512a);
        if (r18 == 0) goto L78;
        return r18;
    L78:
        int r19 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(r3.j()));
        if (r19 == 0) goto L82;
        return r19;
    L82:
        if (j() == false) goto L86;
        int r20 = eg.a(this.f511a, r3.f511a);
        if (r20 == 0) goto L86;
        return r20;
    L86:
        int r21 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(r3.k()));
        if (r21 == 0) goto L90;
        return r21;
    L90:
        if (k() == false) goto L94;
        int r22 = eg.a(this.f518g, r3.f518g);
        if (r22 == 0) goto L94;
        return r22;
    L94:
        int r23 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(r3.l()));
        if (r23 == 0) goto L98;
        return r23;
    L98:
        if (l() == false) goto L102;
        int r24 = eg.a(this.f519h, r3.f519h);
        if (r24 == 0) goto L104;
        return r24;
    L104:
        return 0;
    L102:
        return 0;
    L5:
        return getClass().getName().compareTo(r3.getClass().getName());
    }

    public dh a() {
        return this.f507a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m532a() {
        return this.f513b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m533a() {
        if (this.f513b == null) goto L10;
        if (this.f514c == null) goto L8;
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
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L25;
            case 8: goto L23;
            case 9: goto L21;
            case 10: goto L15;
            case 11: goto L12;
            case 12: goto L10;
            default: goto L9;
        };
    L9:
        es.a(r6, r1);
    L39:
        r6.g();
        goto L3
    L10:
        if (r1 != 11) goto L9;
        this.f519h = r6.mo572a();
        goto L39
    L12:
        if (r1 != 11) goto L9;
        this.f518g = r6.mo572a();
        goto L39
    L21:
        if (r1 != 2) goto L9;
        this.f512a = r6.mo577a();
        a(true);
        goto L39
    L23:
        if (r1 != 12) goto L9;
        dh r2 = new dh();
        this.f507a = r2;
        r2.a(r6);
        goto L39
    L25:
        if (r1 != 11) goto L9;
        this.f517f = r6.mo572a();
        goto L39
    L27:
        if (r1 != 11) goto L9;
        this.f516e = r6.mo572a();
        goto L39
    L29:
        if (r1 != 11) goto L9;
        this.f515d = r6.mo572a();
        goto L39
    L31:
        if (r1 != 11) goto L9;
        this.f514c = r6.mo572a();
        goto L39
    L33:
        if (r1 != 11) goto L9;
        this.f513b = r6.mo572a();
        goto L39
    L35:
        if (r1 != 12) goto L9;
        dk r3 = new dk();
        this.f508a = r3;
        r3.a(r6);
        goto L39
    L37:
        if (r1 != 11) goto L9;
        this.f509a = r6.mo572a();
        goto L39
    L15:
        if (r1 != 13) goto L9;
        eo r4 = r6.mo569a();
        this.f511a = new HashMap(r4.f597a * 2);
        int r5 = 0;
    L18:
        if (r5 >= r4.f597a) goto L20;
        String r7 = r6.mo572a();
        String r8 = r6.mo572a();
        this.f511a.put(r7, r8);
        r5 = r5 + 1;
        goto L18
    L20:
        r6.h();
        goto L39
    L5:
        r6.f();
        m533a();
    }

    public void a(boolean r3) {
        this.f510a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m534a() {
        if (this.f509a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m535a(dx r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        boolean r1 = m534a();
        boolean r2 = r4.m534a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
    L14:
        boolean r3 = m536b();
        boolean r5 = r4.m536b();
        if (r3 == true) goto L17;
        if (r5 == true) goto L17;
    L23:
        boolean r6 = m537c();
        boolean r7 = r4.m537c();
        if (r6 == true) goto L26;
        if (r7 == true) goto L26;
    L32:
        boolean r8 = m538d();
        boolean r9 = r4.m538d();
        if (r8 == true) goto L35;
        if (r9 == true) goto L35;
    L41:
        boolean r10 = m539e();
        boolean r11 = r4.m539e();
        if (r10 == true) goto L44;
        if (r11 == true) goto L44;
    L50:
        boolean r12 = m540f();
        boolean r13 = r4.m540f();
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
    L77:
        boolean r18 = i();
        boolean r19 = r4.i();
        if (r18 == true) goto L80;
        if (r19 == true) goto L80;
    L86:
        boolean r20 = j();
        boolean r21 = r4.j();
        if (r20 == true) goto L89;
        if (r21 == true) goto L89;
    L95:
        boolean r22 = k();
        boolean r23 = r4.k();
        if (r22 == true) goto L98;
        if (r23 == true) goto L98;
    L104:
        boolean r24 = l();
        boolean r25 = r4.l();
        if (r24 == true) goto L107;
        if (r25 == true) goto L107;
        return true;
    L107:
        if (r24 == false) goto L115;
        if (r25 == false) goto L115;
        if (this.f519h.equals(r4.f519h) == true) goto L116;
        return false;
    L116:
        return true;
    L115:
        return false;
    L98:
        if (r22 == false) goto L115;
        if (r23 == false) goto L115;
        if (this.f518g.equals(r4.f518g) == true) goto L104;
        return false;
    L89:
        if (r20 == false) goto L115;
        if (r21 == false) goto L115;
        if (this.f511a.equals(r4.f511a) == true) goto L95;
        return false;
    L80:
        if (r18 == false) goto L115;
        if (r19 == false) goto L115;
        if (this.f512a == r4.f512a) goto L86;
        return false;
    L71:
        if (r16 == false) goto L115;
        if (r17 == false) goto L115;
        if (this.f507a.m459a(r4.f507a) == true) goto L77;
        return false;
    L62:
        if (r14 == false) goto L115;
        if (r15 == false) goto L115;
        if (this.f517f.equals(r4.f517f) == true) goto L68;
        return false;
    L53:
        if (r12 == false) goto L115;
        if (r13 == false) goto L115;
        if (this.f516e.equals(r4.f516e) == true) goto L59;
        return false;
    L44:
        if (r10 == false) goto L115;
        if (r11 == false) goto L115;
        if (this.f515d.equals(r4.f515d) == true) goto L50;
        return false;
    L35:
        if (r8 == false) goto L115;
        if (r9 == false) goto L115;
        if (this.f514c.equals(r4.f514c) == true) goto L41;
        return false;
    L26:
        if (r6 == false) goto L115;
        if (r7 == false) goto L115;
        if (this.f513b.equals(r4.f513b) == true) goto L32;
        return false;
    L17:
        if (r3 == false) goto L115;
        if (r5 == false) goto L115;
        if (this.f508a.m476a(r4.f508a) == true) goto L23;
        return false;
    L8:
        if (r1 == false) goto L115;
        if (r2 == false) goto L115;
        if (this.f509a.equals(r4.f509a) == true) goto L14;
        return false;
    }

    public String b() {
        return this.f514c;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m533a();
        r4.a(f506a);
        if (this.f509a == null) goto L8;
        if (m534a() == false) goto L8;
        r4.a(a);
        r4.a(this.f509a);
        r4.b();
    L8:
        if (this.f508a == null) goto L13;
        if (m536b() == false) goto L13;
        r4.a(b);
        this.f508a.b(r4);
        r4.b();
    L13:
        if (this.f513b == null) goto L16;
        r4.a(c);
        r4.a(this.f513b);
        r4.b();
    L16:
        if (this.f514c == null) goto L19;
        r4.a(d);
        r4.a(this.f514c);
        r4.b();
    L19:
        if (this.f515d == null) goto L24;
        if (m539e() == false) goto L24;
        r4.a(e);
        r4.a(this.f515d);
        r4.b();
    L24:
        if (this.f516e == null) goto L29;
        if (m540f() == false) goto L29;
        r4.a(f);
        r4.a(this.f516e);
        r4.b();
    L29:
        if (this.f517f == null) goto L34;
        if (g() == false) goto L34;
        r4.a(g);
        r4.a(this.f517f);
        r4.b();
    L34:
        if (this.f507a == null) goto L39;
        if (h() == false) goto L39;
        r4.a(h);
        this.f507a.b(r4);
        r4.b();
    L39:
        if (i() == false) goto L42;
        r4.a(i);
        r4.a(this.f512a);
        r4.b();
    L42:
        if (this.f511a == null) goto L51;
        if (j() == false) goto L51;
        r4.a(j);
        r4.a(new eo((byte) 11, (byte) 11, this.f511a.size()));
        Iterator<Map.Entry<String, String>> r0 = this.f511a.entrySet().iterator();
    L47:
        if (r0.hasNext() == false) goto L49;
        Map.Entry<String, String> r1 = r0.next();
        r4.a(r1.getKey());
        r4.a(r1.getValue());
        goto L47
    L49:
        r4.d();
        r4.b();
    L51:
        if (this.f518g == null) goto L56;
        if (k() == false) goto L56;
        r4.a(k);
        r4.a(this.f518g);
        r4.b();
    L56:
        if (this.f519h != null) goto L58;
    L60:
        r4.c();
        r4.mo575a();
        return;
    L58:
        if (l() == false) goto L60;
        r4.a(l);
        r4.a(this.f519h);
        r4.b();
        goto L60
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m536b() {
        if (this.f508a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String c() {
        return this.f516e;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m537c() {
        if (this.f513b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dx) r1);
    }

    public String d() {
        return this.f517f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m538d() {
        if (this.f514c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String e() {
        return this.f518g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m539e() {
        if (this.f515d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dx) == true) goto L8;
        return false;
    L8:
        return m535a((dx) r3);
    }

    public String f() {
        return this.f519h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m540f() {
        if (this.f516e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f517f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        if (this.f507a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f510a.get(0);
    }

    public boolean j() {
        if (this.f511a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k() {
        if (this.f518g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.f519h == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionSendMessage(");
        boolean r2 = false;
        if (m534a() == false) goto L9;
        r0.append("debug:");
        String r1 = this.f509a;
        if (r1 != null) goto L7;
        r0.append("null");
    L8:
        boolean r3 = false;
    L11:
        if (m536b() == false) goto L18;
        if (r3 == true) goto L14;
        r0.append(", ");
    L14:
        r0.append("target:");
        dk r4 = this.f508a;
        if (r4 != null) goto L17;
        r0.append("null");
    L19:
        if (r2 == true) goto L21;
        r0.append(", ");
    L21:
        r0.append("id:");
        String r5 = this.f513b;
        if (r5 != null) goto L24;
        r0.append("null");
    L25:
        r0.append(", ");
        r0.append("appId:");
        String r6 = this.f514c;
        if (r6 != null) goto L28;
        r0.append("null");
    L30:
        if (m539e() == false) goto L36;
        r0.append(", ");
        r0.append("packageName:");
        String r7 = this.f515d;
        if (r7 != null) goto L34;
        r0.append("null");
        goto L36
    L34:
        r0.append(r7);
    L36:
        if (m540f() == false) goto L42;
        r0.append(", ");
        r0.append("topic:");
        String r8 = this.f516e;
        if (r8 != null) goto L40;
        r0.append("null");
        goto L42
    L40:
        r0.append(r8);
    L42:
        if (g() == false) goto L48;
        r0.append(", ");
        r0.append("aliasName:");
        String r9 = this.f517f;
        if (r9 != null) goto L46;
        r0.append("null");
        goto L48
    L46:
        r0.append(r9);
    L48:
        if (h() == false) goto L54;
        r0.append(", ");
        r0.append("message:");
        dh r10 = this.f507a;
        if (r10 != null) goto L52;
        r0.append("null");
        goto L54
    L52:
        r0.append(r10);
    L54:
        if (i() == false) goto L57;
        r0.append(", ");
        r0.append("needAck:");
        r0.append(this.f512a);
    L57:
        if (j() == false) goto L63;
        r0.append(", ");
        r0.append("params:");
        Map<String, String> r11 = this.f511a;
        if (r11 != null) goto L61;
        r0.append("null");
        goto L63
    L61:
        r0.append(r11);
    L63:
        if (k() == false) goto L69;
        r0.append(", ");
        r0.append("category:");
        String r12 = this.f518g;
        if (r12 != null) goto L67;
        r0.append("null");
        goto L69
    L67:
        r0.append(r12);
    L69:
        if (l() == false) goto L74;
        r0.append(", ");
        r0.append("userAccount:");
        String r13 = this.f519h;
        if (r13 != null) goto L73;
        r0.append("null");
        goto L74
    L73:
        r0.append(r13);
    L74:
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
