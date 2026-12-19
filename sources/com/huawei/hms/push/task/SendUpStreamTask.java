package com.huawei.hms.push.task;

import android.content.Intent;
import android.os.Bundle;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.h;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class SendUpStreamTask extends TaskApiCall<PushClient, BaseVoidTask> {
    public String a;
    public String b;

    public SendUpStreamTask(String r1, String r2, String r3, String r4, String r5) {
        super(r1, r2, r3);
        this.a = r4;
        this.b = r5;
    }

    public final void a(PushClient r7, ResponseErrorCode r8) {
        HMSLog.i("SendUpStreamTask", "receive upstream, msgId :" + this.b + " , packageName = " + this.a + " , errorCode = " + r8.getErrorCode());
        Intent r0 = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        r0.setPackage(this.a);
        Bundle r2 = new Bundle();
        r2.putString("message_id", this.b);
        r2.putInt("error", r8.getErrorCode());
        if (ErrorEnum.SUCCESS.getInternalCode() != r8.getErrorCode()) goto L5;
        String r3 = "sent_message";
    L6:
        r2.putString(RemoteMessageConst.MSGTYPE, r3);
        if (new h().a(r7.getContext(), r2, r0) == false) goto L9;
        HMSLog.i("SendUpStreamTask", "receive upstream, start service success");
        PushBiUtil.reportExit(r7.getContext(), getUri(), r8);
        return;
    L9:
        HMSLog.w("SendUpStreamTask", "receive upstream, start service failed");
        PushBiUtil.reportExit(r7.getContext(), getUri(), r8.getTransactionId(), ErrorEnum.ERROR_BIND_SERVICE_SELF_MAPPING);
        return;
    L5:
        r3 = "send_error";
        goto L6
    }

    public void doExecute(PushClient r4, ResponseErrorCode r5, String r6, TaskCompletionSource<BaseVoidTask> r7) {
        if (r5.getErrorCode() != 0) goto L5;
        HMSLog.i("SendUpStreamTask", "send up stream task,Operate succeed");
        r7.setResult(null);
    L10:
        a(r4, r5);
        return;
    L5:
        HMSLog.e("SendUpStreamTask", "send up stream task,Operate failed with ret=" + r5.getErrorCode());
        ErrorEnum r8 = ErrorEnum.fromCode(r5.getErrorCode());
        if (r8 == ErrorEnum.ERROR_UNKNOWN) goto L8;
        ApiException r9 = r8.toApiException();
    L9:
        r7.setException(r9);
        goto L10
    L8:
        r9 = new ApiException(new Status(r5.getErrorCode(), r5.getErrorReason()));
        goto L9
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public /* bridge */ /* synthetic */ void doExecute(AnyClient r1, ResponseErrorCode r2, String r3, TaskCompletionSource<BaseVoidTask> r4) {
        doExecute((PushClient) r1, r2, r3, r4);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 40003000;
    }
}
