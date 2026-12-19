package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.ABTestBean;
import com.yy.hiyo.game.framework.bean.ABTestBeanReq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements IGameCallAppHandler {
    public b() {
    }

    public static /* synthetic */ void a(List r0, String r1, ABTestBeanReq r2, JSONObject r3, int r4) {
        c(r0, r1, r2, r3, r4);
    }

    private static final void c(List r2, String r3, ABTestBeanReq r4, JSONObject r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "$resList");
        Intrinsics.checkNotNullParameter(r3, "$key");
        com.yy.base.logger.m.l("ABTestHandler", "getABTestValue json=" + r5 + ", error=" + r6, new Object[0]);
        if (r5 != null) goto L5;
        r2.add(new ABTestBean(r3, ""));
        return;
    L5:
        String r7 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "json.toString()");
        r2.add(new ABTestBean(r3, r7));
        if (r4.getReport() == false) goto L10;
        com.yy.appbase.abtest.b.s().x(r3);
        return;
    }

    public final void b(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.base.logger.m.l("ABTestHandler", "getABTestValue reqJson=" + r6, new Object[0]);
        final ABTestBeanReq r8 = (ABTestBeanReq) com.yy.base.utils.json.a.j(r6, ABTestBeanReq.class);
        final ArrayList r0 = new ArrayList();
        if (r8 == null) goto L10;
        List<String> r1 = r8.getKeys();
        if (r1 == null) goto L10;
        Iterator<String> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        final String r3 = r2.next();
        com.yy.appbase.abtest.b.s().q(r3, new a(r0, r3, r8));
    L10:
        r7.callGame(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        b((String) r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.getABTest;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getABTestCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getABTest";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getABTest.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
