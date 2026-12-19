package com.yy.pushsvc.locknotification;

import android.content.Context;
import android.content.Intent;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.util.PushLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class LockIntercept implements YYPushMsgDispatcher.IChainIntercept {
    private static volatile LockIntercept instance;
    private volatile boolean mEnable;

    private LockIntercept() {
    }

    private boolean checkLockMsg(Intent r12, Context r13) {
        if (this.mEnable == true) goto L5;
        return false;
    L5:
        if (r12 == null) goto L18;
        if (r13 == null) goto L19;
    L13:
        th = move-exception;
        PushLog.inst().log("LockMsgHandler,checkLockMsg ,erro=" + th);
        return false;
    L8:
        if (r12.hasExtra("payload") == true) goto L10;
        return false;
    L10:
        if (isLockPayload(new String(r12.getByteArrayExtra("payload"))) == false) goto L21;
        FackDBHelper.getInstance(r13).saveLockInfo(new LockInfo(r12.getLongExtra("MsgID", 0), r12.getLongExtra("PushID", 0), new String(r12.getByteArrayExtra("payload")), r12.getStringExtra("ChannelType"), ""));     // Catch: Throwable -> L13
        return true;
    L21:
        return false;
    L19:
        return false;
    L18:
        return false;
    }

    public static LockIntercept getInstance() {
        if (instance != null) goto L15;
        monitor-enter(LockIntercept.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new LockIntercept();     // Catch: Throwable -> L11
    L9:
        monitor-exit(LockIntercept.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private boolean isLockPayload(String r5) {
        boolean r0 = false;
        JSONObject r1 = new JSONObject(r5);     // Catch: Throwable -> L10
        if (r1.has("yycustompushlargetype") == true) goto L6;
    L12:
        PushLog.inst().log("LockMsgHandler,isLockPayload= " + r0);
        return r0;
    L6:
        if (r1.has("yycustompushlargedata") == false) goto L12;
        if (r1.optJSONObject("pushsdk").optInt("lock", 0) != 1) goto L12;
        r0 = true;
    L10:
        th = move-exception;
        PushLog.inst().log("LockMsgHandler,isLockPayload ,erro=" + th);
        goto L12
    }

    @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
    public boolean intercept(Intent r1, Context r2) {
        return checkLockMsg(r1, r2);
    }

    public boolean isEnable() {
        return this.mEnable;
    }

    public void setEnable(boolean r1) {
        this.mEnable = r1;
    }
}
