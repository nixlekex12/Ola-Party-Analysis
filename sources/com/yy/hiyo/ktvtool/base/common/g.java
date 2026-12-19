package com.yy.hiyo.ktvtool.base.common;

import androidx.annotation.CallSuper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g implements com.yy.hiyo.mvp.base.callback.a {
    private b a;
    private t<Boolean> b;

    public g(b r2) {
        this.b = new t();
        this.a = r2;
    }

    @CallSuper
    public void D6() {
        this.b.q(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    public LiveData<Boolean> isDestroyData() {
        return this.b;
    }

    public b k() {
        return this.a;
    }
}
