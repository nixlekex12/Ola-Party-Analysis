package com.hgrouter.navigate.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class h extends com.hgrouter.navigate.core.f {
    public h() {
    }

    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull com.hgrouter.navigate.core.h r4, @NonNull com.hgrouter.navigate.core.e r5) {
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.setData(r4.i());
        com.hgrouter.navigate.components.g.c(r0, r4);
        r4.n("com.hgrouter.navigate.activity.limit_package", Boolean.valueOf(g()));
        f(r5, com.hgrouter.navigate.components.f.a(r4, r0));
    }

    @Override // com.hgrouter.navigate.core.f
    protected boolean e(@NonNull com.hgrouter.navigate.core.h r3) {
        return r3.a("com.hgrouter.navigate.common.try_start_uri", true);
    }

    protected void f(@NonNull com.hgrouter.navigate.core.e r2, int r3) {
        if (r3 != 200) goto L6;
        r2.onComplete(r3);
        return;
    L6:
        if (r3 == 1000) goto L11;
        r2.z();
        return;
    }

    protected boolean g() {
        return false;
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "StartUriHandler";
    }
}
