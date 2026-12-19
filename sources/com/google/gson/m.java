package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends k {
    private final LinkedTreeMap<String, k> a;

    public m() {
        this.a = new LinkedTreeMap();
    }

    public Set<Map.Entry<String, k>> entrySet() {
        return this.a.entrySet();
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r2 instanceof m) == true) goto L6;
    L8:
        return false;
    L6:
        if (((m) r2).a.equals(this.a) == false) goto L8;
        goto L8
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void l(String r2, k r3) {
        LinkedTreeMap<String, k> r0 = this.a;
        if (r3 != null) goto L5;
        r3 = l.a;
    L5:
        r0.put(r2, r3);
    }

    public void m(String r2, Boolean r3) {
        if (r3 != null) goto L4;
        k r4 = l.a;
    L5:
        l(r2, r4);
        return;
    L4:
        r4 = new o(r3);
        goto L5
    }

    public void n(String r2, Number r3) {
        if (r3 != null) goto L4;
        k r4 = l.a;
    L5:
        l(r2, r4);
        return;
    L4:
        r4 = new o(r3);
        goto L5
    }

    public void o(String r2, String r3) {
        if (r3 != null) goto L4;
        k r4 = l.a;
    L5:
        l(r2, r4);
        return;
    L4:
        r4 = new o(r3);
        goto L5
    }

    public k p(String r2) {
        return this.a.get(r2);
    }

    public h q(String r2) {
        return (h) this.a.get(r2);
    }

    public m r(String r2) {
        return (m) this.a.get(r2);
    }

    public o s(String r2) {
        return (o) this.a.get(r2);
    }

    public int size() {
        return this.a.size();
    }
}
