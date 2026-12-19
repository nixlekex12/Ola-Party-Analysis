package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.HiidoGroupEvent;
import com.yy.yylite.commonbase.hiido.CalActionDefine;
import com.yy.yylite.commonbase.hiido.HiidoGroupReporter;
import com.yy.yylite.commonbase.hiido.HiidoNormalEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class n0 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.b a;

    @NotNull
    private final String b;

    public n0(@NotNull com.yy.hiyo.game.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "iBasePlayGameCallback");
        this.a = r2;
        this.b = "HiddoGroupRportHandler";
    }

    public static /* synthetic */ void a(Object r0, n0 r1) {
        b(r0, r1);
    }

    private static final void b(Object r3, n0 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        HiidoGroupEvent r5 = (HiidoGroupEvent) com.yy.base.utils.json.a.j((String) r3, HiidoGroupEvent.class);
        String r0 = r5.getSessionId();
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r0 = r4.a.s().getPlayerSessionId();
        Intrinsics.checkNotNullExpressionValue(r0, "iBasePlayGameCallback.gameContext.playerSessionId");
    L8:
        HiidoNormalEvent r6 = new HiidoNormalEvent(r5.getEventName(), r5.getEventSubName(), r0);
        r6.f(r5.getDimens());
        r6.d(r5.getCilentDimens());
        r6.i(r5.getExtras());
        Iterator<T> r7 = r5.getValues().iterator();
    L10:
        if (r7.hasNext() == false) goto L15;
        HiidoGroupEvent.EventValue r2 = (HiidoGroupEvent.EventValue) r7.next();
        CalActionDefine r8 = CalActionDefine.valueOf(r2.getCalAction());     // Catch: Exception -> L14
        r6.j(r2.getKey(), r2.getValue(), r8);     // Catch: Exception -> L14
    L14:
        return;
    L15:
        HiidoGroupReporter.a.i(r6);
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new m0(r2, this));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.hiddoGroupReport";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
