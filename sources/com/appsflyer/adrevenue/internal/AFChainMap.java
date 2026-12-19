package com.appsflyer.adrevenue.internal;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AFChainMap<K, V> extends HashMap<K, V> {
    public AFChainMap() {
    }

    public AFChainMap<K, V> place(K r1, V r2) {
        put(r1, r2);
        return this;
    }
}
