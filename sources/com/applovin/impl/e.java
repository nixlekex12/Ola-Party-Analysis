package com.applovin.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class e extends f implements ac {
    protected e(Map r1) {
        super(r1);
    }

    @Override // com.applovin.impl.f
    Collection a(Object r2, Collection r3) {
        return a(r2, (List) r3, null);
    }

    @Override // com.applovin.impl.h, com.applovin.impl.pf
    public Map a() {
        return super.a();
    }

    @Override // com.applovin.impl.f
    Collection c(Collection r1) {
        return Collections.unmodifiableList((List) r1);
    }

    @Override // com.applovin.impl.h
    public boolean equals(Object r1) {
        return super.equals(r1);
    }

    @Override // com.applovin.impl.f, com.applovin.impl.pf
    public boolean put(Object r1, Object r2) {
        return super.put(r1, r2);
    }
}
