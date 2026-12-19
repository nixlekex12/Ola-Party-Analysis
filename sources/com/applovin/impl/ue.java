package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ue {
    private final List a;

    public interface a {
        void a(be r1);
    }

    public ue() {
        this.a = Collections.synchronizedList(new ArrayList());
    }

    public void a(be r3) {
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((a) r0.next()).a(r3);
        goto L4
    }

    public void a(a r2) {
        this.a.add(r2);
    }

    public void b(a r2) {
        this.a.remove(r2);
    }
}
