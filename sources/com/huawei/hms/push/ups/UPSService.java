package com.huawei.hms.push.ups;

import android.content.Context;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.HmsMessaging;
import com.huawei.hms.push.s;
import com.huawei.hms.push.ups.entity.TokenResult;
import com.huawei.hms.push.ups.entity.UPSRegisterCallBack;
import com.huawei.hms.push.ups.entity.UPSTurnCallBack;
import com.huawei.hms.push.ups.entity.UPSUnRegisterCallBack;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public final class UPSService {
    public UPSService() {
    }

    public static void registerToken(Context r0, String r1, String r2, String r3, UPSRegisterCallBack r4) {
        HMSLog.i("UPSService", "invoke registerToken");
        Preconditions.checkNotNull(r4);
        if (s.b() == true) goto L11;
        r4.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
        return;
    L11:
        r4.onResult(new TokenResult(HmsInstanceId.getInstance(r0).getToken(r1, null)));     // Catch: ApiException -> L8
        return;
    L8:
        e = move-exception;
        r4.onResult(new TokenResult(e.getStatusCode(), e.getMessage()));
    }

    public static void turnOffPush(Context r2, final UPSTurnCallBack r3) {
        HMSLog.i("UPSService", "invoke turnOffPush");
        Preconditions.checkNotNull(r3);
        if (s.b() == true) goto L6;
        r3.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
        return;
    L6:
        HmsMessaging.getInstance(r2).turnOffPush().addOnCompleteListener(new AnonymousClass2(r3));
    }

    public static void turnOnPush(Context r2, final UPSTurnCallBack r3) {
        HMSLog.i("UPSService", "invoke turnOnPush");
        Preconditions.checkNotNull(r3);
        if (s.b() == true) goto L6;
        r3.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
        return;
    L6:
        HmsMessaging.getInstance(r2).turnOnPush().addOnCompleteListener(new AnonymousClass1(r3));
    }

    public static void unRegisterToken(Context r2, UPSUnRegisterCallBack r3) {
        HMSLog.i("UPSService", "invoke unRegisterToken");
        Preconditions.checkNotNull(r3);
        if (s.b() == true) goto L11;
        r3.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
        return;
    L11:
        HmsInstanceId.getInstance(r2).deleteToken(null, null);     // Catch: ApiException -> L8
        r3.onResult(new TokenResult());     // Catch: ApiException -> L8
        return;
    L8:
        e = move-exception;
        r3.onResult(new TokenResult(e.getStatusCode(), e.getMessage()));
    }
}
