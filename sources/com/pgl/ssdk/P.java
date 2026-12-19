package com.pgl.ssdk;

import com.pgl.ssdk.O;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class P<T extends O> {
    private BlockingQueue<T> a;

    private P(int r1) {
        this.a = new LinkedBlockingQueue();
    }

    public static P a(int r1) {
        return new P(r1);
    }

    public T a() {
        return this.a.poll();
    }
}
