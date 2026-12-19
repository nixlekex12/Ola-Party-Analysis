package com.yy.hiyo.game.framework.msg.controller;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.GameMsgRegister;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class c extends k implements ISupportHandler {

    @NotNull
    private final com.yy.hiyo.game.service.c a;

    @Nullable
    private b b;

    @Nullable
    private GameInfo c;

    public c(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        super(r2);
        this.a = r3;
    }

    public void tO() {
        b r0 = this.b;
        if (r0 == null) goto L5;
        r0.tO();
    L5:
        this.b = null;
    }

    @Nullable
    public final GameInfo uO() {
        return this.c;
    }

    public void vO(@NotNull GameInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "gameInfo");
        this.c = r5;
        if (r5.isWebGame() == false) goto L5;
    L8:
        b r6 = new e(getEnvironment(), this.a, getSupportHandler());
    L9:
        this.b = r6;
        r6.init();
        IGameCallAppHandler[] r7 = getSupportHandler();
        int r0 = 0;
        int r1 = r7.length;
    L10:
        if (r0 >= r1) goto L17;
        IGameCallAppHandler r2 = r7[r0];
        if (r2.isBypass() == false) goto L16;
        if (CommonExtensionsKt.k(r2.getType()) == false) goto L16;
        GameMsgRegister.INSTANCE.getFunctionByPassSet().add(r2.getType());
    L16:
        r0 = r0 + 1;
        goto L10
    L17:
        return;
    L5:
        if (r5.isUnityGame() == true) goto L8;
        r6 = new d(getEnvironment(), this.a, getSupportHandler());
        goto L9
    }
}
