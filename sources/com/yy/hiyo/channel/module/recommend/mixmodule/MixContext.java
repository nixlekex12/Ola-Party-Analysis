package com.yy.hiyo.channel.module.recommend.mixmodule;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.h0;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class MixContext implements h {
    private final /* synthetic */ PageMvpContext a;

    public MixContext(@NotNull FragmentActivity r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = PageMvpContext.k.b(r3, "MixContext");
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void E0(@NotNull Lifecycle.Event r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.a.E0(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean Eb(@NotNull Class<? extends e> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return this.a.Eb(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public i G2() {
        return this.a.G2();
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean ZB(@NotNull Class<? extends e> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return this.a.ZB(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // androidx.lifecycle.n
    @NonNull
    @NotNull
    public Lifecycle getLifecycle() {
        return this.a.getLifecycle();
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <P extends d0> P getPresenter(@NotNull Class<P> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return (P) this.a.getPresenter(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <P extends d0> P getViewModel(@NotNull Class<P> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return (P) this.a.getViewModel(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public h0 getViewModelStore() {
        return this.a.getViewModelStore();
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean isDestroy() {
        return this.a.isDestroy();
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    public LiveData<Boolean> isDestroyData() {
        return this.a.isDestroyData();
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        this.a.onDestroy();
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public HashMap<String, Object> yr() {
        return this.a.yr();
    }
}
