package com.huawei.hms.opendevice;

import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.opendevice.OdidResp;
import com.huawei.hms.support.api.opendevice.OdidResult;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class OpenDeviceTaskApiCall extends TaskApiCall<OpenDeviceHmsClient, OdidResult> {
    public OpenDeviceTaskApiCall(String r1, String r2, String r3) {
        super(r1, r2, r3);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public /* bridge */ /* synthetic */ void doExecute(AnyClient r1, ResponseErrorCode r2, String r3, TaskCompletionSource<OdidResult> r4) {
        doExecute((OpenDeviceHmsClient) r1, r2, r3, r4);
    }

    public void doExecute(OpenDeviceHmsClient r7, ResponseErrorCode r8, String r9, TaskCompletionSource<OdidResult> r10) {
        if (r8 != null) goto L5;
        r10.setException(new ApiException(new Status(1)));
        return;
    L5:
        HiAnalyticsClient.reportExit(r7.getContext(), getUri(), getTransactionId(), r8.getStatusCode(), r8.getErrorCode(), 60300305);
        if (r8.getErrorCode() != 0) goto L8;
        HMSLog.i("OpenDeviceTaskApiCall", "onResult, success");
        OdidResp r11 = new OdidResp();
        JsonUtil.jsonToEntity(r9, r11);
        OdidResult r12 = new OdidResult();
        r12.setId(r11.getId());
        r12.setStatus(new Status(0));
        r10.setResult(r12);
        return;
    L8:
        HMSLog.i("OpenDeviceTaskApiCall", "onResult, returnCode: " + r8.getErrorCode());
        r10.setException(new ApiException(new Status(r8.getErrorCode(), r8.getErrorReason())));
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 2;
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 50002300;
    }
}
