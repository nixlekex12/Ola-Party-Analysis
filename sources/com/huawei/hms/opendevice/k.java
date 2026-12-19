package com.huawei.hms.opendevice;

import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.DeleteTokenResp;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class k extends TaskApiCall<PushClient, Void> {
    public DeleteTokenReq a;

    public k(String r2, DeleteTokenReq r3, String r4) {
        super(r2, JsonUtil.createJsonString(r3), r4);
        this.a = r3;
    }

    public void a(PushClient r2, ResponseErrorCode r3, String r4, TaskCompletionSource<Void> r5) {
        if (r3.getErrorCode() == 0) goto L8;
        HMSLog.e(HmsInstanceId.TAG, "DeleteTokenTask failed, ErrorCode: " + r3.getErrorCode());
        ErrorEnum r6 = ErrorEnum.fromCode(r3.getErrorCode());
        if (r6 == ErrorEnum.ERROR_UNKNOWN) goto L7;
        ApiException r7 = r6.toApiException();
    L11:
        r5.setException(r7);
        return;
    L7:
        r7 = new ApiException(new Status(r3.getErrorCode(), r3.getErrorReason()));
        goto L11
    L8:
        ErrorEnum r8 = ErrorEnum.fromCode(((DeleteTokenResp) JsonUtil.jsonToEntity(r4, new DeleteTokenResp())).getRetCode());
        if (r8 == ErrorEnum.SUCCESS) goto L12;
        r7 = r8.toApiException();
        goto L11
    L12:
        r5.setResult(null);
        q.a(r2.getContext(), getUri(), r3);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public /* bridge */ /* synthetic */ void doExecute(AnyClient r1, ResponseErrorCode r2, String r3, TaskCompletionSource<Void> r4) {
        a((PushClient) r1, r2, r3, r4);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        if (this.a.isMultiSender() == false) goto L6;
        return 50004300;
    L6:
        return 30000000;
    }
}
