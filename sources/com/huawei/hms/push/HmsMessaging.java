package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.init.AutoInitHelper;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.task.BaseVoidTask;
import com.huawei.hms.push.task.IntentCallable;
import com.huawei.hms.push.task.SendUpStreamTask;
import com.huawei.hms.push.task.SubscribeTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.EnableNotifyReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.api.entity.push.SubscribeReq;
import com.huawei.hms.support.api.entity.push.UpSendMsgReq;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.NetWorkUtil;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class HmsMessaging {
    public static final String DEFAULT_TOKEN_SCOPE = "HCM";
    public static final Pattern a = null;
    public Context b;
    public HuaweiApi<Api.ApiOptions.NoOptions> c;

    static {
        a = Pattern.compile("[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
    }

    public HmsMessaging(Context r5) {
        Preconditions.checkNotNull(r5);
        this.b = r5;
        HuaweiApi<Api.ApiOptions.NoOptions> r1 = new HuaweiApi(r5, new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH), null, new PushClientBuilder());
        this.c = r1;
        r1.setKitSdkVersion(60500300);
    }

    public static synchronized HmsMessaging getInstance(Context r2) {
        monitor-enter(HmsMessaging.class);
        HmsMessaging r1 = new HmsMessaging(r2);     // Catch: Throwable -> L7
        monitor-exit(HmsMessaging.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final Task<Void> a(String r6, String r7) {
        String r0 = PushBiUtil.reportEntry(this.b, PushNaming.SUBSCRIBE);
        if (r6 != null) goto L5;
    L33:
        PushBiUtil.reportExit(this.b, PushNaming.SUBSCRIBE, r0, ErrorEnum.ERROR_ARGUMENTS_INVALID);
        HMSLog.e("HmsMessaging", "Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
        throw new IllegalArgumentException("Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
    L5:
        if (a.matcher(r6).matches() == false) goto L33;
        if (ProxyCenter.getProxy() == null) goto L35;
        HMSLog.i("HmsMessaging", "use proxy subscribe.");
        if (TextUtils.equals(r7, "Sub") == false) goto L12;
        return ProxyCenter.getProxy().subscribe(this.b, r6, r0);
    L12:
        return ProxyCenter.getProxy().unsubscribe(this.b, r6, r0);
    L35:
        ErrorEnum r3 = d.a(this.b);     // Catch: Exception -> L28 ApiException -> L30
        if (r3 != ErrorEnum.SUCCESS) goto L27;
        if (NetWorkUtil.getNetworkType(this.b) == 0) goto L24;
        SubscribeReq r2 = new SubscribeReq(this.b, r7, r6);     // Catch: Exception -> L28 ApiException -> L30
        r2.setToken(BaseUtils.getLocalToken(this.b, null));     // Catch: Exception -> L28 ApiException -> L30
        if (s.b() == false) goto L22;
        return this.c.doWrite(new BaseVoidTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(r2), r0));
    L22:
        return this.c.doWrite(new SubscribeTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(r2), r0));
    L24:
        HMSLog.e("HmsMessaging", "no network");     // Catch: Exception -> L28 ApiException -> L30
        throw ErrorEnum.ERROR_NO_NETWORK.toApiException();     // Catch: Exception -> L28 ApiException -> L30
    L27:
        throw r3.toApiException();     // Catch: Exception -> L28 ApiException -> L30
    L30:
        e = move-exception;
        TaskCompletionSource r8 = new TaskCompletionSource();
        r8.setException(e);
        PushBiUtil.reportExit(this.b, PushNaming.SUBSCRIBE, r0, e.getStatusCode());
        return r8.getTask();
    L28:
        TaskCompletionSource r9 = new TaskCompletionSource();
        ErrorEnum r10 = ErrorEnum.ERROR_INTERNAL_ERROR;
        r9.setException(r10.toApiException());
        PushBiUtil.reportExit(this.b, PushNaming.SUBSCRIBE, r0, r10);
        return r9.getTask();
    }

    public final Task<Void> a(boolean r10) {
        String r0 = PushBiUtil.reportEntry(this.b, PushNaming.SET_NOTIFY_FLAG);
        if (s.d(this.b) == true) goto L5;
    L17:
        HMSLog.i("HmsMessaging", "turn on/off with AIDL");
        EnableNotifyReq r2 = new EnableNotifyReq();
        r2.setPackageName(this.b.getPackageName());
        r2.setEnable(r10);
        return this.c.doWrite(new BaseVoidTask(PushNaming.SET_NOTIFY_FLAG, JsonUtil.createJsonString(r2), r0));
    L5:
        if (s.b() == true) goto L17;
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 12) goto L12;
        HMSLog.e("HmsMessaging", "operation not available on Huawei device with EMUI lower than 5.1");
        TaskCompletionSource r11 = new TaskCompletionSource();
        ErrorEnum r3 = ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED;
        r11.setException(r3.toApiException());
        PushBiUtil.reportExit(this.b, PushNaming.SET_NOTIFY_FLAG, r0, r3);
        return r11.getTask();
    L12:
        if (s.b(this.b) >= 90101310) goto L15;
        HMSLog.i("HmsMessaging", "turn on/off with broadcast v1");
        Intent r12 = new Intent("com.huawei.intent.action.SELF_SHOW_FLAG").putExtra("enalbeFlag", PushEncrypter.encrypterOld(this.b, this.b.getPackageName() + "#" + r10));
        r12.setPackage("android");
        return Tasks.callInBackground(new IntentCallable(this.b, r12, r0));
    L15:
        HMSLog.i("HmsMessaging", "turn on/off with broadcast v2");
        new PushPreferences(this.b, "push_notify_flag").saveBoolean("notify_msg_enable", !r10);
        Uri r13 = Uri.parse("content://" + this.b.getPackageName() + ".huawei.push.provider/push_notify_flag.xml");
        Intent r1 = new Intent("com.huawei.android.push.intent.SDK_COMMAND");
        r1.putExtra("type", "enalbeFlag");
        r1.putExtra("pkgName", this.b.getPackageName());
        r1.putExtra(RemoteMessageConst.Notification.URL, r13);
        r1.setPackage("android");
        return Tasks.callInBackground(new IntentCallable(this.b, r1, r0));
    }

    public final void a(RemoteMessage r6) {
        String r0 = PushBiUtil.reportEntry(this.b, PushNaming.UPSEND_MSG);
        ErrorEnum r2 = d.a(this.b);
        if (r2 == ErrorEnum.SUCCESS) goto L5;
        HMSLog.e("HmsMessaging", "Message sent failed:" + r2.getExternalCode() + ':' + r2.getMessage());
        PushBiUtil.reportExit(this.b, PushNaming.UPSEND_MSG, r0, r2);
        throw new UnsupportedOperationException(r2.getMessage());
    L5:
        if (TextUtils.isEmpty(r6.getTo()) == false) goto L7;
        HMSLog.e("HmsMessaging", "Mandatory parameter 'to' missing");
        PushBiUtil.reportExit(this.b, PushNaming.UPSEND_MSG, r0, ErrorEnum.ERROR_ARGUMENTS_INVALID);
        throw new IllegalArgumentException("Mandatory parameter 'to' missing");
    L7:
        if (TextUtils.isEmpty(r6.getMessageId()) == false) goto L9;
        HMSLog.e("HmsMessaging", "Mandatory parameter 'message_id' missing");
        PushBiUtil.reportExit(this.b, PushNaming.UPSEND_MSG, r0, ErrorEnum.ERROR_ARGUMENTS_INVALID);
        throw new IllegalArgumentException("Mandatory parameter 'message_id' missing");
    L9:
        if (TextUtils.isEmpty(r6.getData()) == true) goto L15;
        UpSendMsgReq r3 = new UpSendMsgReq();
        r3.setPackageName(this.b.getPackageName());
        r3.setMessageId(r6.getMessageId());
        r3.setTo(r6.getTo());
        r3.setData(r6.getData());
        r3.setMessageType(r6.getMessageType());
        r3.setTtl(r6.getTtl());
        r3.setCollapseKey(r6.getCollapseKey());
        r3.setSendMode(r6.getSendMode());
        r3.setReceiptMode(r6.getReceiptMode());
        if (s.b() == false) goto L13;
        this.c.doWrite(new BaseVoidTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(r3), r0));
        return;
    L13:
        a(r3, r0);
        return;
    L15:
        HMSLog.e("HmsMessaging", "Mandatory parameter 'data' missing");
        PushBiUtil.reportExit(this.b, PushNaming.UPSEND_MSG, r0, ErrorEnum.ERROR_ARGUMENTS_INVALID);
        throw new IllegalArgumentException("Mandatory parameter 'data' missing");
    }

    public final void a(UpSendMsgReq r9, String r10) {
        r9.setToken(BaseUtils.getLocalToken(this.b, null));
        HuaweiApi<Api.ApiOptions.NoOptions> r0 = this.c;     // Catch: Exception -> L7
        r0.doWrite(new SendUpStreamTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(r9), r10, r9.getPackageName(), r9.getMessageId()));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if ((e.getCause() instanceof ApiException) == false) goto L11;
        ApiException r11 = (ApiException) e.getCause();
        PushBiUtil.reportExit(this.b, PushNaming.UPSEND_MSG, r10, r11.getStatusCode());
        return;
    L11:
        PushBiUtil.reportExit(this.b, PushNaming.UPSEND_MSG, r10, ErrorEnum.ERROR_INTERNAL_ERROR);
    }

    public boolean isAutoInitEnabled() {
        return AutoInitHelper.isAutoInitEnabled(this.b);
    }

    public void send(RemoteMessage r3) {
        if (ProxyCenter.getProxy() != null) goto L6;
        HMSLog.i("HmsMessaging", "send upstream message");
        a(r3);
        return;
    L6:
        HMSLog.e("HmsMessaging", "Operation(send) unsupported");
        throw new UnsupportedOperationException("Operation(send) unsupported");
    }

    public void setAutoInitEnabled(boolean r2) {
        AutoInitHelper.setAutoInitEnabled(this.b, r2);
    }

    public Task<Void> subscribe(String r3) {
        HMSLog.i("HmsMessaging", "invoke subscribe");
        return a(r3, "Sub");
    }

    public Task<Void> turnOffPush() {
        if (ProxyCenter.getProxy() == null) goto L6;
        HMSLog.i("HmsMessaging", "turn off for proxy");
        return ProxyCenter.getProxy().turnOff(this.b, null);
    L6:
        HMSLog.i("HmsMessaging", "invoke turnOffPush");
        return a(false);
    }

    public Task<Void> turnOnPush() {
        if (ProxyCenter.getProxy() == null) goto L6;
        HMSLog.i("HmsMessaging", "turn on for proxy");
        return ProxyCenter.getProxy().turnOn(this.b, null);
    L6:
        HMSLog.i("HmsMessaging", "invoke turnOnPush");
        return a(true);
    }

    public Task<Void> unsubscribe(String r3) {
        HMSLog.i("HmsMessaging", "invoke unsubscribe");
        return a(r3, "UnSub");
    }
}
