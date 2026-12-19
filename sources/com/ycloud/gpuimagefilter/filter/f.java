package com.ycloud.gpuimagefilter.filter;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private k a;

    public f() {
        this.a = h.r().i();
    }

    public f(int r2) {
        this.a = h.r().j(r2);
    }

    public int a(int r5, String r6) {
        if (r6 != null) goto L4;
        r6 = "-1";
    L4:
        int r0 = this.a.a(r5, r6);
        int r1 = this.a.d(r0, com.ycloud.gpuimagefilter.param.p.a(r5));
        if (r0 < 0) goto L9;
        com.ycloud.toolbox.log.c.l("FFmpegFilterSessionWrapper", "addFilter filterId=" + r0 + ",paramId=" + r1 + ",filterType=" + r5 + ",filterGroupType=" + r6);
        return r0;
    L9:
        return com.ycloud.gpuimagefilter.utils.m.a;
    }

    public int b() {
        return this.a.i();
    }

    public void c(String r3) {
        this.a.c(r3, true);
    }

    public void d(int r10, Map<Integer, Object> r11) {
        if (r10 == com.ycloud.gpuimagefilter.utils.m.a) goto L23;
        k r0 = this.a;
        if (r0 == null) goto L23;
        List<com.ycloud.gpuimagefilter.param.c> r1 = r0.h(r10);
        if (r1 != null) goto L11;
        com.ycloud.toolbox.log.c.e("FFmpegFilterSessionWrapper", "updateFilterConf error, paramLilst is null");
        return;
    L11:
        com.ycloud.gpuimagefilter.param.c r2 = r1.get(0);
        if (r2 != null) goto L15;
        com.ycloud.toolbox.log.c.e("FFmpegFilterSessionWrapper", "updateFilterConf error, param is null");
        return;
    L15:
        int r3 = this.a.g(Integer.valueOf(r10)).a;
        r2.mOPType = 0;
        Iterator<Map.Entry<Integer, Object>> r12 = r11.entrySet().iterator();
    L17:
        if (r12.hasNext() == false) goto L21;
        Map.Entry<Integer, Object> r4 = r12.next();
        r2.updateWithConf(r4);
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == false) goto L17;
        h.r().C(this.a.i(), r3, r4.getKey(), r4.getValue(), r2);
        goto L17
    L21:
        this.a.j(r10, r2.mParameterID, r2);
        return;
    L23:
        com.ycloud.toolbox.log.c.e("FFmpegFilterSessionWrapper", "updateFilterConf error, filterId is invalid");
    }
}
