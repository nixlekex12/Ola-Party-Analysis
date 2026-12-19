package com.yy.hiidostatis.api.sample;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private final CopyOnWriteArrayList<b> a;

    public c() {
        this.a = new CopyOnWriteArrayList();
    }

    public boolean a(a r4) {
        Iterator<b> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().a(r4) == true) goto L4;
        com.yy.hiidostatis.inner.util.log.c.b(this, "discard sample content %s", new Object[]{r4});
        return false;
    L9:
        return true;
    }
}
