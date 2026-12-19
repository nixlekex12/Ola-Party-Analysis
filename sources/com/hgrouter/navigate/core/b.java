package com.hgrouter.navigate.core;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class b implements g {
    private final List<g> a;

    class a implements e {
        final /* synthetic */ Iterator a;
        final /* synthetic */ h b;
        final /* synthetic */ e c;
        final /* synthetic */ b d;

        a(b r1, Iterator r2, h r3, e r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.hgrouter.navigate.core.e
        public void onComplete(int r2) {
            this.c.onComplete(r2);
        }

        @Override // com.hgrouter.navigate.core.e
        public void z() {
            b.b(this.d, this.a, this.b, this.c);
        }
    }

    public b() {
        this.a = new LinkedList();
    }

    static /* bridge */ /* synthetic */ void b(b r0, Iterator r1, h r2, e r3) {
        r0.d(r1, r2, r3);
    }

    private void d(@NonNull Iterator<g> r5, @NonNull h r6, @NonNull e r7) {
        if (r5.hasNext() == false) goto L8;
        g r0 = r5.next();
        if (com.yy.base.a.c == false) goto L7;
        com.yy.base.a.l("ChainedInterceptor", "    %s: intercept, request = %s", new Object[]{r0.getClass().getSimpleName(), r6});
    L7:
        r0.a(r6, new a(this, r5, r6, r7));
        return;
    L8:
        r7.z();
    }

    @Override // com.hgrouter.navigate.core.g
    public void a(@NonNull h r2, @NonNull e r3) {
        d(this.a.iterator(), r2, r3);
    }

    public void c(@NonNull g r2) {
        if (r2 == null) goto L5;
        this.a.add(r2);
        return;
    }
}
