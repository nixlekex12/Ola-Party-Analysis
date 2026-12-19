package com.bykv.vk.openvk.preload.b;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class g<T> extends d<List<T>, T> {
    public g() {
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* synthetic */ Object a(final b r13, Object r14) throws Throwable {
        List r15 = (List) r14;
        final CountDownLatch r7 = new CountDownLatch(r15.size());
        final CopyOnWriteArrayList r8 = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList r9 = new CopyOnWriteArrayList();
        Iterator r16 = r15.iterator();
    L4:
        if (r16.hasNext() == false) goto L6;
        final Object r3 = r16.next();
        com.bykv.vk.openvk.preload.geckox.b.c().execute(new AnonymousClass1(this, r13, r3, r8, r9, r7));
        goto L4
    L6:
        r7.await();
        if (r9.isEmpty() == false) goto L10;
        return r8;
    L10:
        throw new com.bykv.vk.openvk.preload.b.a.a(r9);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    protected final void a(Object... r3) {
        super.a(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.length != 1) goto L12;
        if ((r3[0] instanceof Executor) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
    L12:
        throw new IllegalArgumentException("ParallelInterceptor only need one param");
    }
}
