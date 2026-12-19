package com.yy.hiyo.share.channelconfig;

import com.yy.hiyo.share.base.ShareChannelIdDef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class b extends c {
    public b(Map<String, List<String>> r1) {
        i(r1);
    }

    private List<com.yy.hiyo.share.base.a> h(List<String> r4) {
        if (r4 == null) goto L9;
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<String> r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L16;
        int r1 = ShareChannelIdDef.a(r5.next());
        if (d(r1) == false) goto L5;
        r0.add(com.yy.hiyo.share.c.f(r1));
        goto L5
    L16:
        return r0;
    L9:
        return null;
    }

    protected void i(Map<String, List<String>> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<Map.Entry<String, List<String>>> r4 = r3.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        Map.Entry<String, List<String>> r0 = r4.next();
        List<com.yy.hiyo.share.base.a> r1 = h(r0.getValue());
        a(r0.getKey(), r1);
        goto L6
    }
}
