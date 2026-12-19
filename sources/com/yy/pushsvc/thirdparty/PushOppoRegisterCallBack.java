package com.yy.pushsvc.thirdparty;

import com.heytap.mcssdk.callback.PushAdapter;
import com.heytap.mcssdk.mode.SubscribeResult;
import com.yy.pushsvc.util.PushThreadPool;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class PushOppoRegisterCallBack extends PushAdapter {
    public PushOppoRegisterCallBack() {
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onGetAliases(int r1, List<SubscribeResult> r2) {
        super.onGetAliases(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onGetNotificationStatus(int r1, int r2) {
        super.onGetNotificationStatus(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onGetPushStatus(int r1, int r2) {
        super.onGetPushStatus(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onGetTags(int r1, List<SubscribeResult> r2) {
        super.onGetTags(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onRegister(final int r3, final String r4) {
        if (r3 != 0) goto L4;
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r4));
        return;
    L4:
        PushThreadPool.getPool().execute(new AnonymousClass2(this, r3, r4));
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onSetAliases(int r1, List<SubscribeResult> r2) {
        super.onSetAliases(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onSetPushTime(int r1, String r2) {
        super.onSetPushTime(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onSetTags(int r1, List<SubscribeResult> r2) {
        super.onSetTags(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onUnRegister(int r1) {
        super.onUnRegister(r1);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onUnsetAliases(int r1, List<SubscribeResult> r2) {
        super.onUnsetAliases(r1, r2);
    }

    @Override // com.heytap.mcssdk.callback.PushAdapter, com.heytap.mcssdk.callback.PushCallback
    public void onUnsetTags(int r1, List<SubscribeResult> r2) {
        super.onUnsetTags(r1, r2);
    }
}
