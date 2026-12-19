package com.yy.pushsvc;

import android.content.Context;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes10.dex */
public interface IMsgArriveCallback {
    void onAppBindRes(int r1, String r2, Context r3);

    void onAppUnbindRes(int r1, String r2, Context r3);

    void onDelTagRes(int r1, Context r2);

    void onNotificationArrived(long r1, byte[] r3, String r4, Context r5);

    void onNotificationClicked(long r1, byte[] r3, String r4, Context r5);

    void onPushMessageReceived(long r1, byte[] r3, String r4, Context r5, Map<String, String> r6);

    void onPushSDKNotificationArrived(long r1, byte[] r3, String r4, Context r5);

    void onPushSDKNotificationReShow(long r1, byte[] r3, String r4, Context r5);

    void onPushSDKNotificationShow(long r1, byte[] r3, String r4, int r5, Context r6);

    void onPushUnreadMsgReceived(Context r1, String r2, JSONArray r3);

    void onSetTagRes(int r1, Context r2);

    void onTokenReceived(String r1, byte[] r2, boolean r3, Context r4);
}
