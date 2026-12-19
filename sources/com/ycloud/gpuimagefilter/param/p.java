package com.ycloud.gpuimagefilter.param;

/* JADX INFO: loaded from: classes4.dex */
public class p {
    public static c a(int r3) {
        com.ycloud.gpuimagefilter.utils.g r4 = com.ycloud.gpuimagefilter.filter.h.r().n(r3);
        if (r4 == null) goto L17;
        Class r5 = r4.b;
        if (r5 == null) goto L18;
        return (c) r5.newInstance();
    L8:
        e = e;
        e.printStackTrace();
        StringBuilder r2 = new StringBuilder();
    L12:
        r2.append("[exception]: ");
        r2.append(e.toString());
        com.ycloud.toolbox.log.c.e("ParamUtil", r2.toString());
        return null;
    L10:
        e = e;
        e.printStackTrace();
        r2 = new StringBuilder();
        goto L12
    L18:
        return null;
    L17:
        return null;
    }
}
