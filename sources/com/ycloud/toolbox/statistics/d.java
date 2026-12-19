package com.ycloud.toolbox.statistics;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private long a;

    public d() {
        this.a = System.currentTimeMillis();
    }

    public long a() {
        return System.currentTimeMillis() - this.a;
    }
}
