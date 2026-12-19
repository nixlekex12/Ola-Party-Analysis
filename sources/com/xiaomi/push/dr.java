package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class dr implements ef<dr, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f425a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<dg> f426a;

    static {
        f425a = new eu("XmPushActionCustomConfig");
        a = new em("", (byte) 15, 1);
    }

    public dr() {
    }

    public int a(dr r3) {
        if (getClass().equals(r3.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m505a()).compareTo(Boolean.valueOf(r3.m505a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m505a() == false) goto L14;
        int r4 = eg.a(this.f426a, r3.f426a);
        if (r4 == 0) goto L16;
        return r4;
    L16:
        return 0;
    L14:
        return 0;
    L5:
        return getClass().getName().compareTo(r3.getClass().getName());
    }

    public List<dg> a() {
        return this.f426a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m504a() {
        if (this.f426a == null) goto L6;
        return;
    L6:
        throw new eq("Required field 'customConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r5) {
        r5.mo571a();
    L3:
        em r0 = r5.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        if (r0.f595a == 1) goto L11;
    L9:
        es.a(r5, r1);
    L17:
        r5.g();
        goto L3
    L11:
        if (r1 != 15) goto L9;
        en r2 = r5.mo568a();
        this.f426a = new ArrayList(r2.f596a);
        int r3 = 0;
    L14:
        if (r3 >= r2.f596a) goto L16;
        dg r4 = new dg();
        r4.a(r5);
        this.f426a.add(r4);
        r3 = r3 + 1;
        goto L14
    L16:
        r5.i();
        goto L17
    L5:
        r5.f();
        m504a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m505a() {
        if (this.f426a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m506a(dr r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        boolean r1 = m505a();
        boolean r2 = r4.m505a();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
        return true;
    L8:
        if (r1 == false) goto L16;
        if (r2 == false) goto L16;
        if (this.f426a.equals(r4.f426a) == true) goto L17;
        return false;
    L17:
        return true;
    L16:
        return false;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r4) {
        m504a();
        r4.a(f425a);
        if (this.f426a == null) goto L9;
        r4.a(a);
        r4.a(new en((byte) 12, this.f426a.size()));
        Iterator<dg> r0 = this.f426a.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().b(r4);
        goto L6
    L8:
        r4.e();
        r4.b();
    L9:
        r4.c();
        r4.mo575a();
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dr) r1);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dr) == true) goto L8;
        return false;
    L8:
        return m506a((dr) r3);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("XmPushActionCustomConfig(");
        r0.append("customConfigs:");
        List<dg> r1 = this.f426a;
        if (r1 != null) goto L5;
        r0.append("null");
    L6:
        r0.append(")");
        return r0.toString();
    L5:
        r0.append(r1);
        goto L6
    }
}
