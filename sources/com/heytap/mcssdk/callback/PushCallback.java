package com.heytap.mcssdk.callback;

import com.heytap.mcssdk.mode.SubscribeResult;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface PushCallback {
    void onGetAliases(int r1, List<SubscribeResult> r2);

    void onGetNotificationStatus(int r1, int r2);

    void onGetPushStatus(int r1, int r2);

    void onGetTags(int r1, List<SubscribeResult> r2);

    void onGetUserAccounts(int r1, List<SubscribeResult> r2);

    void onRegister(int r1, String r2);

    void onSetAliases(int r1, List<SubscribeResult> r2);

    void onSetPushTime(int r1, String r2);

    void onSetTags(int r1, List<SubscribeResult> r2);

    void onSetUserAccounts(int r1, List<SubscribeResult> r2);

    void onUnRegister(int r1);

    void onUnsetAliases(int r1, List<SubscribeResult> r2);

    void onUnsetTags(int r1, List<SubscribeResult> r2);

    void onUnsetUserAccounts(int r1, List<SubscribeResult> r2);
}
