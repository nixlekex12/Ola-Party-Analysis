package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class fs {
    public static final fs f = null;
    private final fs a;
    private final String b;
    private final Map c;
    protected String d;
    protected final List e;

    static {
        f = new fs();
    }

    private fs() {
        this.a = null;
        this.b = "";
        this.c = Collections.emptyMap();
        this.d = "";
        this.e = Collections.emptyList();
    }

    public fs(String r1, Map r2, fs r3) {
        this.a = r3;
        this.b = r1;
        this.c = Collections.unmodifiableMap(r2);
        this.e = new ArrayList();
    }

    public List a(String r5) {
        if (r5 == null) goto L11;
        ArrayList r0 = new ArrayList(this.e.size());
        Iterator r1 = this.e.iterator();
    L5:
        if (r1.hasNext() == false) goto L9;
        fs r2 = (fs) r1.next();
        if (r5.equalsIgnoreCase(r2.c()) == false) goto L5;
        r0.add(r2);
        goto L5
    L9:
        return r0;
    L11:
        throw new IllegalArgumentException("No name specified.");
    }

    public Map a() {
        return this.c;
    }

    public fs b(String r4) {
        if (r4 == null) goto L15;
        if (this.e.size() <= 0) goto L12;
        ArrayList r0 = new ArrayList();
        r0.add(this);
    L7:
        if (r0.isEmpty() == true) goto L18;
        fs r2 = (fs) r0.get(0);
        r0.remove(0);
        if (r4.equalsIgnoreCase(r2.c()) == true) goto L10;
        r0.addAll(r2.b());
        goto L7
    L10:
        return r2;
    L18:
        return null;
    L12:
        return null;
    L15:
        throw new IllegalArgumentException("No name specified.");
    }

    public List b() {
        return Collections.unmodifiableList(this.e);
    }

    public fs c(String r4) {
        if (r4 == null) goto L12;
        Iterator r0 = this.e.iterator();
    L5:
        if (r0.hasNext() == false) goto L9;
        fs r1 = (fs) r0.next();
        if (r4.equalsIgnoreCase(r1.c()) == false) goto L5;
        return r1;
    L9:
        return null;
    L12:
        throw new IllegalArgumentException("No name specified.");
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.d;
    }

    public String toString() {
        return "XmlNode{elementName='" + this.b + "', text='" + this.d + "', attributes=" + this.c + '}';
    }
}
