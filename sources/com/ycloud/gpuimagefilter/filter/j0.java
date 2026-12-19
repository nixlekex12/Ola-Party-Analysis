package com.ycloud.gpuimagefilter.filter;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j0 {
    private static final String b = "j0";
    private k a;

    static {
    }

    public j0() {
        this.a = h.r().i();
    }

    public int a(int r6, String r7) {
        if (r7 != null) goto L4;
        r7 = "-1";
    L4:
        int r0 = this.a.a(r6, r7);
        int r1 = this.a.d(r0, com.ycloud.gpuimagefilter.param.p.a(r6));
        if (r0 < 0) goto L9;
        com.ycloud.toolbox.log.c.l(b, "addFilter filterId=" + r0 + ",paramId=" + r1 + ",filterType=" + r6 + ",filterGroupType=" + r7);
        return r0;
    L9:
        return com.ycloud.gpuimagefilter.utils.m.a;
    }

    public void b() {
        com.ycloud.toolbox.log.c.l(b, "[PlayerFilter]clearFilterActions.");
        this.a.e();
    }

    public String c() {
        return this.a.f();
    }

    public int d() {
        return this.a.i();
    }

    public void e(int r4) {
        com.ycloud.toolbox.log.c.l(b, "[PlayerFilter]removeFilter, filterId=" + r4);
        if (r4 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r4);
        return;
    }

    public void f(com.ycloud.gpuimagefilter.utils.u r4) {
        String r0 = b;
        StringBuilder r1 = new StringBuilder();
        r1.append("setFilterInfoListener:");
        if (r4 != null) goto L5;
        String r2 = "null";
    L6:
        r1.append(r2);
        com.ycloud.toolbox.log.c.l(r0, r1.toString());
        this.a.o(r4);
        return;
    L5:
        r2 = "new listener";
        goto L6
    }

    public void g(int r10, Map<Integer, Object> r11) {
        if (r10 != com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.toolbox.log.c.e(b, "updateFilterConf error, filterId is invalid");
        return;
    L6:
        List<com.ycloud.gpuimagefilter.param.c> r0 = this.a.h(r10);
        if (r0 != null) goto L9;
    L23:
        com.ycloud.toolbox.log.c.e(b, "updateFilterConf error, getFilterParameters is null");
        return;
    L9:
        if (r0.isEmpty() == true) goto L23;
        com.ycloud.gpuimagefilter.param.c r1 = this.a.h(r10).get(0);
        if (r1 != null) goto L15;
        com.ycloud.toolbox.log.c.e(b, "updateFilterConf error, param is null");
        return;
    L15:
        int r8 = this.a.g(Integer.valueOf(r10)).a;
        r1.mOPType = 0;
        Iterator<Map.Entry<Integer, Object>> r12 = r11.entrySet().iterator();
    L17:
        if (r12.hasNext() == false) goto L21;
        Map.Entry<Integer, Object> r2 = r12.next();
        r1.updateWithConf(r2);
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == false) goto L17;
        h.r().C(this.a.i(), r8, r2.getKey(), r2.getValue(), r1);
        goto L17
    L21:
        this.a.j(r10, r1.mParameterID, r1);
    }
}
