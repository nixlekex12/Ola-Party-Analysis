package com.ycloud.gpuimagefilter.filter;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    private k a;

    public m() {
        this.a = h.r().i();
    }

    public int a(int r5, String r6) {
        if (r6 != null) goto L4;
        r6 = "-1";
    L4:
        int r0 = this.a.a(r5, r6);
        int r1 = this.a.d(r0, com.ycloud.gpuimagefilter.param.p.a(r5));
        if (r0 < 0) goto L9;
        com.ycloud.toolbox.log.c.l("ImageFilterSessionWrapper", "addFilter filterId=" + r0 + ",paramId=" + r1 + ",filterType=" + r5 + ",filterGroupType=" + r6);
        return r0;
    L9:
        return com.ycloud.gpuimagefilter.utils.m.a;
    }

    public int b() {
        return this.a.i();
    }

    public void c(int r3) {
        com.ycloud.toolbox.log.c.l("ImageFilterSessionWrapper", "[PlayerFilter]removeFilter, filterId=" + r3);
        if (r3 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r3);
        return;
    }

    public void d(int r4, Map<Integer, Object> r5) {
        if (r4 == com.ycloud.gpuimagefilter.utils.m.a) goto L21;
        k r0 = this.a;
        if (r0 == null) goto L21;
        List<com.ycloud.gpuimagefilter.param.c> r1 = r0.h(r4);
        if (r1 != null) goto L11;
        com.ycloud.toolbox.log.c.e("ImageFilterSessionWrapper", "updateFilterConf error, paramLilst is null");
        return;
    L11:
        com.ycloud.gpuimagefilter.param.c r2 = r1.get(0);
        if (r2 != null) goto L15;
        com.ycloud.toolbox.log.c.e("ImageFilterSessionWrapper", "updateFilterConf error, param is null");
        return;
    L15:
        r2.mOPType = 0;
        Iterator<Map.Entry<Integer, Object>> r6 = r5.entrySet().iterator();
    L17:
        if (r6.hasNext() == false) goto L19;
        r2.updateWithConf(r6.next());
        goto L17
    L19:
        this.a.j(r4, r2.mParameterID, r2);
        return;
    L21:
        com.ycloud.toolbox.log.c.e("ImageFilterSessionWrapper", "updateFilterConf error, filterId is invalid");
    }
}
