package com.yy.pushsvc.thirdparty;

import android.content.Context;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.mode.AppMessage;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.SptDataMessage;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;

/* JADX INFO: loaded from: classes10.dex */
public class PushOppoMsgService extends PushService {
    public PushOppoMsgService() {
    }

    public static /* synthetic */ void a(PushOppoMsgService r0, String r1) {
        r0.lambda$processMessage$0(r1);
    }

    private /* synthetic */ void lambda$processMessage$0(String r4) {
        TokenStore.getInstance().dispatchMsg(getApplicationContext(), "OPPO", r4);
    }

    @Override // com.heytap.mcssdk.PushService, com.heytap.mcssdk.callback.MessageCallback
    public void processMessage(Context r3, AppMessage r4) {
        super.processMessage(r3, r4);
        String r5 = r4.getContent();
        AppPushInfo.preload(getApplicationContext());
        PushLog.inst().i("PushOppoMsgService", "processMessage, AppMessage:" + r5);
    }

    @Override // com.heytap.mcssdk.PushService, com.heytap.mcssdk.callback.MessageCallback
    public void processMessage(Context r5, CommandMessage r6) {
        super.processMessage(r5, r6);
        String r7 = r6.getContent();
        int r0 = r6.getCommand();
        String r8 = r6.getParams();
        AppPushInfo.preload(getApplicationContext());
        PushLog.inst().i("PushOppoMsgService", "processMessage, CommandMessage:" + r7 + ", command:" + r0 + ",params = " + r8);
    }

    @Override // com.heytap.mcssdk.PushService, com.heytap.mcssdk.callback.MessageCallback
    public void processMessage(Context r3, SptDataMessage r4) {
        super.processMessage(r3, r4);
        final String r5 = r4.getContent();
        AppPushInfo.preload(getApplicationContext());
        PushLog.inst().i("PushOppoMsgService", "processMessage, SptDataMessage:" + r5);
        PushThreadPool.getPool().executeQueue(new b(this, r5));
    }
}
