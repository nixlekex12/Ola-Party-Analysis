package com.yy.mediaframework.utils;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class RefBase {
    private AtomicInteger mRefCnt;

    public RefBase() {
        this.mRefCnt = new AtomicInteger(0);
        addRef();
    }

    public int addRef() {
        return this.mRefCnt.addAndGet(1);
    }

    public int decRef() {
        int r0 = this.mRefCnt.decrementAndGet();
        if (r0 == 0) goto L5;
        return r0;
    L5:
        free();
        return 0;
    }

    public void free() {
    }
}
