package com.ycloud.api.common;

import android.content.Context;
import com.ycloud.gpuimagefilter.filter.m;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private com.ycloud.imageprocess.a a;

    public a(Context r2) {
        this.a = new com.ycloud.imageprocess.a(r2);
    }

    public m a() {
        com.ycloud.imageprocess.a r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a();
    }

    public void b() {
        com.ycloud.imageprocess.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    public boolean c(String r2) {
        com.ycloud.imageprocess.a r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.e(r2);
    }

    public void d(com.ycloud.api.process.c r2) {
        com.ycloud.imageprocess.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    public void e() {
        com.ycloud.imageprocess.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }
}
