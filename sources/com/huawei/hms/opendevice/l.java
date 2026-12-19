package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResp;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class l extends TaskApiCall<PushClient, TokenResult> {
    public Context a;
    public TokenReq b;

    public l(String r2, TokenReq r3, Context r4, String r5) {
        super(r2, JsonUtil.createJsonString(r3), r5);
        this.a = r4;
        this.b = r3;
    }

    public void a(PushClient r3, ResponseErrorCode r4, String r5, TaskCompletionSource<TokenResult> r6) {
        if (r4.getErrorCode() == 0) goto L5;
        HMSLog.e(HmsInstanceId.TAG, "TokenTask failed, ErrorCode:" + r4.getErrorCode());
        a(r4, r6);
    L11:
        q.a(r3.getContext(), getUri(), r4);
        return;
    L5:
        TokenResp r7 = (TokenResp) JsonUtil.jsonToEntity(r5, new TokenResp());
        ErrorEnum r0 = ErrorEnum.fromCode(r7.getRetCode());
        if (r0 == ErrorEnum.SUCCESS) goto L8;
        r6.setException(r0.toApiException());
        HMSLog.e(HmsInstanceId.TAG, "TokenTask failed, StatusCode:" + r0.getExternalCode());
        goto L11
    L8:
        TokenResult r1 = new TokenResult();
        r1.setToken(r7.getToken());
        r1.setBelongId(r7.getBelongId());
        r1.setRetCode(ErrorEnum.fromCode(r7.getRetCode()).getExternalCode());
        r6.setResult(r1);
        String r8 = r7.getToken();
        if (TextUtils.isEmpty(r8) == false) goto L13;
        HMSLog.i(HmsInstanceId.TAG, "GetTokenTask receive a empty token, please check HmsMessageService.onNewToken receive result.");
        goto L11
    L13:
        a(r8, this.b.getSubjectId());
        n.a(this.a, r8);
        goto L11
    }

    public final void a(ResponseErrorCode r4, TaskCompletionSource<TokenResult> r5) {
        ErrorEnum r0 = ErrorEnum.fromCode(r4.getErrorCode());
        if (r0 == ErrorEnum.ERROR_UNKNOWN) goto L5;
        r5.setException(r0.toApiException());
        return;
    L5:
        r5.setException(new ApiException(new Status(r4.getErrorCode(), r4.getErrorReason())));
    }

    public final void a(String r3, String r4) {
        if (i.a(this.a).b(r4).equals(r3) == true) goto L6;
        HMSLog.i(HmsInstanceId.TAG, "receive a token, refresh the local token");
        i.a(this.a).b(r4, r3);
        return;
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public /* bridge */ /* synthetic */ void doExecute(AnyClient r1, ResponseErrorCode r2, String r3, TaskCompletionSource<TokenResult> r4) {
        a((PushClient) r1, r2, r3, r4);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        if (this.b.isMultiSender() == false) goto L6;
        return 50004300;
    L6:
        return 30000000;
    }
}
