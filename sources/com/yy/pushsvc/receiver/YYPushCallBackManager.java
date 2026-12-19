package com.yy.pushsvc.receiver;

import com.yy.pushsvc.YYPush;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushCallBackManager {
    private static final YYPushCallBackManager callInstance = null;
    private YYPush.IYYPushTokenCallback mLocalPushTokenCallBack;

    static {
        callInstance = new YYPushCallBackManager();
    }

    private YYPushCallBackManager() {
    }

    public static YYPushCallBackManager getInstance() {
        return callInstance;
    }

    public YYPush.IYYPushTokenCallback getPushTokenCallBack() {
        return this.mLocalPushTokenCallBack;
    }

    public void setPushTokenCallBack(YYPush.IYYPushTokenCallback r1) {
        this.mLocalPushTokenCallBack = r1;
    }
}
