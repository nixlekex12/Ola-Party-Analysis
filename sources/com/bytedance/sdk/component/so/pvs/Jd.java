package com.bytedance.sdk.component.so.pvs;

import com.bytedance.sdk.component.so.pvs.vG;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class Jd<T extends vG> {
    private BlockingQueue<T> icD;
    private int pvs;

    private Jd(int r2) {
        this.icD = new LinkedBlockingQueue();
        this.pvs = r2;
    }

    public static Jd pvs(int r1) {
        return new Jd(r1);
    }

    public T pvs() {
        return this.icD.poll();
    }

    public boolean pvs(T r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        r4.pvs();
        if (this.icD.size() < this.pvs) goto L9;
        return false;
    L9:
        return this.icD.offer(r4);
    }
}
