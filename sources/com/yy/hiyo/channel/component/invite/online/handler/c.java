package com.yy.hiyo.channel.component.invite.online.handler;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c {
    public static int a(d r1) {
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r2 instanceof q2) == false) goto L8;
        r2 r3 = ((q2) r2).a();
        if (r3 != null) goto L7;
        return 100;
    L7:
        return r3.Y1;
    L8:
        return 100;
    }
}
