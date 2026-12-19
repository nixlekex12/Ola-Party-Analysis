package com.bytedance.sdk.open.tiktok.share;

import android.os.Bundle;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.handler.IDataHandler;

/* JADX INFO: loaded from: classes2.dex */
public class ShareDataHandler implements IDataHandler {
    public ShareDataHandler() {
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IDataHandler
    public boolean handle(int r4, Bundle r5, IApiEventHandler r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L19;
        if (r4 != 3) goto L14;
        Share.Request r7 = new Share.Request(r5);
        if (r7.checkArgs() == false) goto L12;
        r6.onReq(r7);
        return true;
    L12:
        return false;
    L14:
        if (r4 != 4) goto L19;
        Share.Response r8 = new Share.Response(r5);
        if (r8.checkArgs() == false) goto L19;
        r6.onResp(r8);
        return true;
    L19:
        return false;
    }
}
