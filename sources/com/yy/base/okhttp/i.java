package com.yy.base.okhttp;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends com.hiyo.grace.components.b {
    private final int a;

    public i(int r1) {
        this.a = r1;
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    public int retryTimes() {
        return this.a;
    }
}
