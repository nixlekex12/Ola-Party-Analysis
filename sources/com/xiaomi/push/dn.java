package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class dn implements ef<dn, Object>, Serializable, Cloneable {
    private static final em a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final eu f387a = null;
    private static final em b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f388a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f389a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f390b;

    static {
        f387a = new eu("XmPushActionCheckClientInfo");
        a = new em("", (byte) 8, 1);
        b = new em("", (byte) 8, 2);
    }

    public dn() {
        this.f389a = new BitSet(2);
    }

    public int a(dn r3) {
        if (getClass().equals(r3.getClass()) == false) goto L5;
        int r0 = Boolean.valueOf(m484a()).compareTo(Boolean.valueOf(r3.m484a()));
        if (r0 == 0) goto L10;
        return r0;
    L10:
        if (m484a() == false) goto L14;
        int r1 = eg.a(this.f388a, r3.f388a);
        if (r1 == 0) goto L14;
        return r1;
    L14:
        int r2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r3.b()));
        if (r2 == 0) goto L18;
        return r2;
    L18:
        if (b() == false) goto L22;
        int r4 = eg.a(this.f390b, r3.f390b);
        if (r4 == 0) goto L24;
        return r4;
    L24:
        return 0;
    L22:
        return 0;
    L5:
        return getClass().getName().compareTo(r3.getClass().getName());
    }

    public dn a(int r1) {
        this.f388a = r1;
        a(true);
        return this;
    }

    public void a() {
    }

    @Override // com.xiaomi.push.ef
    public void a(ep r6) {
        r6.mo571a();
    L3:
        em r0 = r6.mo567a();
        byte r1 = r0.a;
        if (r1 == 0) goto L5;
        short r2 = r0.f595a;
        if (r2 != 1) goto L18;
        if (r1 == 8) goto L23;
    L19:
        es.a(r6, r1);
    L24:
        r6.g();
        goto L3
    L23:
        this.f388a = r6.mo565a();
        a(true);
        goto L24
    L18:
        if (r2 != 2) goto L19;
        if (r1 != 8) goto L19;
        this.f390b = r6.mo565a();
        b(true);
        goto L24
    L5:
        r6.f();
        if (m484a() == false) goto L14;
        if (b() == false) goto L12;
        a();
        return;
    L12:
        throw new eq("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
    L14:
        throw new eq("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean r3) {
        this.f389a.set(0, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m484a() {
        return this.f389a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m485a(dn r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.f388a == r4.f388a) goto L9;
        return false;
    L9:
        if (this.f390b == r4.f390b) goto L11;
        return false;
    L11:
        return true;
    }

    public dn b(int r1) {
        this.f390b = r1;
        b(true);
        return this;
    }

    @Override // com.xiaomi.push.ef
    public void b(ep r2) {
        a();
        r2.a(f387a);
        r2.a(a);
        r2.mo576a(this.f388a);
        r2.b();
        r2.a(b);
        r2.mo576a(this.f390b);
        r2.b();
        r2.c();
        r2.mo575a();
    }

    public void b(boolean r3) {
        this.f389a.set(1, r3);
    }

    public boolean b() {
        return this.f389a.get(1);
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return a((dn) r1);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof dn) == true) goto L8;
        return false;
    L8:
        return m485a((dn) r3);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f388a + ", pluginConfigVersion:" + this.f390b + ")";
    }
}
