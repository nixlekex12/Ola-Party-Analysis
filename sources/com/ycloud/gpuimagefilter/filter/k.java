package com.ycloud.gpuimagefilter.filter;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public int a;

    k(int r1) {
        this.a = r1;
    }

    public int a(int r3, String r4) {
        if (this.a != (-1)) goto L5;
        return -1;
    L5:
        return h.r().a(r3, r4, this.a);
    }

    public int b(int r3, String r4, int r5) {
        if (this.a != (-1)) goto L5;
        return -1;
    L5:
        return h.r().b(r3, r4, r5, this.a);
    }

    public List<Integer> c(String r3, boolean r4) {
        if (this.a != (-1)) goto L5;
        return null;
    L5:
        return h.r().c(r3, this.a, r4);
    }

    public int d(int r3, com.ycloud.gpuimagefilter.param.c r4) {
        if (this.a == (-1)) goto L6;
        int r5 = h.r().f(r3, r4, this.a);
        r4.mParameterID = r5;
        return r5;
    L6:
        return -1;
    }

    public void e() {
        if (this.a == (-1)) goto L6;
        h.r().h(this.a);
        return;
    }

    public String f() {
        if (this.a == (-1)) goto L21;
        com.ycloud.gpuimagefilter.utils.i r0 = new com.ycloud.gpuimagefilter.utils.i();
        ArrayList<com.ycloud.gpuimagefilter.utils.n> r1 = h.r().m(this.a);
        if (r1 == null) goto L19;
        ListIterator<com.ycloud.gpuimagefilter.utils.n> r2 = r1.listIterator();
    L8:
        if (r2.hasNext() == false) goto L19;
        com.ycloud.gpuimagefilter.utils.n r3 = r2.next();
        if (r3 == null) goto L8;
        com.ycloud.gpuimagefilter.param.c r4 = h(r3.c).get(0);     // Catch: Exception -> L17
        if (r4 == null) goto L8;
        if (r4.mVisible == false) goto L8;
        r0.a(r3);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "getFilterConfig exception:" + e.getMessage());
    L19:
        String r5 = r0.b();
        com.ycloud.toolbox.log.c.j(this, "getFilterConfig: filter num of this session=" + r0.b.size());
        return r5;
    L21:
        return null;
    }

    public com.ycloud.gpuimagefilter.utils.n g(Integer r3) {
        if (this.a != (-1)) goto L5;
        return null;
    L5:
        return h.r().o(r3, this.a);
    }

    public List<com.ycloud.gpuimagefilter.param.c> h(int r3) {
        if (this.a == (-1)) goto L8;
        com.ycloud.gpuimagefilter.utils.n r4 = g(Integer.valueOf(r3));
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.e();
    L8:
        return null;
    }

    public int i() {
        return this.a;
    }

    public boolean j(int r9, int r10, com.ycloud.gpuimagefilter.param.c r11) {
        if (this.a != (-1)) goto L5;
        return false;
    L5:
        return h.r().t(r9, r10, r11, this.a, true);
    }

    public void k() {
        if (this.a == (-1)) goto L6;
        h.r().E(this.a);
        return;
    }

    public boolean l(int r3) {
        if (this.a != (-1)) goto L5;
        return false;
    L5:
        return h.r().F(r3, this.a);
    }

    public int m(int r3, com.ycloud.gpuimagefilter.param.c r4) {
        if (this.a == (-1)) goto L6;
        int r5 = h.r().I(r3, r4, this.a);
        r4.mParameterID = r5;
        return r5;
    L6:
        return -1;
    }

    public void n() {
        if (this.a == (-1)) goto L6;
        h.r().J(this.a);
        return;
    }

    public void o(com.ycloud.gpuimagefilter.utils.u r3) {
        if (this.a == (-1)) goto L6;
        h.r().K(r3, this.a);
        return;
    }
}
