package com.yy.hiyo.channel.component.barrage.ui;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.bean.barrage.a;
import com.yy.hiyo.channel.component.barrage.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<T extends com.yy.hiyo.channel.base.bean.barrage.a> extends YYConstraintLayout {

    @NotNull
    private final ViewGroup d;

    @NotNull
    private final h f;

    @Nullable
    private T g;

    public a(@NotNull Context r2, @NotNull ViewGroup r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mLayer");
        Intrinsics.checkNotNullParameter(r4, "mCallback");
        super(r2);
        this.d = r3;
        this.f = r4;
    }

    @NotNull
    protected final h getMCallback() {
        return this.f;
    }

    @Nullable
    protected final T getMData() {
        return this.g;
    }

    @NotNull
    protected final ViewGroup getMLayer() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public long r3() {
        return 1000;
    }

    @CallSuper
    public void setData(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g = r2;
    }

    protected final void setMData(@Nullable T r1) {
        this.g = r1;
    }
}
