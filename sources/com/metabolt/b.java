package com.metabolt;

import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.UnityMessageUtil;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b {
    public static MTBMsgDelegate.MTBReceiver a(MTBMsgDelegate.MTBSender r0) {
        return UnityMessageUtil.registerIPCMsgDelegate(r0);
    }

    public static void b(IMTBLogCallback r1) {
        MetaBoltLog.instance().setLogCallback(r1);
    }

    public static int c() {
        return UnityMessageUtil.unRegisterIPCMsgDelegate();
    }
}
