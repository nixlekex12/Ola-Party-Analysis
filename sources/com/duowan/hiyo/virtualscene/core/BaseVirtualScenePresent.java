package com.duowan.hiyo.virtualscene.core;

import com.yy.framework.core.m;
import com.yy.hiyo.mvp.base.BasePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class BaseVirtualScenePresent extends BasePresenter<VirtualSceneMvpContext> {
    public m a;
    public b b;

    public BaseVirtualScenePresent() {
    }

    @NotNull
    public final b Xe() {
        b r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("sceneRunningData");
        return null;
    }

    public final void Ye(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void Ze(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @NotNull
    public final m getEnv() {
        m r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("env");
        return null;
    }
}
