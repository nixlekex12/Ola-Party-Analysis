package com.yy.hiyo.im.session.recommend;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class j {

    @NotNull
    private final List<d> a;

    public j() {
        this.a = r.p(new d[]{new e(), new f(), new b(), new c(), new i()});
    }

    public final void a(int r4) {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (r4 != ((d) r1).getType()) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L12:
        d r3 = (d) r1;
        if (r3 == null) goto L21;
        r3.b();
        return;
    L21:
        return;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @NotNull
    public final List<Integer> b() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        d r2 = (d) r1.next();
        if (r2.a() == false) goto L4;
        r0.add(Integer.valueOf(r2.getType()));
        goto L4
    L8:
        return r0;
    }
}
