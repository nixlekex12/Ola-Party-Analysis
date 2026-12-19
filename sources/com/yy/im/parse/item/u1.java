package com.yy.im.parse.item;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class u1 extends com.yy.im.parse.a {
    public u1() {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r7) {
        JSONObject r8 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("MsgInnerUnban", "msgJson: " + r8, new Object[0]);
    L5:
        String r9 = r8.optString("pushUnsealIM");
        if (CommonExtensionsKt.k(r9) == false) goto L20;
        com.yy.hiyo.report.base.g r10 = (com.yy.hiyo.report.base.g) com.yy.base.utils.json.a.j(r9, com.yy.hiyo.report.base.g.class);
        if (com.yy.base.utils.g.e() == false) goto L10;
        com.yy.base.logger.m.l("MsgInnerUnban", "pushUnsealIM: " + r10, new Object[0]);
    L10:
        if (r10 == null) goto L20;
        if (ServiceManagerProxy.e() == true) goto L14;
    L16:
        com.hgrouter.service.b r0 = null;
    L17:
        com.yy.hiyo.report.base.a r1 = (com.yy.hiyo.report.base.a) r0;
        if (r1 == null) goto L20;
        r1.rv(r10);
        goto L20
    L14:
        if (ServiceManagerProxy.c().b(com.yy.hiyo.report.base.a.class) == false) goto L16;
        r0 = ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
    L20:
        return null;
    }
}
