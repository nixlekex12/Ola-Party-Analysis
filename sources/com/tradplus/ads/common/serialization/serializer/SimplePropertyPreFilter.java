package com.tradplus.ads.common.serialization.serializer;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SimplePropertyPreFilter implements PropertyPreFilter {
    private final Class<?> clazz;
    private final Set<String> excludes;
    private final Set<String> includes;
    private int maxLevel;

    public SimplePropertyPreFilter(Class<?> r4, String... r5) {
        this.includes = new HashSet();
        this.excludes = new HashSet();
        int r0 = 0;
        this.maxLevel = 0;
        this.clazz = r4;
        int r6 = r5.length;
    L3:
        if (r0 >= r6) goto L8;
        String r1 = r5[r0];
        if (r1 == null) goto L7;
        this.includes.add(r1);
    L7:
        r0 = r0 + 1;
        goto L3
    }

    public SimplePropertyPreFilter(String... r2) {
        this(null, r2);
    }

    @Override // com.tradplus.ads.common.serialization.serializer.PropertyPreFilter
    public boolean apply(JSONSerializer r4, Object r5, String r6) {
        if (r5 != null) goto L5;
        return true;
    L5:
        Class<?> r1 = this.clazz;
        if (r1 == null) goto L11;
        if (r1.isInstance(r5) == true) goto L11;
        return true;
    L11:
        if (this.excludes.contains(r6) == false) goto L14;
        return false;
    L14:
        if (this.maxLevel <= 0) goto L22;
        SerialContext r7 = r4.context;
        int r8 = 0;
    L16:
        if (r7 == null) goto L22;
        r8 = r8 + 1;
        if (r8 > this.maxLevel) goto L19;
        r7 = r7.parent;
        goto L16
    L19:
        return false;
    L22:
        if (this.includes.size() != 0) goto L24;
    L27:
        return true;
    L24:
        if (this.includes.contains(r6) == true) goto L27;
        return false;
    }

    public Class<?> getClazz() {
        return this.clazz;
    }

    public Set<String> getExcludes() {
        return this.excludes;
    }

    public Set<String> getIncludes() {
        return this.includes;
    }

    public int getMaxLevel() {
        return this.maxLevel;
    }

    public void setMaxLevel(int r1) {
        this.maxLevel = r1;
    }
}
