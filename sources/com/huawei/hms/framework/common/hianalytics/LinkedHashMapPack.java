package com.huawei.hms.framework.common.hianalytics;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class LinkedHashMapPack {
    private LinkedHashMap<String, String> map;

    public LinkedHashMapPack() {
        this.map = new LinkedHashMap();
    }

    public LinkedHashMap<String, String> getAll() {
        return this.map;
    }

    public LinkedHashMapPack put(String r4, long r5) {
        if (r4 == null) goto L4;
        this.map.put(r4, "" + r5);
    L4:
        return this;
    }

    public LinkedHashMapPack put(String r2, String r3) {
        if (r2 == null) goto L5;
        if (r3 == null) goto L5;
        this.map.put(r2, r3);
    L5:
        return this;
    }

    public LinkedHashMapPack put(String r2, boolean r3) {
        if (r2 == null) goto L7;
        if (r3 == false) goto L5;
        LinkedHashMap<String, String> r4 = this.map;
        String r0 = "1";
    L6:
        r4.put(r2, r0);
        goto L7
    L5:
        r4 = this.map;
        r0 = "0";
    L7:
        return this;
    }

    public LinkedHashMapPack putIfNotDefault(String r2, long r3, long r5) {
        if (r3 != r5) goto L6;
        return this;
    L6:
        return put(r2, r3);
    }
}
