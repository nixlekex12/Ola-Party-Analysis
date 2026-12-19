package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class n5 {

    @NotNull
    public static final n5 a = null;

    @NotNull
    public static final CopyOnWriteArrayList<WeakReference<a>> b = null;

    @NotNull
    public static AtomicBoolean c;

    @NotNull
    public static final b d = null;

    public interface a {
        void a();
    }

    public static final class b implements h7.a {
        public b() {
        }

        @Override // com.inmobi.media.h7.a
        public void a() {
            Iterator<T> r0 = n5.b.iterator();     // Catch: Exception -> L10
        L4:
            if (r0.hasNext() == false) goto L21;
            a r1 = (a) ((WeakReference) r0.next()).get();     // Catch: Exception -> L10
            if (r1 == null) goto L4;
            r1.a();     // Catch: Exception -> L10
            goto L4
        L21:
            return;
        L10:
            e = move-exception;
            w5.a.a(new g2(e));
        }
    }

    static {
        a = new n5();
        b = new CopyOnWriteArrayList();
        c = new AtomicBoolean(false);
        d = new b();
    }

    public n5() {
    }

    public static final void c() {
        h7 r0 = nc.a.e();
        b r1 = d;
        r0.getClass();
        Intrinsics.checkNotNullParameter(r1, "listener");
        r0.b = r1;
    }

    @NotNull
    public final List<lc> a() {
        ArrayList r0 = new ArrayList();
        q7.a r1 = q7.a;
        ArrayList r2 = new ArrayList();
        Iterator<WeakReference<rb>> r3 = q7.b.iterator();     // Catch: Exception -> L11
    L5:
        if (r3.hasNext() == false) goto L13;
        rb r4 = r3.next().get();     // Catch: Exception -> L11
        if (r4 == null) goto L5;
        r2.add(r4);     // Catch: Exception -> L11
    L13:
        Iterator r5 = r2.iterator();
    L15:
        if (r5.hasNext() == false) goto L17;
        r0.add(new mc((rb) r5.next()));
        goto L15
    L17:
        return r0;
    L11:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L13
    }

    public final void a(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "finishListener");
        if (c.getAndSet(true) == true) goto L5;
        b();
    L5:
        CopyOnWriteArrayList<WeakReference<a>> r0 = b;
        r0.add(new WeakReference(r3));
        Iterator<WeakReference<a>> r4 = r0.iterator();     // Catch: Exception -> L13
    L8:
        if (r4.hasNext() == false) goto L23;
        WeakReference<a> r1 = r4.next();     // Catch: Exception -> L13
        if (r1.get() != null) goto L8;
        b.remove(r1);     // Catch: Exception -> L13
        goto L8
    L23:
        return;
    L13:
        e = move-exception;
        w5.a.a(new g2(e));
    }

    public final void b() {
        me.a(new ei());
    }
}
