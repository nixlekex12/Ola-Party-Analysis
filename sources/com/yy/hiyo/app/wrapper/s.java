package com.yy.hiyo.app.wrapper;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.module.splash.SplashManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
class s extends c {
    s() {
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void h() {
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void o() {
        final SplashManager r0 = SplashManager.INSTANCE;
        Objects.requireNonNull(r0);
        u.r(new r(r0), 10000);
    }
}
