package com.yy.hiyo.game.framework.core.base;

import androidx.annotation.CallSuper;
import androidx.lifecycle.u;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.GameMsgRegister;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.msg.controller.d;
import com.yy.hiyo.game.framework.msg.controller.e;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.c;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class BaseGamePresenter extends BasePresenter<GameMvpContext> implements ISupportHandler {
    public j a;
    public com.yy.hiyo.game.framework.msg.controller.b b;
    public m c;
    public c d;
    public com.yy.hiyo.game.framework.msg.controller.a f;
    public b g;

    @NotNull
    private final u<Integer> h;

    public BaseGamePresenter() {
        this.h = new a(this);
    }

    public static /* synthetic */ void Xe(BaseGamePresenter r0, Integer r1) {
        gf(r0, r1);
    }

    private final void ff() {
        if (Ze().getGameInfo().isWebGame() == false) goto L5;
    L8:
        com.yy.hiyo.game.framework.msg.controller.b r0 = new e(getEnv(), df(), getSupportHandler());
    L9:
        jf(r0);
        bf().init();
        IGameCallAppHandler[] r1 = getSupportHandler();
        int r2 = 0;
        int r3 = r1.length;
    L10:
        if (r2 >= r3) goto L17;
        IGameCallAppHandler r4 = r1[r2];
        if (r4.isBypass() == false) goto L16;
        if (CommonExtensionsKt.k(r4.getType()) == false) goto L16;
        GameMsgRegister.INSTANCE.getFunctionByPassSet().add(r4.getType());
    L16:
        r2 = r2 + 1;
        goto L10
    L17:
        return;
    L5:
        if (Ze().getGameInfo().isUnityGame() == true) goto L8;
        r0 = new d(getEnv(), df(), getSupportHandler());
        goto L9
    }

    private static final void gf(BaseGamePresenter r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.intValue() != 6) goto L9;
        r1.ff();
        return;
    }

    @NotNull
    public final com.yy.hiyo.game.framework.msg.controller.a Ye() {
        com.yy.hiyo.game.framework.msg.controller.a r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("appNotifyGameRouter");
        return null;
    }

    @NotNull
    public final j Ze() {
        j r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("gameContext");
        return null;
    }

    @NotNull
    public final b af() {
        b r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("gameRunningEnv");
        return null;
    }

    @NotNull
    public final com.yy.hiyo.game.framework.msg.controller.b bf() {
        com.yy.hiyo.game.framework.msg.controller.b r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mBaseGameCallAppController");
        return null;
    }

    @NotNull
    public final u<Integer> cf() {
        return this.h;
    }

    @NotNull
    public final c df() {
        c r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("msgService");
        return null;
    }

    @NotNull
    public final <T extends com.hgrouter.service.b> T ef(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "klass");
        T r3 = (T) ServiceManagerProxy.getService(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(klass)");
        return r3;
    }

    @NotNull
    public final m getEnv() {
        m r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("env");
        return null;
    }

    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[0];
    }

    @CallSuper
    public void hf(@NotNull GameMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        k.w(this, new AnonymousClass1(this));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m774if(@NotNull com.yy.hiyo.game.framework.msg.controller.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void jf(@NotNull com.yy.hiyo.game.framework.msg.controller.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        af().c().e().o(this.h);
        af().a();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        hf((GameMvpContext) r1);
    }
}
