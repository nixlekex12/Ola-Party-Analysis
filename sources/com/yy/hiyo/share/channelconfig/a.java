package com.yy.hiyo.share.channelconfig;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.e0;
import com.yy.base.utils.j;
import com.yy.base.utils.r;
import com.yy.hiyo.bbs.base.service.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class a implements d {
    private Map<String, List<com.yy.hiyo.share.base.a>> a;
    private volatile Boolean b;

    public a() {
        this.a = new HashMap();
        this.b = null;
        f();
    }

    private boolean g() {
        if (this.b != null) goto L5;
        g r0 = (g) ServiceManagerProxy.getService(g.class);
        if (r0 == null) goto L12;
        com.yy.hiyo.bbs.base.bean.b r1 = r0.w1().f();
        if (r1 == null) goto L12;
        this.b = Boolean.valueOf(r1.z());
    L12:
        if (this.b != null) goto L16;
        return false;
    L16:
        return this.b.booleanValue();
    L5:
        return this.b.booleanValue();
    }

    public void a(String r2, List<com.yy.hiyo.share.base.a> r3) {
        if (r3 != null) goto L5;
        r3 = Collections.emptyList();
    L5:
        if (r.e(r2) == true) goto L8;
        this.a.put(r2, r3);
        return;
    }

    public void b(String r6, int[] r7) {
        if (r7 == null) goto L9;
        ArrayList r0 = new ArrayList(r7.length);
        int r1 = r7.length;
        int r2 = 0;
    L4:
        if (r2 >= r1) goto L10;
        int r3 = r7[r2];
        if (d(r3) == false) goto L8;
        r0.add(com.yy.hiyo.share.c.f(r3));
    L8:
        r2 = r2 + 1;
    L10:
        a(r6, r0);
        return;
    L9:
        r0 = null;
        goto L10
    }

    public int[] c(int... r1) {
        return r1;
    }

    protected boolean d(int r3) {
        if (r3 != (-1)) goto L5;
        return false;
    L5:
        if (r3 != 11) goto L10;
        if (j.h() == true) goto L10;
        return false;
    L10:
        if (r3 != 7) goto L20;
        if (j.a() == true) goto L20;
        if (j.b() == true) goto L20;
        if (e0.b() == true) goto L20;
        return com.yy.appbase.envsetting.a.j().m();
    L20:
        if (r3 == 17) goto L22;
        return true;
    L22:
        return g();
    }

    protected List<com.yy.hiyo.share.base.a> e() {
        return Collections.emptyList();
    }

    protected void f() {
        throw null;
    }

    @Override // com.yy.hiyo.share.channelconfig.d
    public List<com.yy.hiyo.share.base.a> r0(com.yy.hiyo.share.base.f r2) {
        if (r2 == null) goto L4;
        List<com.yy.hiyo.share.base.a> r3 = this.a.get(r2.cE());
        if (r3 == null) goto L8;
        return r3;
    L8:
        return e();
    L4:
        return e();
    }
}
