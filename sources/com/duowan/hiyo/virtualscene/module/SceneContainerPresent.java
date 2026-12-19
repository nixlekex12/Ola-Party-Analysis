package com.duowan.hiyo.virtualscene.module;

import com.duowan.hiyo.virtualscene.base.c;
import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.yy.framework.core.ui.e0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class SceneContainerPresent extends BaseVirtualScenePresent {

    @Nullable
    private c c;

    public SceneContainerPresent() {
    }

    @Nullable
    public final e0 af() {
        c r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a();
    }

    @Nullable
    public final c bf() {
        return this.c;
    }

    public final void cf(@Nullable c r1) {
        this.c = r1;
    }
}
