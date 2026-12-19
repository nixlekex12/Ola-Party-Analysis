package com.yy.pushsvc.report;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.util.NetUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class TokenRegisterState {
    private static final TokenRegisterState instance = null;
    private long checktimeLong;
    private Context mContext;
    private ConcurrentHashMap<String, Boolean> mNeedCheckMode;
    private ConcurrentHashMap<String, Boolean> mRegisterTokenMap;
    public HashMap<String, String> typeDic;

    static {
        instance = new TokenRegisterState();
    }

    private TokenRegisterState() {
        this.typeDic = new HashMap();
        this.mRegisterTokenMap = new ConcurrentHashMap();
        this.mNeedCheckMode = new ConcurrentHashMap();
        this.checktimeLong = 20000;
        this.typeDic.put("Xiaomi", "XiaomiTokenResEventId");
        this.typeDic.put("HUAWEI", "HuaweiTokenResEventId");
        this.typeDic.put(FirebaseMessaging.INSTANCE_ID_SCOPE, "FcmTokenResEventId");
        this.typeDic.put("OPPO", "OppoTokenResEventId");
    }

    static /* synthetic */ void access$000(TokenRegisterState r0) {
        r0.checkTimeout();
    }

    private void checkTimeout() {
        PushLog.inst().log("TokenRegisterState.checkTimeout mRegisterTokenMap.size = " + this.mRegisterTokenMap.size() + ", mNeedCheckMode.size = " + this.mNeedCheckMode.size());
        Iterator<Map.Entry<String, Boolean>> r0 = this.mNeedCheckMode.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        Map.Entry<String, Boolean> r1 = r0.next();
        if (this.mRegisterTokenMap.containsKey(r1.getKey()) == true) goto L4;
        PushReporter.getInstance().newReportFailEvtToHiido(YYPush.getInstance().getContext(), this.typeDic.get(r1.getKey()), "0", "NetworkAvailable is  " + String.valueOf(NetUtil.isNetworkAvailable(this.mContext)));
        if (r1.getKey().equals("HUAWEI") == false) goto L11;
        String r2 = "register_huawei_token_failure";
    L14:
        PushReporter.getInstance().reportEvent(YYPush.getInstance().getContext(), r2, "register timeout, NetworkAvailable is " + String.valueOf(NetUtil.isNetworkAvailable(this.mContext)));
        goto L4
    L11:
        if (r1.getKey().equals("OPPO") == false) goto L13;
        r2 = "register_oppo_token_failure";
        goto L14
    L13:
        r2 = "register_xiaomi_token_failure";
        goto L14
    }

    public static TokenRegisterState getInstance() {
        return instance;
    }

    public synchronized void addRegisterTokenState(String r4, Boolean r5, String r6, String r7) {
        monitor-enter(this);
        PushLog.inst().log("TokenRegisterState.addRegisterTokenState, type = " + r4);     // Catch: Throwable -> L11
        if (this.mRegisterTokenMap.containsKey(r4) == true) goto L9;
        this.mRegisterTokenMap.put(r4, r5);     // Catch: Throwable -> L11
        if (r5.booleanValue() == false) goto L8;
        PushReporter.getInstance().newReportSucEvtToHiido(YYPush.getInstance().getContext(), this.typeDic.get(r4));     // Catch: Throwable -> L11
        goto L9
    L8:
        PushReporter.getInstance().newReportFailEvtToHiido(YYPush.getInstance().getContext(), this.typeDic.get(r4), r6, r7);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void doStateCheck(Set<String> r3, Context r4) {
        this.mContext = r4;
        Iterator<String> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = r5.next();
        this.mNeedCheckMode.put(r6, Boolean.TRUE);
        goto L4
    L6:
        PushThreadPool.getPool().executeQueue(new AnonymousClass1(this), this.checktimeLong);
    }
}
