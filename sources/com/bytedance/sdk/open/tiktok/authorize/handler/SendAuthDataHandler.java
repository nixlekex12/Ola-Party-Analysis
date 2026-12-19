package com.bytedance.sdk.open.tiktok.authorize.handler;

import android.os.Bundle;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.handler.IDataHandler;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;

/* JADX INFO: loaded from: classes2.dex */
public class SendAuthDataHandler implements IDataHandler {
    public SendAuthDataHandler() {
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IDataHandler
    public boolean handle(int r4, Bundle r5, IApiEventHandler r6) {
        if (r5 == null) goto L28;
        if (r6 == null) goto L28;
        if (r4 != 1) goto L23;
        Authorization.Request r7 = new Authorization.Request(r5);
        if (r7.checkArgs() == false) goto L21;
        String r8 = r7.scope;
        if (r8 == null) goto L13;
        r7.scope = r8.replace(" ", "");
    L13:
        String r9 = r7.optionalScope1;
        if (r9 == null) goto L16;
        r7.optionalScope1 = r9.replace(" ", "");
    L16:
        String r10 = r7.optionalScope0;
        if (r10 == null) goto L19;
        r7.optionalScope0 = r10.replace(" ", "");
    L19:
        r6.onReq(r7);
        return true;
    L21:
        return false;
    L23:
        if (r4 != 2) goto L28;
        BaseResp r11 = new Authorization.Response(r5);
        if (r11.checkArgs() == false) goto L28;
        r6.onResp(r11);
        return true;
    L28:
        return false;
    }
}
