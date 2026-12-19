package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements u, Cloneable {
    public static final d a = null;
    public double b;
    public int c;
    public boolean d;
    public boolean e;
    public List<com.bykv.vk.openvk.preload.a.b> f;
    public List<com.bykv.vk.openvk.preload.a.b> g;

    static {
        a = new d();
    }

    public d() {
        this.b = -1.0d;
        this.c = 136;
        this.d = true;
        this.f = Collections.emptyList();
        this.g = Collections.emptyList();
    }

    private d a() {
        return (d) super.clone();
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    private boolean a(com.bykv.vk.openvk.preload.a.a.d r5) {
        if (r5 != null) goto L4;
        return true;
    L4:
        if (r5.a() <= this.b) goto L9;
        return false;
    L9:
        return true;
    }

    private boolean a(com.bykv.vk.openvk.preload.a.a.e r5) {
        if (r5 != null) goto L4;
        return true;
    L4:
        if (r5.a() > this.b) goto L9;
        return false;
    L9:
        return true;
    }

    public static boolean b(Class<?> r1) {
        if (Enum.class.isAssignableFrom(r1) == false) goto L5;
        return false;
    L5:
        if (r1.isAnonymousClass() == false) goto L7;
        return true;
    L7:
        if (r1.isLocalClass() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean c(Class<?> r1) {
        if (r1.isMemberClass() == true) goto L5;
        return false;
    L5:
        if (d(r1) == true) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean d(Class<?> r0) {
        if ((r0.getModifiers() & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.a.u
    public final <T> t<T> a(final com.bykv.vk.openvk.preload.a.f r11, final com.bykv.vk.openvk.preload.a.c.a<T> r12) {
        boolean r0 = a(r12.b);
        if (r0 == false) goto L5;
    L8:
        final boolean r7 = true;
    L9:
        if (r0 == false) goto L11;
    L14:
        final boolean r6 = true;
    L15:
        if (r7 == true) goto L20;
        if (r6 == true) goto L20;
        return null;
    L20:
        return new AnonymousClass1(this, r6, r7, r11, r12);
    L11:
        if (a(false) == true) goto L14;
        r6 = false;
        goto L15
    L5:
        if (a(true) == true) goto L8;
        r7 = false;
        goto L9
    }

    public final boolean a(com.bykv.vk.openvk.preload.a.a.d r1, com.bykv.vk.openvk.preload.a.a.e r2) {
        if (a(r1) == true) goto L5;
        return false;
    L5:
        if (a(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean a(Class<?> r7) {
        if (this.b == (-1.0d)) goto L8;
        if (a((com.bykv.vk.openvk.preload.a.a.d) r7.getAnnotation(com.bykv.vk.openvk.preload.a.a.d.class), (com.bykv.vk.openvk.preload.a.a.e) r7.getAnnotation(com.bykv.vk.openvk.preload.a.a.e.class)) == true) goto L8;
        return true;
    L8:
        if (this.d == true) goto L13;
        if (c(r7) == false) goto L13;
        return true;
    L13:
        if (b(r7) == false) goto L15;
        return true;
    L15:
        return false;
    }

    public final boolean a(boolean r2) {
        if (r2 == false) goto L4;
        List<com.bykv.vk.openvk.preload.a.b> r3 = this.f;
    L5:
        Iterator<com.bykv.vk.openvk.preload.a.b> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        if (r4.next().b() == false) goto L7;
        return true;
    L12:
        return false;
    L4:
        r3 = this.g;
        goto L5
    }

    protected final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a();
    }
}
