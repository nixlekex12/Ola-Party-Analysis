package com.yy.hiidostatis.api.sample;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final Map<String, String> a;
    private final Map<String, String> b;

    public a(String r3) {
        this.a = new HashMap();
        HashMap r0 = new HashMap();
        this.b = r0;
        r0.put("act", r3);
    }

    public a a(String r2, String r3) {
        this.b.put(r2, r3);
        return this;
    }

    public a b(Map<String, String> r2) {
        if (r2 != null) goto L4;
    L6:
        return this;
    L4:
        if (r2.isEmpty() == true) goto L6;
        this.a.putAll(r2);
        goto L6
    }

    public String toString() {
        return "SampleContent{raw=" + this.b + '}';
    }
}
