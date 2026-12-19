package com.yy.im.chatim;

import android.content.Context;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class OfficialContext extends PageMvpContext {

    @NotNull
    private final com.yy.framework.core.k l;

    @NotNull
    private final com.yy.im.module.room.refactor.a m;

    @NotNull
    private final kotlin.j n;

    public OfficialContext(@NotNull com.yy.framework.core.k r3, @NotNull com.yy.im.module.room.refactor.a r4) {
        Intrinsics.checkNotNullParameter(r3, "controller");
        Intrinsics.checkNotNullParameter(r4, "eventHandler");
        Context r0 = r3.getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "controller.environment.context");
        super(r0, "Official");
        this.l = r3;
        this.m = r4;
        this.n = kotlin.k.b(new OfficialContext$mDialogLinkManager$2(this));
    }

    @NotNull
    public final com.yy.im.module.room.refactor.a g() {
        return this.m;
    }
}
