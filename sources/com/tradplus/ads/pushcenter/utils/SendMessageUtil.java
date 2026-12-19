package com.tradplus.ads.pushcenter.utils;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.event.request.SimplifyUvaEvent;
import com.tradplus.ads.pushcenter.reqeust.AdconfRequest;
import com.tradplus.ads.pushcenter.reqeust.BaseRequest;
import com.tradplus.ads.pushcenter.reqeust.InitNetworkRequest;
import com.tradplus.ads.pushcenter.reqeust.VideoRequest;

/* JADX INFO: loaded from: classes4.dex */
public class SendMessageUtil {
    private static SendMessageUtil instance;

    public SendMessageUtil() {
    }

    public static SendMessageUtil getInstance() {
        if (instance != null) goto L6;
        instance = new SendMessageUtil();
    L6:
        return instance;
    }

    public void sendCrashMessage(Context r3, String r4) {
        InitNetworkRequest r0 = new InitNetworkRequest(r3, PushMessageUtils.PushStatus.EV_REQ_CRASH_MESSAGE.getValue());
        r0.setEmsg(r4);
        TPPushCenter.getInstance().pushEvent(r0);
    }

    public void sendLoadAdStart(Context r3, String r4, String r5, int r6, String r7) {
        VideoRequest r0 = new VideoRequest(r3, PushMessageUtils.PushStatus.EV_LOAD_AD_START.getValue());
        r0.setLuid(r4);
        r0.setRequestId(r5);
        r0.setOp(r6 + "");
        if (TextUtils.isEmpty(r7) == true) goto L5;
        r0.setUva_ecpm_range(r7);
    L5:
        TPPushCenter.getInstance().saveEvent(r0);
    }

    public void sendLoadAdconfStart(Context r4, String r5, boolean r6, float r7) {
        PushMessageUtils.PushStatus r1 = PushMessageUtils.PushStatus.EV_PRE_LOAD_ADCONF_START;
        AdconfRequest r0 = new AdconfRequest(r4, r1.getValue());
        r0.setLuid(r5);
        r0.setUva_ecpm(r7);
        if (r6 == false) goto L5;
        TPPushCenter.getInstance().pushEvent(r0);
    L5:
        SimplifyUvaEvent r8 = new SimplifyUvaEvent(r1.getValue());
        r8.setUva_ecpm(r7);
        r8.setLuid(r5);
        if (r6 == false) goto L9;
        TPPushCenter.getInstance().pushEvent(r8);
        return;
    }

    public void sendOpenAPIStart(Context r5) {
        TPPushCenter r0 = TPPushCenter.getInstance();
        PushMessageUtils.PushStatus r2 = PushMessageUtils.PushStatus.EV_REQ_OPEN_API_START;
        r0.pushEvent(new BaseRequest(r5, r2.getValue()));
        TPPushCenter.getInstance().pushEvent(new SimplifyEvent(r2.getValue()));
    }

    public void sendPrivacyResult(final Context r5) {
        TPTaskManager.getInstance().getThreadHandler().postDelayed(new AnonymousClass1(this, r5), 2000);
    }
}
