package com.yy.hiyo.mvp.base;

import androidx.lifecycle.LiveData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class s implements com.yy.hiyo.mvp.base.callback.a {

    @NotNull
    public static final s a = null;

    @NotNull
    private static final androidx.lifecycle.t<Boolean> b = null;

    static {
        a = new s();
        b = new androidx.lifecycle.t();
    }

    private s() {
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return b;
    }
}
