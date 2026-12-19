package com.applovin.impl;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class za extends g implements Serializable {
    final Object a;
    final Object b;

    za(Object r1, Object r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.applovin.impl.g, java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // com.applovin.impl.g, java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r1) {
        throw new UnsupportedOperationException();
    }
}
