package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.yylite.commonbase.hiido.HiidoGroupReporter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.b a;

    public o0(@NotNull com.yy.hiyo.game.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "iBasePlayGameCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r10, @NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r11, "callback");
        if ((r10 instanceof String) == false) goto L31;
        JSONObject r12 = com.yy.base.utils.json.a.f((String) r10);
        String r0 = r12.optString("sessionId");
        Intrinsics.checkNotNullExpressionValue(r0, "sessionId");
        if (r0.length() != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L10;
        r0 = this.a.s().getPlayerSessionId();
    L10:
        String r2 = r0;
        String r13 = r12.optString("action");
        if (r13 == null) goto L32;
        int r3 = r13.hashCode();
        if (r3 == 3452698) goto L28;
        if (r3 == 94756344) goto L24;
        if (r3 == 97532676) goto L20;
        return;
    L20:
        if (r13.equals("flush") == false) goto L37;
        HiidoGroupReporter.a.e(r2);
        return;
    L37:
        return;
    L24:
        if (r13.equals("close") == false) goto L38;
        HiidoGroupReporter.a.c(r2);
        return;
    L38:
        return;
    L28:
        if (r13.equals("push") == false) goto L35;
        HiidoGroupReporter r4 = HiidoGroupReporter.a;
        Intrinsics.checkNotNullExpressionValue(r2, "sessionId");
        HiidoGroupReporter.b(r4, r2, null, 0, null, 14, null);
        return;
    L35:
        return;
    L32:
        return;
    L7:
        r1 = false;
        goto L8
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
        return "hg.hiddoGroupReportSession";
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
