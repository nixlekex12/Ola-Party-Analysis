package com.yy.framework.core;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes5.dex */
public class n implements m {
    protected Context a;
    private FragmentActivity b;
    protected com.yy.framework.core.ui.t c;
    protected com.yy.framework.core.ui.f d;

    public n(Context r1) {
        this.a = r1;
    }

    public void a(com.yy.framework.core.ui.t r1) {
        this.c = r1;
    }

    public void b(com.yy.framework.core.ui.f r1) {
        this.d = r1;
    }

    public void c(FragmentActivity r1) {
        this.b = r1;
        this.a = r1;
    }

    @Override // com.yy.framework.core.m
    public FragmentActivity getActivity() {
        return this.b;
    }

    @Override // com.yy.framework.core.m
    public Context getContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.m
    public com.yy.framework.core.ui.f k2() {
        return this.d;
    }

    @Override // com.yy.framework.core.m
    public com.yy.framework.core.ui.t n0() {
        return this.c;
    }
}
