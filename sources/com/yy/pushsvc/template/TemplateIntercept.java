package com.yy.pushsvc.template;

import android.content.Context;
import android.content.Intent;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.repush.RepushManager;
import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
public class TemplateIntercept implements YYPushMsgDispatcher.IChainIntercept {
    public TemplateIntercept() {
    }

    @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
    public boolean intercept(Intent r11, Context r12) {
    L10:
        th = move-exception;
        PushLog.inst().log("TemplateIntercept,intercept,erro = " + th);
    L12:
        return false;
    L4:
        if (r11.hasExtra("payload") == false) goto L12;
        if (TemplateManager.getInstance().templateNotificationIntercept(r12, r11) == false) goto L12;
        YYPushMsgDispatcher.getInstance().onPushSDKNotificationArrived(r11.getLongExtra("MsgID", 0), r11.getByteArrayExtra("payload"), r11.getStringExtra("ChannelType"), r11.getIntExtra("pushType", 0), r12);     // Catch: Throwable -> L10
        RepushManager.getInstance().addMsg(r11);     // Catch: Throwable -> L10
        return true;
    }
}
