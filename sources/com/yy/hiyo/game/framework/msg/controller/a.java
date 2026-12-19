package com.yy.hiyo.game.framework.msg.controller;

import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @Nullable
    private IComGameCallAppCallBack a;

    public a() {
    }

    public final <T> void a(T r9, @NotNull AppNotifyGameDefine r10) {
        Intrinsics.checkNotNullParameter(r10, "baseGameNotify");
        IComGameCallAppCallBack r1 = this.a;
        if (r1 == null) goto L6;
        IComGameCallAppCallBack.DefaultImpls.notifyGame$default(r1, r9, r10, 0, 4, null);
        return;
    }

    public final <T> void b(T r9, @NotNull AppNotifyGameDefine r10) {
        Intrinsics.checkNotNullParameter(r10, "baseGameNotify");
        IComGameCallAppCallBack r1 = this.a;
        if (r1 == null) goto L6;
        IComGameCallAppCallBack.DefaultImpls.notifyGameWithOutReg$default(r1, r9, r10, 0, 4, null);
        return;
    }

    public final <T> void c(T r2, @NotNull AppNotifyGameDefine r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        IComGameCallAppCallBack r0 = this.a;
        if (r0 == null) goto L6;
        r0.notifyGameWithOutReg(r2, r3, r4);
        return;
    }

    public final void d(@Nullable IComGameCallAppCallBack r1) {
        this.a = r1;
    }
}
