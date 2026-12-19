package com.yy.hiidostatis.defs.listener;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.defs.obj.Act;
import com.yy.hiidostatis.inner.util.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private Map<com.yy.hiidostatis.defs.interf.a, d> a;
    private e b;

    public b() {
        this.a = new HashMap();
    }

    public d a(d r5) {
        d r0 = this.a.put(r5.a(), r5);
        com.yy.hiidostatis.inner.util.log.c.m(this, "add ActListener act[%s] new listener[%s],old listener[%s]", new Object[]{r5.a(), r5, r5});
        return r0;
    }

    public StatisContent b(Act r8, d r9) {
        StatisContent r0 = null;
        if (r9 != null) goto L5;
    L33:
        e r10 = this.b;
        if (r10 == null) goto L49;
        Map<String, String> r11 = r10.a(r8);
        if (r11 == null) goto L49;
        if (r11.isEmpty() == true) goto L49;
        if (r0 != null) goto L41;
        r0 = new StatisContent();
    L41:
        Iterator<Map.Entry<String, String>> r12 = r11.entrySet().iterator();
    L43:
        if (r12.hasNext() == false) goto L49;
        Map.Entry<String, String> r13 = r12.next();
        if (n.c(r13.getKey()) == true) goto L43;
        if (n.c(r13.getValue()) == true) goto L43;
        r0.h(r13.getKey(), r13.getValue());
    L49:
        return r0;
    L5:
        if ((r9 instanceof a) == false) goto L19;
        a r1 = (a) r9;
        if (r1.e() != null) goto L9;
    L31:
        int r4 = 0;
    L32:
        com.yy.hiidostatis.inner.util.log.c.b(this, "getActAddition act[%s], listener[%s], ActAddition size[%d]", new Object[]{r9.a(), r9, Integer.valueOf(r4)});
        goto L33
    L9:
        if (r1.e().isEmpty() == true) goto L31;
        r0 = new StatisContent();
        r4 = r1.e().size();
        Iterator<Map.Entry<String, String>> r2 = r1.e().entrySet().iterator();
    L12:
        if (r2.hasNext() == false) goto L32;
        Map.Entry<String, String> r5 = r2.next();
        if (n.c(r5.getKey()) == true) goto L12;
        if (n.c(r5.getValue()) == true) goto L12;
        r0.h(r5.getKey(), r5.getValue());
        goto L12
    L19:
        if ((r9 instanceof c) == false) goto L31;
        c r3 = (c) r9;
        StatisContent r6 = new StatisContent();
        if (n.c(r3.c()) == true) goto L23;
        r6.h("bak1", r3.c());
        r4 = 1;
    L25:
        if (n.c(r3.b()) == true) goto L28;
        r6.h("bak2", r3.b());
        r4 = r4 + 1;
    L28:
        if (n.c(r3.d()) == true) goto L30;
        r6.h("bak3", r3.d());
        r4 = r4 + 1;
    L30:
        r0 = r6;
        goto L32
    L23:
        r4 = 0;
        goto L25
    }

    public d c(com.yy.hiidostatis.defs.interf.a r2) {
        return this.a.get(r2);
    }
}
