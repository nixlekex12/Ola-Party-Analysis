package com.hgrouter.navigate.activity;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.hgrouter.navigate.components.g;
import com.hgrouter.navigate.core.e;
import com.hgrouter.navigate.core.f;
import com.hgrouter.navigate.core.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends f {
    public a() {
    }

    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull h r4, @NonNull e r5) {
        Intent r0 = f(r4);
        if (r0 != null) goto L5;
    L11:
        com.yy.base.a.f("ActivityHandler", "AbsActivityHandler.createIntent()应返回的带有ClassName的显式跳转Intent");
        r5.onComplete(500);
        return;
    L5:
        if (r0.getComponent() == null) goto L11;
        r0.setData(r4.i());
        g.c(r0, r4);
        r4.n("com.hgrouter.navigate.activity.limit_package", Boolean.valueOf(g()));
        int r1 = com.hgrouter.navigate.components.f.a(r4, r0);
        h(r4, r1);
        if (r1 == 1000) goto L13;
        r5.onComplete(r1);
        return;
    }

    @Override // com.hgrouter.navigate.core.f
    protected boolean e(@NonNull h r1) {
        return true;
    }

    @NonNull
    protected abstract Intent f(@NonNull h r1);

    protected boolean g() {
        return true;
    }

    protected void h(@NonNull h r1, int r2) {
    }
}
