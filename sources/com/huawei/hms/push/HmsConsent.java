package com.huawei.hms.push;

import android.content.Context;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.ConsentTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.EnableConsentReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class HmsConsent {
    public HuaweiApi<Api.ApiOptions.NoOptions> a;
    public Context b;

    public HmsConsent(Context r5) {
        Preconditions.checkNotNull(r5);
        this.b = r5;
        HuaweiApi<Api.ApiOptions.NoOptions> r1 = new HuaweiApi(r5, new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH), null, new PushClientBuilder());
        this.a = r1;
        r1.setKitSdkVersion(60500300);
    }

    public static HmsConsent getInstance(Context r1) {
        return new HmsConsent(r1);
    }

    public final Task<Void> a(boolean r6) {
        String r0 = PushBiUtil.reportEntry(this.b, PushNaming.PUSH_CONSENT);
    L10:
        e = move-exception;
        TaskCompletionSource r2 = new TaskCompletionSource();
        r2.setException(e);
        int r3 = e.getStatusCode();
        TaskCompletionSource r7 = r2;
    L12:
        PushBiUtil.reportExit(this.b, PushNaming.PUSH_CONSENT, r0, r3);
        return r7.getTask();
    L9:
        r7 = new TaskCompletionSource();
        ErrorEnum r4 = ErrorEnum.ERROR_INTERNAL_ERROR;
        r7.setException(r4.toApiException());
        r3 = r4.getExternalCode();
        goto L12
    L4:
        if (s.d(this.b) == false) goto L8;
        EnableConsentReq r5 = new EnableConsentReq();     // Catch: Exception -> L9 ApiException -> L10
        r5.setPackageName(this.b.getPackageName());     // Catch: Exception -> L9 ApiException -> L10
        r5.setEnable(r6);     // Catch: Exception -> L9 ApiException -> L10
        return this.a.doWrite(new ConsentTask(PushNaming.PUSH_CONSENT, JsonUtil.createJsonString(r5), r0));
    L8:
        throw ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.toApiException();     // Catch: Exception -> L9 ApiException -> L10
    }

    public Task<Void> consentOff() {
        return a(false);
    }

    public Task<Void> consentOn() {
        return a(true);
    }
}
