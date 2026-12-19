package com.huawei.hms.aaid;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.c;
import com.huawei.hms.opendevice.i;
import com.huawei.hms.opendevice.j;
import com.huawei.hms.opendevice.k;
import com.huawei.hms.opendevice.l;
import com.huawei.hms.opendevice.o;
import com.huawei.hms.opendevice.p;
import com.huawei.hms.opendevice.q;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class HmsInstanceId {
    public static final String TAG = "HmsInstanceId";
    public Context a;
    public PushPreferences b;
    public HuaweiApi<Api.ApiOptions.NoOptions> c;

    public HmsInstanceId(Context r5) {
        this.a = r5.getApplicationContext();
        this.b = new PushPreferences(r5, "aaid");
        HuaweiApi<Api.ApiOptions.NoOptions> r1 = new HuaweiApi(r5, new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH), null, new PushClientBuilder());
        this.c = r1;
        r1.setKitSdkVersion(60300305);
    }

    public static HmsInstanceId getInstance(Context r1) {
        Preconditions.checkNotNull(r1);
        c.c(r1);
        return new HmsInstanceId(r1);
    }

    public final String a(TokenReq r6, int r7) throws ApiException {
        if (ProxyCenter.getProxy() == null) goto L6;
        HMSLog.i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
        ProxyCenter.getProxy().getToken(this.a, r6.getSubjectId(), null);
        return null;
    L6:
        a(r6.getSubjectId());
        String r0 = q.a(this.a, "push.gettoken");
        String r2 = TAG;     // Catch: Exception -> L11
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L11
        r3.append("getToken req :");     // Catch: Exception -> L11
        r3.append(r6.toString());     // Catch: Exception -> L11
        HMSLog.d(r2, r3.toString());     // Catch: Exception -> L11
        l r4 = new l("push.gettoken", r6, this.a, r0);     // Catch: Exception -> L11
        r4.setApiLevel(r7);     // Catch: Exception -> L11
        return ((TokenResult) Tasks.await(this.c.doWrite(r4))).getToken();
    L11:
        e = move-exception;
        if ((e.getCause() instanceof ApiException) == false) goto L16;
        ApiException r8 = (ApiException) e.getCause();
        q.a(this.a, "push.gettoken", r0, r8.getStatusCode());
        throw r8;
    L16:
        Context r9 = this.a;
        ErrorEnum r10 = ErrorEnum.ERROR_INTERNAL_ERROR;
        q.a(r9, "push.gettoken", r0, r10);
        throw r10.toApiException();
    }

    public final void a() throws ApiException {
        if (BaseUtils.getProxyInit(this.a) == true) goto L5;
        return;
    L5:
        if (ProxyCenter.getProxy() == null) goto L7;
        return;
    L7:
        if (BaseUtils.isMainProc(this.a) == true) goto L13;
        HMSLog.e(TAG, "Operations in child processes are not supported.");
        throw ErrorEnum.ERROR_OPER_IN_CHILD_PROCESS.toApiException();
    }

    public final void a(DeleteTokenReq r7, int r8) throws ApiException {
        String r0 = r7.getSubjectId();
        if (ProxyCenter.getProxy() == null) goto L6;
        HMSLog.i(TAG, "use proxy delete token");
        ProxyCenter.getProxy().deleteToken(this.a, r0, null);
        return;
    L6:
        String r1 = q.a(this.a, "push.deletetoken");
        String r4 = i.a(this.a).b(r0);     // Catch: Exception -> L19
        if (r7.isMultiSender() == true) goto L10;
    L17:
        r7.setToken(r4);     // Catch: Exception -> L19
        k r2 = new k("push.deletetoken", r7, r1);     // Catch: Exception -> L19
        r2.setApiLevel(r8);     // Catch: Exception -> L19
        Tasks.await(this.c.doWrite(r2));     // Catch: Exception -> L19
        i.a(this.a).c(r0);     // Catch: Exception -> L19
        return;
    L10:
        if (TextUtils.isEmpty(r4) == false) goto L12;
    L13:
        i.a(this.a).removeKey(r0);     // Catch: Exception -> L19
        HMSLog.i(TAG, "The local subject token is null");     // Catch: Exception -> L19
        return;
    L12:
        if (r4.equals(i.a(this.a).b(null)) == false) goto L17;
    L19:
        e = move-exception;
        if ((e.getCause() instanceof ApiException) == false) goto L24;
        ApiException r9 = (ApiException) e.getCause();
        q.a(this.a, "push.deletetoken", r1, r9.getStatusCode());
        throw r9;
    L24:
        Context r10 = this.a;
        ErrorEnum r11 = ErrorEnum.ERROR_INTERNAL_ERROR;
        q.a(r10, "push.deletetoken", r1, r11);
        throw r11.toApiException();
    }

    public final void a(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return;
    L6:
        if (p.e(this.a) == false) goto L13;
        String r0 = i.a(this.a).getString("subjectId");
        if (TextUtils.isEmpty(r0) == false) goto L11;
        i.a(this.a).saveString("subjectId", r5);
        return;
    L11:
        if (r0.contains(r5) == true) goto L16;
        i.a(this.a).saveString("subjectId", r0 + "," + r5);
        return;
    L16:
        return;
    L13:
        i.a(this.a).removeKey("subjectId");
    }

    public final void b() throws ApiException {
        if (Looper.getMainLooper() == Looper.myLooper()) goto L6;
        return;
    L6:
        throw ErrorEnum.ERROR_MAIN_THREAD.toApiException();
    }

    public void deleteAAID() throws ApiException {
        b();
    L21:
        e = move-exception;
        throw e;
    L4:
        if (this.b.containsKey("aaid") == true) goto L6;
        return;
    L6:
        this.b.removeKey("aaid");     // Catch: Exception -> L19 ApiException -> L21
        this.b.removeKey("creationTime");     // Catch: Exception -> L19 ApiException -> L21
        if (o.e(this.a) == true) goto L12;
        return;
    L12:
        if (ProxyCenter.getProxy() != null) goto L15;
        DeleteTokenReq r0 = o.b(this.a);     // Catch: Exception -> L19 ApiException -> L21
        r0.setDeleteType(1);     // Catch: Exception -> L19 ApiException -> L21
        r0.setMultiSender(false);     // Catch: Exception -> L19 ApiException -> L21
        a(r0, 1);     // Catch: Exception -> L19 ApiException -> L21
        BaseUtils.deleteAllTokenCache(this.a);     // Catch: Exception -> L19 ApiException -> L21
        return;
    L15:
        HMSLog.i(TAG, "use proxy delete all token after delete AaId.");     // Catch: Exception -> L19 ApiException -> L21
        ProxyCenter.getProxy().deleteAllToken(this.a);     // Catch: Exception -> L19 ApiException -> L21
        return;
    L20:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    }

    public void deleteToken(String r3) throws ApiException {
        b();
        a();
        if (TextUtils.isEmpty(r3) == true) goto L15;
        String r0 = o.d(this.a);
        if (TextUtils.isEmpty(r0) == true) goto L13;
        if (r3.equals(r0) == false) goto L10;
        deleteToken(null, null);
        return;
    L10:
        DeleteTokenReq r4 = o.a(this.a, r3);
        r4.setMultiSender(true);
        a(r4, 2);
        return;
    L13:
        throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
    L15:
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public void deleteToken(String r2, String r3) throws ApiException {
        b();
        a();
        DeleteTokenReq r4 = o.a(this.a, r2, r3);
        r4.setMultiSender(false);
        a(r4, 1);
    }

    public Task<AAIDResult> getAAID() {
        return Tasks.callInBackground(new j(this.a.getApplicationContext()));
    L4:
        TaskCompletionSource r0 = new TaskCompletionSource();
        r0.setException(ErrorEnum.ERROR_INTERNAL_ERROR.toApiException());
        return r0.getTask();
    }

    public long getCreationTime() {
    L8:
        return 0;
    L4:
        if (this.b.containsKey("creationTime") == true) goto L6;
        getAAID();     // Catch: Exception -> L8
    L6:
        return this.b.getLong("creationTime");
    }

    public String getId() {
        return o.c(this.a);
    }

    @Deprecated
    public String getToken() {
        return getToken(null, null);
    L8:
        return null;
    }

    public String getToken(String r3) throws ApiException {
        b();
        a();
        if (TextUtils.isEmpty(r3) == true) goto L15;
        String r0 = o.d(this.a);
        if (TextUtils.isEmpty(r0) == true) goto L13;
        if (r3.equals(r0) == true) goto L9;
        TokenReq r4 = o.b(this.a, r3);
        r4.setAaid(getId());
        r4.setMultiSender(true);
        return a(r4, 2);
    L9:
        return getToken(null, null);
    L13:
        throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
    L15:
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public String getToken(String r3, String r4) throws ApiException {
        b();
        a();
        TokenReq r5 = o.b(this.a, null, r4);
        r5.setAaid(getId());
        r5.setMultiSender(false);
        i.a(this.a).saveString(this.a.getPackageName(), "1");
        return a(r5, 1);
    }
}
