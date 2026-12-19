package com.yy.hiidostatis.defs.obj;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class EventInfo extends Info<EventElementInfo> {
    private static final long serialVersionUID = -2909020670205500872L;

    public EventInfo() {
    }

    private long parseAsInt(String r3) {
        return Long.parseLong(r3);
    L4:
        com.yy.hiidostatis.inner.util.log.c.c(this, "Failed to parse %s as number", new Object[]{r3});
        return 1;
    }

    public int getRealElemCount() {
        Iterator<EventElementInfo> r0 = iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        EventElementInfo r2 = r0.next();
        if (r2.ctype == 1) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        r1 = (int) (((long) r1) + parseAsInt(r2.cvalue));
        goto L4
    L9:
        return r1;
    }
}
