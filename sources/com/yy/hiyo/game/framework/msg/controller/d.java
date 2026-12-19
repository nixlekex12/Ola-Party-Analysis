package com.yy.hiyo.game.framework.msg.controller;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.r;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import java.util.ArrayList;
import java.util.Vector;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends b implements com.yy.appbase.service.cocosproxy.b {
    public d(@Nullable m r2, @Nullable com.yy.hiyo.game.service.c r3, @NotNull IGameCallAppHandler[] r4) {
        Intrinsics.checkNotNullParameter(r4, "supportHandlers");
        super(r2, r3, r4);
    }

    @Override // com.yy.appbase.service.cocosproxy.b
    @NotNull
    public String Tu(@NotNull String r7, long r8, int r10, @NotNull Vector<String> r11) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r11, "args");
        if (r11.size() <= 0) goto L5;
        String r12 = r11.get(0);
        Intrinsics.checkNotNullExpressionValue(r12, "args[0]");
        String r13 = r12;
    L6:
        com.yy.hiyo.game.service.c r3 = this.a;
        Intrinsics.checkNotNullExpressionValue(r3, "iCocosProxyService");
        f r0 = new f(r7, r8, r3);
        com.yy.base.logger.m.l("BaseGameCallAppController", "context =JScall type = %s,reqJson=%s", new Object[]{Integer.valueOf(r10), r13});
        IGameCallAppHandler[] r9 = vO();
        Intrinsics.checkNotNullExpressionValue(r9, "supportHandlers");
        int r14 = r9.length;
        int r4 = 0;
    L7:
        if (r4 >= r14) goto L20;
        IGameCallAppHandler r5 = r9[r4];
        CocosProxyType r6 = r5.getEvent();
        if (r6 != null) goto L11;
    L13:
        boolean r15 = false;
    L14:
        if (r15 == true) goto L15;
        r4 = r4 + 1;
        goto L7
    L15:
        CocosProxyType r16 = r5.getEventCallback();
        if (r16 == null) goto L18;
        r0.b(r16);
    L18:
        r5.callApp(r13, r0);
        goto L20
    L11:
        if (r6.getEvent() != r10) goto L13;
        r15 = true;
    L20:
        return "";
    L5:
        r13 = "";
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.msg.controller.b
    public void tO() {
        super.tO();
        com.yy.hiyo.game.service.c r0 = uO();
        CocosProxyType[] r1 = yO();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.Lm(r1[r3]);
        r3 = r3 + 1;
        goto L3
    }

    @Override // com.yy.hiyo.game.framework.msg.controller.b
    protected void wO() {
        if (r.j(yO()) == true) goto L7;
        CocosProxyType[] r0 = yO();
        int r1 = 0;
        int r2 = r0.length;
    L5:
        if (r1 >= r2) goto L9;
        CocosProxyType r3 = r0[r1];
        uO().Py(r3, this);
        r1 = r1 + 1;
        goto L5
    L9:
        return;
    }

    @NotNull
    public final CocosProxyType[] yO() {
        ArrayList r0 = new ArrayList();
        IGameCallAppHandler[] r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "supportHandlers");
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L9;
        CocosProxyType r5 = r1[r4].getEvent();
        if (r5 == null) goto L7;
        r0.add(r5);
    L7:
        r4 = r4 + 1;
        goto L3
    L9:
        return (CocosProxyType[]) r0.toArray(new CocosProxyType[0]);
    }
}
