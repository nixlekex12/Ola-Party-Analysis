package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.annotation.CallSuper;
import androidx.lifecycle.Lifecycle;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<P extends com.yy.hiyo.mvp.base.e, V extends com.yy.hiyo.mvp.base.g<P>> implements h<P, V> {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    public a(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
    }

    @NotNull
    protected final com.yy.hiyo.mvp.base.h a() {
        return this.a;
    }

    @CallSuper
    public void b() {
        this.a.E0(Lifecycle.Event.ON_DESTROY);
    }

    @CallSuper
    public void c() {
        h.a.a(this);
        this.a.E0(Lifecycle.Event.ON_STOP);
    }

    @CallSuper
    public void d() {
        this.a.E0(Lifecycle.Event.ON_RESUME);
    }
}
