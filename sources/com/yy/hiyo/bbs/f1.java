package com.yy.hiyo.bbs;

import biz.ESexType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;

/* JADX INFO: loaded from: classes6.dex */
public class f1 {
    public static boolean a() {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0.sex != ESexType.ESTFemale.getValue()) goto L5;
        boolean r1 = true;
    L6:
        com.yy.base.logger.m.l("DiscoverABHelper", "isSmallSize sex: " + r0.sex + ", flatBit: " + r0.flatBit, new Object[0]);
        if (r1 == false) goto L9;
        return true;
    L9:
        return false;
    L5:
        r1 = false;
        goto L6
    }

    public static boolean b(boolean r7) {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0.sex != ESexType.ESTFemale.getValue()) goto L5;
        boolean r1 = true;
    L6:
        com.yy.base.logger.m.l("DiscoverABHelper", "showSuolueTu sex: " + r0.sex + ", flatBit: " + r0.flatBit + ", isInRoom: " + r7, new Object[0]);
        if (r1 == false) goto L9;
        return true;
    L9:
        return false;
    L5:
        r1 = false;
        goto L6
    }
}
