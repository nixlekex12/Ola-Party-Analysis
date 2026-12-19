package com.huawei.hms.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.ProfileTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.ProfileReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.secure.android.common.encrypt.hash.SHA;

/* JADX INFO: loaded from: classes4.dex */
public class HmsProfile {
    public static final int CUSTOM_PROFILE = 2;
    public static final int HUAWEI_PROFILE = 1;
    public static final String a = "HmsProfile";
    public Context b;
    public HuaweiApi<Api.ApiOptions.NoOptions> c;

    public HmsProfile(Context r5) {
        this.b = null;
        Preconditions.checkNotNull(r5);
        this.b = r5;
        HuaweiApi<Api.ApiOptions.NoOptions> r2 = new HuaweiApi(r5, new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH), null, new PushClientBuilder());
        this.c = r2;
        r2.setKitSdkVersion(60500300);
    }

    public static String a(Context r1) {
        return AGConnectServicesConfig.fromContext(r1).getString("client/project_id");
    }

    public static HmsProfile getInstance(Context r1) {
        return new HmsProfile(r1);
    }

    public final Task<Void> a(int r3, String r4, int r5, String r6) {
        if (isSupportProfile() == true) goto L7;
        TaskCompletionSource r7 = new TaskCompletionSource();
        r7.setException(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.toApiException());
        return r7.getTask();
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L15;
        String r0 = a(this.b);
        if (TextUtils.isEmpty(r0) == false) goto L13;
        HMSLog.i(a, "agc connect services config missing project id.");
        TaskCompletionSource r8 = new TaskCompletionSource();
        r8.setException(ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException());
        return r8.getTask();
    L13:
        if (r4.equals(r0) == false) goto L15;
        r4 = "";
    L15:
        ProfileReq r1 = new ProfileReq();
        if (r3 != 0) goto L18;
        r1.setOperation(0);
        r1.setType(r5);
    L19:
        String r9 = PushBiUtil.reportEntry(this.b, PushNaming.PUSH_PROFILE);
        r1.setSubjectId(r4);     // Catch: Exception -> L22
        r1.setProfileId(SHA.sha256Encrypt(r6));     // Catch: Exception -> L22
        r1.setPkgName(this.b.getPackageName());     // Catch: Exception -> L22
        return this.c.doWrite(new ProfileTask(PushNaming.PUSH_PROFILE, JsonUtil.createJsonString(r1), r9));
    L22:
        e = move-exception;
        if ((e.getCause() instanceof ApiException) == false) goto L27;
        TaskCompletionSource r10 = new TaskCompletionSource();
        ApiException r11 = (ApiException) e.getCause();
        r10.setException(r11);
        PushBiUtil.reportExit(this.b, PushNaming.PUSH_PROFILE, r9, r11.getStatusCode());
        return r10.getTask();
    L27:
        TaskCompletionSource r12 = new TaskCompletionSource();
        Context r13 = this.b;
        ErrorEnum r2 = ErrorEnum.ERROR_INTERNAL_ERROR;
        PushBiUtil.reportExit(r13, PushNaming.PUSH_PROFILE, r9, r2);
        r12.setException(r2.toApiException());
        return r12.getTask();
    L18:
        r1.setOperation(1);
        goto L19
    }

    public Task<Void> addProfile(int r2, String r3) {
        return addProfile("", r2, r3);
    }

    public Task<Void> addProfile(String r2, int r3, String r4) {
        if (r3 == 1) goto L9;
        if (r3 == 2) goto L9;
        HMSLog.i(a, "add profile type undefined.");
        TaskCompletionSource r5 = new TaskCompletionSource();
        r5.setException(ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException());
        return r5.getTask();
    L9:
        if (TextUtils.isEmpty(r4) == false) goto L13;
        HMSLog.i(a, "add profile params is empty.");
        TaskCompletionSource r6 = new TaskCompletionSource();
        r6.setException(ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException());
        return r6.getTask();
    L13:
        return a(0, r2, r3, r4);
    }

    public final boolean b(Context r5) {
        if (s.b(r5) < 110001400) goto L5;
        return true;
    L5:
        return false;
    }

    public Task<Void> deleteProfile(String r2) {
        return deleteProfile("", r2);
    }

    public Task<Void> deleteProfile(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        HMSLog.e(a, "del profile params is empty.");
        TaskCompletionSource r5 = new TaskCompletionSource();
        r5.setException(ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException());
        return r5.getTask();
    L7:
        return a(1, r3, -1, r4);
    }

    public boolean isSupportProfile() {
        if (s.d(this.b) == true) goto L5;
        return true;
    L5:
        if (s.c() == false) goto L10;
        String r0 = a;
        String r2 = "current EMUI version below 9.1, not support profile operation.";
    L7:
        HMSLog.i(r0, r2);
        return false;
    L10:
        if (b(this.b) == true) goto L14;
        r0 = a;
        r2 = "current HwPushService.apk version below 11.0.1.400,please upgrade your HwPushService.apk version.";
        goto L7
    L14:
        return true;
    }
}
