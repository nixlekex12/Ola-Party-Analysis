package com.yy.base.event.kvo;

import androidx.annotation.NonNull;
import com.yy.base.event.core.g;
import com.yy.base.event.core.j;
import com.yy.base.utils.b0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class c extends g {
    c(Object r1, Method r2, j r3, int r4, int r5) {
        super(r1, r2, r3, r4, r5);
    }

    @Override // com.yy.base.event.core.g
    protected void c(Object r3, com.yy.base.event.core.d r4) {
        if (com.yy.base.g.f == true) goto L5;
    L11:
        super.c(r3, r4);
        return;
    L5:
        if (b0.a(r4.c().a(), 131072) == false) goto L11;
        if (com.yy.base.thread.c.d() == true) goto L11;
        throw new RuntimeException("you are using a data notify only can notify in main, don't receive in other thread: " + toString());
    }

    @Override // com.yy.base.event.core.g
    protected void h(@NonNull Object r3, com.yy.base.event.core.d r4) {
        if (com.yy.base.g.f == true) goto L5;
    L11:
        super.h(r3, r4);
        return;
    L5:
        if (b0.a(r4.c().a(), 65536) == false) goto L11;
        if (this.a == null) goto L11;
        throw new RuntimeException("you are using a data notify only can sync notify, don't use thread=XXX in your receiver method: " + toString());
    }
}
