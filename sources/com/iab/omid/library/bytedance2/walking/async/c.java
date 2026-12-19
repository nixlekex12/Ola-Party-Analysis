package com.iab.omid.library.bytedance2.walking.async;

import com.yy.base.taskexecutor.hook.g;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class c implements b.a {
    private final BlockingQueue<Runnable> a;
    private final ThreadPoolExecutor b;
    private final ArrayDeque<b> c;
    private b d;

    public c() {
        this.c = new ArrayDeque();
        this.d = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.a = r7;
        this.b = new g(1, 1, 1, TimeUnit.SECONDS, r7, "\u200bcom.iab.omid.library.bytedance2.walking.async.c", "com.iab.omid.library.bytedance2.walking.async.c#<init>");
    }

    private void a() {
        b r0 = this.c.poll();
        this.d = r0;
        if (r0 == null) goto L6;
        r0.a(this.b);
        return;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.a
    public void a(b r1) {
        this.d = null;
        a();
    }

    public void b(b r2) {
        r2.a(this);
        this.c.add(r2);
        if (this.d != null) goto L6;
        a();
        return;
    }
}
