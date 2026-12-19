package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dk implements ef<dk, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f345a = null;
    private static final em b = null;
    private static final em c = null;
    private static final em d = null;
    private static final em e = null;
    private static final em f = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f346a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f347a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f348a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f349a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f350b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f351c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f352d;

    static {
        f345a = new eu("Target");
        a = new em("", (byte) 10, 1);
        b = new em("", (byte) 11, 2);
        c = new em("", (byte) 11, 3);
        d = new em("", (byte) 11, 4);
        e = new em("", (byte) 2, 5);
        f = new em("", (byte) 11, 7);
    }

    public dk() {
        this.f348a = new BitSet(2);
        this.f346a = 5;
        this.f350b = "xiaomi.com";
        this.f351c = "";
        this.f349a = false;
    }

    public int a(dk r5) {
        if (getClass().equals(r5.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m475a()).compareTo(Boolean.valueOf(r5.m475a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m475a() == false) goto L14;
        int r1 = eg.a(this.f346a, r5.f346a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r5.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r3 = eg.a(this.f347a, r5.f347a);
        if (r3 == 0) goto L22;
        return r3;
    L22:
        int r4 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r5.c()));
        if (r4 == 0) goto L26;
        return r4;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f350b, r5.f350b);
        if (r6 == 0) goto L30;
        return r6;
    L30:
        int r7 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r5.d()));
        if (r7 == 0) goto L34;
        return r7;
    L34:
        if (d() == false) goto L38;
        int r8 = eg.a(this.f351c, r5.f351c);
        if (r8 == 0) goto L38;
        return r8;
    L38:
        int r9 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r5.e()));
        if (r9 == 0) goto L42;
        return r9;
    L42:
        if (e() == false) goto L46;
        int r10 = eg.a(this.f349a, r5.f349a);
        if (r10 == 0) goto L46;
        return r10;
    L46:
        int r11 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r5.f()));
        if (r11 == 0) goto L50;
        return r11;
    L50:
        if (f() == false) goto L54;
        int r12 = eg.a(this.f352d, r5.f352d);
        if (r12 == 0) goto L56;
        return r12;
    L56:
        return 0;
    L54:
        return 0;
    L5:
        return getClass().getName().compareTo(r5.getClass().getName());
    }

    public void a() {
        if (this.f347a == null) goto L6;
        return;
    L6:
        throw new eq("Required field 'userId' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r7) {
        r7.mo571a();
    L3:
        em r0 = r7.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        short r2 = r0.f595a;
        if (r2 == 1) goto L35;
        if (r2 != 2) goto L16;
        if (r1 == 11) goto L33;
    L23:
        es.a(r7, r1);
    L37:
        r7.g();
        goto L3
    L33:
        this.f347a = r7.mo572a();
        goto L37
    L16:
        if (r2 != 3) goto L18;
        if (r1 != 11) goto L23;
        this.f350b = r7.mo572a();
        goto L37
    L18:
        if (r2 != 4) goto L20;
        if (r1 != 11) goto L23;
        this.f351c = r7.mo572a();
        goto L37
    L20:
        if (r2 != 5) goto L22;
        if (r1 != 2) goto L23;
        this.f349a = r7.mo577a();
        b(true);
        goto L37
    L22:
        if (r2 != 7) goto L23;
        if (r1 != 11) goto L23;
        this.f352d = r7.mo572a();
        goto L37
    L35:
        if (r1 != 10) goto L23;
        this.f346a = r7.mo566a();
        a(true);
        goto L37
    L5:
        r7.f();
        if (m475a() == false) goto L10;
        a();
        return;
    L10:
        throw new eq("Required field 'channelId' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f348a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m475a() {
        return this.f348a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m476a(dk r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (this.f346a == r7.f346a) goto L8;
        return false;
    L8:
        boolean r1 = b();
        boolean r2 = r7.b();
        if (r1 == true) goto L11;
        if (r2 == true) goto L11;
    L17:
        boolean r3 = c();
        boolean r4 = r7.c();
        if (r3 == true) goto L20;
        if (r4 == true) goto L20;
    L26:
        boolean r5 = d();
        boolean r6 = r7.d();
        if (r5 == true) goto L29;
        if (r6 == true) goto L29;
    L35:
        boolean r8 = e();
        boolean r9 = r7.e();
        if (r8 == true) goto L38;
        if (r9 == true) goto L38;
    L44:
        boolean r10 = f();
        boolean r11 = r7.f();
        if (r10 == true) goto L47;
        if (r11 == true) goto L47;
        return true;
    L47:
        if (r10 == false) goto L55;
        if (r11 == false) goto L55;
        if (this.f352d.equals(r7.f352d) == true) goto L56;
        return false;
    L56:
        return true;
    L55:
        return false;
    L38:
        if (r8 == false) goto L55;
        if (r9 == false) goto L55;
        if (this.f349a == r7.f349a) goto L44;
        return false;
    L29:
        if (r5 == false) goto L55;
        if (r6 == false) goto L55;
        if (this.f351c.equals(r7.f351c) == true) goto L35;
        return false;
    L20:
        if (r3 == false) goto L55;
        if (r4 == false) goto L55;
        if (this.f350b.equals(r7.f350b) == true) goto L26;
        return false;
    L11:
        if (r1 == false) goto L55;
        if (r2 == false) goto L55;
        if (this.f347a.equals(r7.f347a) == true) goto L17;
        return false;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r3) {
        a();
        r3.a(f345a);
        r3.a(a);
        r3.a(this.f346a);
        r3.b();
        if (this.f347a == null) goto L6;
        r3.a(b);
        r3.a(this.f347a);
        r3.b();
    L6:
        if (this.f350b == null) goto L11;
        if (c() == false) goto L11;
        r3.a(c);
        r3.a(this.f350b);
        r3.b();
    L11:
        if (this.f351c == null) goto L16;
        if (d() == false) goto L16;
        r3.a(d);
        r3.a(this.f351c);
        r3.b();
    L16:
        if (e() == false) goto L19;
        r3.a(e);
        r3.a(this.f349a);
        r3.b();
    L19:
        if (this.f352d != null) goto L21;
    L23:
        r3.c();
        r3.mo575a();
        return;
    L21:
        if (f() == false) goto L23;
        r3.a(f);
        r3.a(this.f352d);
        r3.b();
        goto L23
    }

    public void b(boolean r3) {
        this.f348a.set(1, r3);
    }

    public boolean b() {
        if (this.f347a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean c() {
        if (this.f350b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dk) r1);
    }

    public boolean d() {
        if (this.f351c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.f348a.get(1);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dk) == true) goto L8;
        return false;
    L8:
        return m476a((dk) r3);
    }

    public boolean f() {
        if (this.f352d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("Target(");
        r0.append("channelId:");
        r0.append(this.f346a);
        r0.append(", ");
        r0.append("userId:");
        String r2 = this.f347a;
        if (r2 != null) goto L5;
        r0.append("null");
    L7:
        if (c() == false) goto L13;
        r0.append(", ");
        r0.append("server:");
        String r3 = this.f350b;
        if (r3 != null) goto L11;
        r0.append("null");
        goto L13
    L11:
        r0.append(r3);
    L13:
        if (d() == false) goto L19;
        r0.append(", ");
        r0.append("resource:");
        String r4 = this.f351c;
        if (r4 != null) goto L17;
        r0.append("null");
        goto L19
    L17:
        r0.append(r4);
    L19:
        if (e() == false) goto L22;
        r0.append(", ");
        r0.append("isPreview:");
        r0.append(this.f349a);
    L22:
        if (f() == false) goto L27;
        r0.append(", ");
        r0.append("token:");
        String r1 = this.f352d;
        if (r1 != null) goto L26;
        r0.append("null");
        goto L27
    L26:
        r0.append(r1);
    L27:
        r0.append(")");
        return r0.toString();
    L5:
        r0.append(r2);
        goto L7
    }
}
