package com.bykv.vk.openvk.preload.a;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public com.bykv.vk.openvk.preload.a.b.d a;
    public s b;
    public e c;
    public final Map<Type, h<?>> d;
    public final List<u> e;
    public final List<u> f;
    public boolean g;
    public String h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    public g() {
        this.a = com.bykv.vk.openvk.preload.a.b.d.a;
        this.b = s.a;
        this.c = d.a;
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = false;
        this.i = 2;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
    }

    public final g a(Type r2, Object r3) {
        com.bykv.vk.openvk.preload.a.b.a.a(true);
        this.e.add(com.bykv.vk.openvk.preload.a.b.a.n.a(com.bykv.vk.openvk.preload.a.c.a.a(r2), (t) r3));
        return this;
    }
}
