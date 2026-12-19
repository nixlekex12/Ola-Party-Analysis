package com.yy.pushsvc.receiver;

import com.yy.pushsvc.YYPush;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushToken {
    private static final YYPushToken ourInstance = null;

    static {
        ourInstance = new YYPushToken();
    }

    private YYPushToken() {
    }

    public static YYPushToken getInstance() {
        return ourInstance;
    }

    public YYPushKitErrorCodes register(YYPush.IYYPushTokenCallback r2) {
        YYPushCallBackManager.getInstance().setPushTokenCallBack(r2);
        return YYPushKitErrorCodes.SUCCESS;
    }
}
