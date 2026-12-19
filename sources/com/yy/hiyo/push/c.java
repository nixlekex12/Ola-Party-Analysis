package com.yy.hiyo.push;

import com.yy.base.utils.d1;
import com.yy.pushsvc.YYPush;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    public interface a {
        void onFinish();
    }

    public static void a(YYPush r2, a r3) {
        if (d1.g("flag_xm_net_receiver", true) == false) goto L5;
        r2.setXMNetReceiverEnable(false);
    L5:
        if (r3 == null) goto L8;
        r3.onFinish();
        return;
    }
}
