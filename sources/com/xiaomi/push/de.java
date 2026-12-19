package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class de implements ef<de, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f292a = null;
    private static final em b = null;
    private static final em c = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f293a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dc f294a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f295a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<dg> f296a;

    static {
        f292a = new eu("NormalConfig");
        a = new em("", (byte) 8, 1);
        b = new em("", (byte) 15, 2);
        c = new em("", (byte) 8, 3);
    }

    public de() {
        this.f295a = new BitSet(1);
    }

    public int a() {
        return this.f293a;
    }

    public int a(de r3) {
        if (getClass().equals(r3.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m447a()).compareTo(Boolean.valueOf(r3.m447a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m447a() == false) goto L14;
        int r1 = eg.a(this.f293a, r3.f293a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r3.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r4 = eg.a(this.f296a, r3.f296a);
        if (r4 == 0) goto L22;
        return r4;
    L22:
        int r5 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r3.c()));
        if (r5 == 0) goto L26;
        return r5;
    L26:
        if (c() == false) goto L30;
        int r6 = eg.a(this.f294a, r3.f294a);
        if (r6 == 0) goto L32;
        return r6;
    L32:
        return 0;
    L30:
        return 0;
    L5:
        return getClass().getName().compareTo(r3.getClass().getName());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dc m445a() {
        return this.f294a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m446a() {
        if (this.f296a == null) goto L6;
        return;
    L6:
        throw new eq("Required field 'configItems' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r5) {
        r5.mo571a();
    L3:
        em r0 = r5.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        short r2 = r0.f595a;
        if (r2 != 1) goto L14;
        if (r1 == 8) goto L28;
    L17:
        es.a(r5, r1);
    L29:
        r5.g();
        goto L3
    L28:
        this.f293a = r5.mo565a();
        a(true);
        goto L29
    L14:
        if (r2 == 2) goto L21;
        if (r2 != 3) goto L17;
        if (r1 != 8) goto L17;
        this.f294a = dc.a(r5.mo565a());
        goto L29
    L21:
        if (r1 != 15) goto L17;
        en r3 = r5.mo568a();
        this.f296a = new ArrayList(r3.f596a);
        int r4 = 0;
    L24:
        if (r4 >= r3.f596a) goto L26;
        dg r6 = new dg();
        r6.a(r5);
        this.f296a.add(r6);
        r4 = r4 + 1;
        goto L24
    L26:
        r5.i();
        goto L29
    L5:
        r5.f();
        if (m447a() == false) goto L10;
        m446a();
        return;
    L10:
        throw new eq("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f295a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m447a() {
        return this.f295a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m448a(de r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.f293a == r4.f293a) goto L8;
        return false;
    L8:
        boolean r1 = b();
        boolean r2 = r4.b();
        if (r1 == true) goto L11;
        if (r2 == true) goto L11;
    L17:
        boolean r3 = c();
        boolean r5 = r4.c();
        if (r3 == true) goto L20;
        if (r5 == true) goto L20;
        return true;
    L20:
        if (r3 == false) goto L28;
        if (r5 == false) goto L28;
        if (this.f294a.equals(r4.f294a) == true) goto L29;
        return false;
    L29:
        return true;
    L28:
        return false;
    L11:
        if (r1 == false) goto L28;
        if (r2 == false) goto L28;
        if (this.f296a.equals(r4.f296a) == true) goto L17;
        return false;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m446a();
        r4.a(f292a);
        r4.a(a);
        r4.mo576a(this.f293a);
        r4.b();
        if (this.f296a == null) goto L10;
        r4.a(b);
        r4.a(new en((byte) 12, this.f296a.size()));
        Iterator<dg> r0 = this.f296a.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().b(r4);
        goto L6
    L8:
        r4.e();
        r4.b();
    L10:
        if (this.f294a != null) goto L12;
    L14:
        r4.c();
        r4.mo575a();
        return;
    L12:
        if (c() == false) goto L14;
        r4.a(c);
        r4.mo576a(this.f294a.a());
        r4.b();
        goto L14
    }

    public boolean b() {
        if (this.f296a == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean c() {
        if (this.f294a == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((de) r1);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof de) == true) goto L8;
        return false;
    L8:
        return m448a((de) r3);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("NormalConfig(");
        r0.append("version:");
        r0.append(this.f293a);
        r0.append(", ");
        r0.append("configItems:");
        List<dg> r2 = this.f296a;
        if (r2 != null) goto L5;
        r0.append("null");
    L7:
        if (c() == false) goto L12;
        r0.append(", ");
        r0.append("type:");
        dc r1 = this.f294a;
        if (r1 != null) goto L11;
        r0.append("null");
        goto L12
    L11:
        r0.append(r1);
    L12:
        r0.append(")");
        return r0.toString();
    L5:
        r0.append(r2);
        goto L7
    }
}
